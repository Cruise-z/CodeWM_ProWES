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
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        release.changeState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getReleaseById(releaseId);
        release.changeState(State.PUBLISHED);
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

    static class Store {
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
            return "T" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "R" + ++releaseSeq;
        }

        public String addTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String addRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
            release.snapshot();
            releases.put(releaseId, release);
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

    static class Template {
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

    static class Release {
        private final String id;
        private final String templateId;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> customFields, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            updateSnapshot(headline, body, contact);
        }

        public String getId() {
            return id;
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, custom.getOrDefault("headline", ""), custom.getOrDefault("body", ""), custom.getOrDefault("contact", ""), new HashMap<>(custom)));
        }

        public List<Integer> getVersionNumbers() {
            return versions.stream().map(Version::getNumber).collect(Collectors.toList());
        }

        public void updateField(String fieldKey, String newValue) {
            custom.put(fieldKey, newValue);
        }

        public void changeState(State newState) {
            switch (state) {
                case DRAFT:
                    if (newState != State.REVIEW) {
                        throw new IllegalArgumentException("Invalid transition from DRAFT to " + newState);
                    }
                    break;
                case REVIEW:
                    if (newState != State.PUBLISHED) {
                        throw new IllegalArgumentException("Invalid transition from REVIEW to " + newState);
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalArgumentException("Cannot change state of PUBLISHED release");
                default:
                    throw new IllegalStateException("Unknown state " + state);
            }
            state = newState;
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customFields) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customFields);
        }

        public int getNumber() {
            return number;
        }
    }

    static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }

        public static void validateFieldUpdate(String fieldKey, String newValue, String currentHeadline, String currentBody, String currentContact) {
            if ("headline".equals(fieldKey)) {
                if (newValue == null || newValue.isEmpty()) {
                    throw new IllegalArgumentException("Headline cannot be null or empty");
                }
            } else if ("body".equals(fieldKey)) {
                if (newValue == null || newValue.isEmpty()) {
                    throw new IllegalArgumentException("Body cannot be null or empty");
                }
            } else if ("contact".equals(fieldKey)) {
                if (newValue == null || newValue.isEmpty()) {
                    throw new IllegalArgumentException("Contact cannot be null or empty");
                }
            }
        }
    }

    static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = templateText;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String key = "${" + entry.getKey() + "}";
                result = result.replace(key, entry.getValue());
            }
            return result;
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}