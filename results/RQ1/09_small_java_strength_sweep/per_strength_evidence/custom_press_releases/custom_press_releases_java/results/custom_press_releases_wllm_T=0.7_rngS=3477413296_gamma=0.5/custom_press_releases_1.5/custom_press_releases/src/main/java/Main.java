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
        Release release = store.getReleaseById(releaseId);
        Template template = store.getTemplateById(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getReleaseById(releaseId);
        Validator.validateFieldUpdate(fieldKey, newValue, release.headline, release.body, release.contact);
        release.updateField(fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        release.submit();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        release.publish();
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        return release.getVersionNumbers();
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
            return "template-" + (templateSeq++);
        }

        public String nextReleaseId() {
            return "release-" + (releaseSeq++);
        }

        public String addTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String addRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, headline, body, contact, customFields, templateId, tags);
            releases.put(releaseId, release);
            release.snapshot();
            return releaseId;
        }

        public Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        public Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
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
        private int nextVersionNumber;

        public Release(String id, String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
            this.id = id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(customFields);
            this.templateId = templateId;
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        public String getId() {
            return id;
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }

        public void updateField(String fieldKey, String newValue) {
            switch (fieldKey.toLowerCase()) {
                case "headline":
                    headline = newValue;
                    break;
                case "body":
                    body = newValue;
                    break;
                case "contact":
                    contact = newValue;
                    break;
                default:
                    custom.put(fieldKey, newValue);
                    break;
            }
            snapshot();
        }

        public void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Cannot submit a non-draft release");
            }
        }

        public void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Cannot publish a non-review release");
            }
        }

        public List<Integer> getVersionNumbers() {
            return versions.stream().map(Version::getNumber).collect(Collectors.toList());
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

        public int getNumber() {
            return number;
        }
    }

    private static class Validator {
        private static void validateFields(String headline, String body, String contact) {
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

        private static void validateFieldUpdate(String fieldKey, String newValue, String currentHeadline, String currentBody, String currentContact) {
            if ("headline".equalsIgnoreCase(fieldKey)) {
                validateFields(newValue, currentBody, currentContact);
            } else if ("body".equalsIgnoreCase(fieldKey)) {
                validateFields(currentHeadline, newValue, currentContact);
            } else if ("contact".equalsIgnoreCase(fieldKey)) {
                validateFields(currentHeadline, currentBody, newValue);
            }
        }
    }

    private static class PlaceholderEngine {
        private static final String PLACEHOLDER_PATTERN = "\\{([^}]+)\\}";

        private static String render(String templateText, Release release) {
            return templateText.replaceAll(PLACEHOLDER_PATTERN, matcher -> {
                String placeholder = matcher.group(1);
                switch (placeholder.toLowerCase()) {
                    case "headline":
                        return release.headline;
                    case "body":
                        return release.body;
                    case "contact":
                        return release.contact;
                    default:
                        return release.custom.getOrDefault(placeholder, matcher.group(0));
                }
            });
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}