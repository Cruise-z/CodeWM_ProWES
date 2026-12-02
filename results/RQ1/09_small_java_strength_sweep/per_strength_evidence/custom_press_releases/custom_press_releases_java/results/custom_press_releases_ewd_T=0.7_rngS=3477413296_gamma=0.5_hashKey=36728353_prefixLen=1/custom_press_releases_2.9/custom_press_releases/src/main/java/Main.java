import java.util.*;
import java.util.stream.Collectors;

enum State {
    DRAFT,
    REVIEW,
    PUBLISHED
}

class Main {
    private static final Store store = new Store();
    private static final Validator validator = new Validator();
    private static final PlaceholderEngine placeholderEngine = new PlaceholderEngine();

    private Main() {} // Prevent instantiation

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        store.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId, Set<String> tags) {
        validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags, State.DRAFT);
        store.releases.put(releaseId, release);
        release.snapshot();
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        Template template = store.templates.get(release.templateId);
        if (template == null) throw new IllegalStateException("Template missing for release");
        return placeholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        if (!EnumSet.of(State.DRAFT, State.REVIEW).contains(release.state)) {
            throw new IllegalStateException("Cannot update fields for a published release");
        }
        switch (fieldKey) {
            case "headline":
                validator.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                validator.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                validator.validateContact(newValue);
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
        Release release = store.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        switch (targetState) {
            case REVIEW:
                if (!EnumSet.of(State.DRAFT).contains(release.state)) {
                    throw new IllegalStateException("Cannot submit a non-draft release");
                }
                break;
            case PUBLISHED:
                if (!EnumSet.of(State.REVIEW).contains(release.state)) {
                    throw new IllegalStateException("Cannot publish a non-review release");
                }
                break;
            default:
                throw new UnsupportedOperationException("Unsupported state transition");
        }
        release.state = targetState;
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) throw new IllegalArgumentException("Release not found");
        return release.versions.stream().map(version -> version.number).collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.entrySet().stream()
                .filter(entry -> {
                    Set<String> releaseTags = entry.getValue().tags;
                    if (matchAll) return releaseTags.containsAll(tags);
                    return !Collections.disjoint(releaseTags, tags);
                })
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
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
            templateSeq++;
            return String.valueOf(templateSeq);
        }

        public String nextReleaseId() {
            releaseSeq++;
            return String.valueOf(releaseSeq);
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }
    }

    private static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags, State state) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = Objects.requireNonNull(state);
            this.versions = new ArrayList<>();
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        private static void validateHeadline(String headline) {
            if (headline == null || headline.trim().isEmpty()) throw new IllegalArgumentException("Invalid headline");
        }

        private static void validateBody(String body) {
            if (body == null || body.trim().isEmpty()) throw new IllegalArgumentException("Invalid body");
        }

        private static void validateContact(String contact) {
            if (contact == null || contact.trim().isEmpty()) throw new IllegalArgumentException("Invalid contact");
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            String result = replacePlaceholders(templateText, release.headline, "{headline}");
            result = replacePlaceholders(result, release.body, "{body}");
            result = replacePlaceholders(result, release.contact, "{contact}");
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = replacePlaceholders(result, entry.getValue(), "{" + entry.getKey() + "}");
            }
            return result;
        }

        private static String replacePlaceholders(String text, String replacement, String placeholder) {
            if (replacement == null) return text;
            return text.replace(placeholder, replacement);
        }
    }
}