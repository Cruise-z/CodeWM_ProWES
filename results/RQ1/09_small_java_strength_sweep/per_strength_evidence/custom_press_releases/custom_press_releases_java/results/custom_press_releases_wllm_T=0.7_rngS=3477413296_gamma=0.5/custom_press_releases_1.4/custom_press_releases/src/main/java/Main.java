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
        return release.versions.stream().map(version -> version.number).collect(Collectors.toList());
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
            return "template-" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "release-" + ++releaseSeq;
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

        public Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        public Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                    .map(release -> release.id)
                    .collect(Collectors.toList());
        }
    }

    static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions;
        int nextVersionNumber;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }

        void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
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
            }
            snapshot();
        }

        void submit() {
            if (state == State.DRAFT) {
                state = State.REVIEW;
            } else {
                throw new IllegalStateException("Cannot submit from state: " + state);
            }
        }

        void publish() {
            if (state == State.REVIEW) {
                state = State.PUBLISHED;
            } else {
                throw new IllegalStateException("Cannot publish from state: " + state);
            }
        }
    }

    static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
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

        static void validateFieldUpdate(String fieldKey, String newValue, String currentHeadline, String currentBody, String currentContact) {
            if (newValue == null || newValue.isEmpty()) {
                throw new IllegalArgumentException("New value cannot be empty");
            }
            if ("headline".equals(fieldKey) && newValue.equals(currentHeadline)) {
                return;
            }
            if ("body".equals(fieldKey) && newValue.equals(currentBody)) {
                return;
            }
            if ("contact".equals(fieldKey) && newValue.equals(currentContact)) {
                return;
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                if (templateText.startsWith("{{", i)) {
                    int end = templateText.indexOf("}}", i + 2);
                    if (end == -1) {
                        result.append(templateText.substring(i));
                        break;
                    }
                    String placeholder = templateText.substring(i + 2, end);
                    String value = release.custom.getOrDefault(placeholder, "{{" + placeholder + "}}");
                    result.append(value);
                    i = end + 2;
                } else {
                    result.append(templateText.charAt(i));
                    i++;
                }
            }
            return result.toString();
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}