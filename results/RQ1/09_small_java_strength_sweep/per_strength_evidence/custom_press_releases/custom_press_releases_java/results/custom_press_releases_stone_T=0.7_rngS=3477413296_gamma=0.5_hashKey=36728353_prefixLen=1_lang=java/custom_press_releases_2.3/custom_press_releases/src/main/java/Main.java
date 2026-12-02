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
            throw new IllegalArgumentException("Template with id " + templateId + " not found");
        }
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags, State.DRAFT);
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        Template template = STORE.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalStateException("Template for release with id " + releaseId + " not found");
        }
        return PLACEHOLDER_ENGINE.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update fields in " + release.state + " state");
        }
        switch (fieldKey) {
            case "headline":
                VALIDATOR.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
                break;
            case "body":
                VALIDATOR.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                break;
            case "contact":
                VALIDATOR.validateFields(release.headline, release.body, newValue);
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

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        return release.versions.stream()
                               .map(version -> version.number)
                               .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.values().stream()
                            .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                            .map(release -> release.id)
                            .sorted()
                            .collect(Collectors.toList());
    }

    private static void transitionState(String releaseId, State targetState) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release with id " + releaseId + " not found");
        }
        switch (targetState) {
            case REVIEW:
                if (release.state != State.DRAFT) {
                    throw new IllegalStateException("Cannot transition from " + release.state + " to " + targetState);
                }
                break;
            case PUBLISHED:
                if (release.state != State.REVIEW) {
                    throw new IllegalStateException("Cannot transition from " + release.state + " to " + targetState);
                }
                break;
            default:
                throw new UnsupportedOperationException("Transition to " + targetState + " not supported");
        }
        release.state = targetState;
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
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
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
            this.nextVersionNumber = 1;
            snapshot();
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

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = Objects.requireNonNull(custom);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            // Example validation: non-empty fields
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder(templateText);
            for (int i = 0; i < result.length(); i++) {
                if (result.charAt(i) == '$') {
                    int start = i + 1;
                    while (start < result.length() && result.charAt(start) != '}') {
                        start++;
                    }
                    if (start < result.length() && result.charAt(start) == '}') {
                        String key = result.substring(i + 2, start);
                        String value = release.custom.getOrDefault(key, "${" + key + "}");
                        result.replace(i, start + 1, value);
                        // Adjust index since we've shortened or lengthened the string
                        i += value.length() - (start - i + 1);
                    }
                }
            }
            return result.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}