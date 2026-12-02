import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store STORE = new Store();
    private static final Validator VALIDATOR = new Validator();
    private static final PlaceholderEngine PLACEHOLDER_ENGINE = new PlaceholderEngine();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        STORE.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        VALIDATOR.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template with ID " + templateId + " not found.");
        }
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags, State.DRAFT);
        STORE.releases.put(releaseId, release);
        release.snapshot();
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " not found.");
        }
        Template template = STORE.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalStateException("Template with ID " + release.templateId + " not found for release.");
        }
        return PLACEHOLDER_ENGINE.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " not found.");
        }
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update fields for a published release.");
        }
        switch (fieldKey) {
            case "headline":
                VALIDATOR.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                VALIDATOR.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                VALIDATOR.validateContact(newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State targetState) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " not found.");
        }
        if (!isValidTransition(release.state, targetState)) {
            throw new IllegalStateException("Invalid state transition from " + release.state + " to " + targetState);
        }
        release.state = targetState;
    }

    private static boolean isValidTransition(State currentState, State targetState) {
        return (currentState == State.DRAFT && targetState == State.REVIEW) ||
               (currentState == State.REVIEW && targetState == State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " not found.");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " not found.");
        }
        return release.versions.stream()
                              .map(version -> version.number)
                              .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.entrySet().stream()
                            .filter(entry -> matchTags(entry.getValue(), tags, matchAll))
                            .map(Map.Entry::getKey)
                            .collect(Collectors.toList());
    }

    private static boolean matchTags(Release release, Set<String> tags, boolean matchAll) {
        if (matchAll) {
            return release.tags.containsAll(tags);
        } else {
            return !Collections.disjoint(release.tags, tags);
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
            return String.valueOf(++templateSeq);
        }

        public String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }
    }

    private static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions;
        public int nextVersionNumber = 0;

        public Release(String id, String templateId, String headline, String body, String contact,
                     Map<String, String> custom, Set<String> tags, State state) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = Objects.requireNonNull(custom);
            this.tags = Objects.requireNonNull(tags);
            this.state = Objects.requireNonNull(state);
            this.versions = new ArrayList<>();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(++nextVersionNumber, headline, body, contact, customCopy);
            versions.add(version);
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = Objects.requireNonNull(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        public static void validateHeadline(String headline) {
            Objects.requireNonNull(headline, "Headline cannot be null");
            if (headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
        }

        public static void validateBody(String body) {
            Objects.requireNonNull(body, "Body cannot be null");
            if (body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
        }

        public static void validateContact(String contact) {
            Objects.requireNonNull(contact, "Contact cannot be null");
            if (contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int index = 0;
            while (index < templateText.length()) {
                int placeholderStart = templateText.indexOf("${", index);
                if (placeholderStart == -1) {
                    result.append(templateText.substring(index));
                    break;
                }
                result.append(templateText, index, placeholderStart);
                int placeholderEnd = templateText.indexOf("}", placeholderStart);
                if (placeholderEnd == -1) {
                    throw new IllegalArgumentException("Unclosed placeholder in template.");
                }
                String key = templateText.substring(placeholderStart + 2, placeholderEnd);
                String value = getValueFromRelease(key, release);
                result.append(value);
                index = placeholderEnd + 1;
            }
            return result.toString();
        }

        private static String getValueFromRelease(String key, Release release) {
            switch (key) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(key, "${" + key + "}");
            }
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}