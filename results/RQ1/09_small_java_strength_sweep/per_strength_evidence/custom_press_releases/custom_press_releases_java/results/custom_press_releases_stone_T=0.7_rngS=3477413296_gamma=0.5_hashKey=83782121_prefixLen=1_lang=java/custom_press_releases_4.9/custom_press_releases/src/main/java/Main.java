import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        Template template = new Template(STORE.nextTemplateId(), name, templateText);
        STORE.templates.put(template.getId(), template);
        return template.getId();
    }

    public static String apiCreateRelease(
            String headline, String body, String contact,
            Map<String, String> customFields, String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                STORE.nextReleaseId(), templateId, headline, body, contact,
                customFields, tags);
        STORE.releases.put(release.getId(), release);
        release.snapshot();
        return release.getId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        Template template = STORE.templates.get(release.templateId());
        return PlaceholderEngine.render(template.text(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release.state() != State.DRAFT && release.state() != State.REVIEW) {
            throw new IllegalArgumentException("Cannot update a published release");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, null, null);
                release.setHeadline(newValue);
                break;
            case "body":
                Validator.validateFields(null, newValue, null);
                release.setBody(newValue);
                break;
            case "contact":
                Validator.validateFields(null, null, newValue);
                release.setContact(newValue);
                break;
            default:
                release.custom().put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state() != State.DRAFT) {
            throw new IllegalArgumentException("Cannot transition from: " + release.state() + " to: REVIEW");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state() != State.REVIEW) {
            throw new IllegalArgumentException("Cannot transition from: " + release.state() + " to: PUBLISHED");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        return release.state().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        return release.versions().stream()
                .map(Version::number)
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.entrySet().stream()
                .filter(e -> matchAudience(e.getValue(), tags, matchAll))
                .map(Map.Entry::getKey)
                .sorted()
                .collect(Collectors.toList());
    }

    private static boolean matchAudience(Release release, Set<String> searchTags, boolean matchAll) {
        if (matchAll) {
            return release.tags().containsAll(searchTags);
        } else {
            return !Collections.disjoint(release.tags(), searchTags);
        }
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
            return String.valueOf(templateSeq++);
        }

        public String nextReleaseId() {
            return String.valueOf(releaseSeq++);
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }

        public String getId() {
            return id;
        }

        public String name() {
            return name;
        }

        public String text() {
            return text;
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

        public Release(
                String id, String templateId, String headline, String body, String contact,
                Map<String, String> customFields, Set<String> tags) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = Objects.requireNonNullElse(customFields, Collections.emptyMap());
            this.tags = Objects.requireNonNullElse(tags, Collections.emptySet());
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot();
        }

        public String getId() {
            return id;
        }

        public String templateId() {
            return templateId;
        }

        public String headline() {
            return headline;
        }

        public String body() {
            return body;
        }

        public String contact() {
            return contact;
        }

        public Map<String, String> custom() {
            return custom;
        }

        public Set<String> tags() {
            return tags;
        }

        public State state() {
            return state;
        }

        public List<Version> versions() {
            return versions;
        }

        public void setState(State state) {
            this.state = state;
        }

        public void setHeadline(String headline) {
            this.headline = Objects.requireNonNull(headline);
        }

        public void setBody(String body) {
            this.body = Objects.requireNonNull(body);
        }

        public void setContact(String contact) {
            this.contact = Objects.requireNonNull(contact);
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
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
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = Objects.requireNonNullElse(customCopy, Collections.emptyMap());
        }

        public int number() {
            return number;
        }

        public String headline() {
            return headline;
        }

        public String body() {
            return body;
        }

        public String contact() {
            return contact;
        }

        public Map<String, String> customCopy() {
            return customCopy;
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String renderedText = templateText;
            for (Map.Entry<String, String> entry : release.custom().entrySet()) {
                String key = "${" + entry.getKey() + "}";
                renderedText = renderedText.replace(key, entry.getValue());
            }
            return renderedText;
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || body == null || contact == null) {
                throw new IllegalArgumentException("Headline, body, and contact are all required fields.");
            }
            // Additional field-specific validations can be done here
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}