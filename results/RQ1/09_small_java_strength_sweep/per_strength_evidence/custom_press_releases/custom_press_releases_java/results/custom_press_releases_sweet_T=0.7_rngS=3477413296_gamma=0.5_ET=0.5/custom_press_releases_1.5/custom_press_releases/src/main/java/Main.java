import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.addTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.addRelease(headline, body, contact, customFields, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateReleaseField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.transitionReleaseState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.transitionReleaseState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return "TEMPLATE-" + (templateSeq++);
        }

        public String nextReleaseId() {
            return "RELEASE-" + (releaseSeq++);
        }

        public String addTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String addRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = getRelease(releaseId);
            switch (fieldKey) {
                case "headline":
                    Validator.validateFields(newValue, release.body, release.contact);
                    release.headline = newValue;
                    break;
                case "body":
                    Validator.validateFields(release.headline, newValue, release.contact);
                    release.body = newValue;
                    break;
                case "contact":
                    Validator.validateFields(release.headline, release.body, newValue);
                    release.contact = newValue;
                    break;
                default:
                    release.custom.put(fieldKey, newValue);
            }
            release.snapshot();
        }

        public void transitionReleaseState(String releaseId, State targetState) {
            Release release = getRelease(releaseId);
            switch (targetState) {
                case REVIEW:
                    if (release.state != State.DRAFT) {
                        throw new IllegalArgumentException("Invalid state transition");
                    }
                    release.state = State.REVIEW;
                    break;
                case PUBLISHED:
                    if (release.state != State.REVIEW) {
                        throw new IllegalArgumentException("Invalid state transition");
                    }
                    release.state = State.PUBLISHED;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid target state");
            }
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ?
                            release.tags.containsAll(tags) :
                            !Collections.disjoint(release.tags, tags))
                    .map(Release::getId)
                    .collect(Collectors.toList());
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        public String getId() {
            return id;
        }
    }

    private static class Release {
        private final String id;
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber = 1;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot();
        }

        public String getId() {
            return id;
        }

        public void snapshot() {
            if (state == State.PUBLISHED) {
                throw new IllegalStateException("Cannot update a published release");
            }
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> context = new HashMap<>(release.custom);
            context.put("headline", release.headline);
            context.put("body", release.body);
            context.put("contact", release.contact);
            return templateText.replaceAll("\\{([^}]+)\\}", match -> context.getOrDefault(match.group(1), match.group(0)));
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}