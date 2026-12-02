import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final Store STORE = new Store();

    public static void main(String[] args) {
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        STORE.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> customFields,
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.getOrDefault(templateId, null);
        if (template == null) {
            throw new IllegalArgumentException("Template not found for given templateId.");
        }
        Release release = new Release(templateId, headline, body, contact, customFields, tags);
        STORE.releases.put(releaseId, release);
        release.snapshot();
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        switch (fieldKey) {
            case "headline":
            case "body":
            case "contact":
                Validator.validateFields(
                        fieldKey.equals("headline") ? newValue : release.headline,
                        fieldKey.equals("body")     ? newValue : release.body,
                        fieldKey.equals("contact")  ? newValue : release.contact);
            default:
                break;
        }
        if (fieldKey.equals("headline")) {
            release.headline = newValue;
        } else if (fieldKey.equals("body")) {
            release.body = newValue;
        } else if (fieldKey.equals("contact")) {
            release.contact = newValue;
        } else {
            if (release.custom == null) {
                release.custom = new HashMap<>();
            }
            release.custom.put(fieldKey, newValue);
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        changeState(releaseId, State.PUBLISHED);
    }

    private static void changeState(String releaseId, State newState) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        if (!newState.isValidTransition(release.state)) {
            throw new IllegalArgumentException("Invalid transition from " + release.state + " to " + newState);
        }
        release.state = newState;
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        return release.versions.stream()
                .sorted(Comparator.comparingInt(version -> version.number))
                .map(version -> version.number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.entrySet().stream()
                .filter(e -> matchAudience(e.getValue(), tags, matchAll))
                .sorted(Map.Entry.<String, Release>comparingByKey())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private static boolean matchAudience(Release release, Set<String> searchTags, boolean matchAll) {
        Set<String> releaseTags = release.tags;
        if (matchAll) {
            return releaseTags.containsAll(searchTags);
        } else {
            return !Collections.disjoint(releaseTags, searchTags);
        }
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return String.valueOf(templateSeq++);
        }

        String nextReleaseId() {
            return String.valueOf(releaseSeq++);
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id, "ID cannot be null");
            this.name = Objects.requireNonNull(name, "Name cannot be null");
            this.text = Objects.requireNonNull(text, "Text cannot be null");
        }
    }

    private static class Release {
        final String id;
        final String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber;

        Release(String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = STORE.nextReleaseId();
            this.templateId = Objects.requireNonNull(templateId, "Template ID cannot be null");
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
            this.body = Objects.requireNonNull(body, "Body cannot be null");
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
            this.custom = custom != null ? new HashMap<>(custom) : Collections.emptyMap();
            this.tags = Objects.requireNonNull(tags, "Tags cannot be null");
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, custom.entrySet()
                    .stream()
                    .collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, Map.Entry::getValue))
            ));
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
            this.body = Objects.requireNonNull(body, "Body cannot be null");
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
            this.customCopy = Objects.requireNonNull(customCopy, "Custom copy cannot be null");
        }
    }

    private static class PlaceholderEngine {
        private static final String PLACEHOLDER_PATTERN = "\\$\\{([^}]+)\\}";

        static String render(String templateText, Release release) {
            return Arrays.stream(templateText.split(PLACEHOLDER_PATTERN))
                    .flatMap(Arrays::stream)
                    .reduce("", (acc, part) -> acc + substitute(part, release), String::concat);
        }

        private static String substitute(String part, Release release) {
            if (part.matches(PLACEHOLDER_PATTERN)) {
                String key = part.replace("${", "").replace("}", "").trim();
                if ("headline".equals(key)) {
                    return release.headline;
                } else if ("body".equals(key)) {
                    return release.body;
                } else if ("contact".equals(key)) {
                    return release.contact;
                } else {
                    return release.custom.getOrDefault(key, part); // Return original if not found
                }
            }
            return part;
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || body == null || contact == null) {
                throw new IllegalArgumentException("Headline, body, and contact are required fields.");
            }
            // Additional field-specific validation can be added here
        }
    }

    private enum State {
        DRAFT(true, REVIEW),
        REVIEW(true, PUBLISHED, DRAFT),
        PUBLISHED(false);

        final boolean mutable;
        final List<State> nextStates;

        State(boolean mutable, State... next) {
            this.mutable = mutable;
            this.nextStates = List.of(next);
        }

        boolean isValidTransition(State newState) {
            return this.mutable && this.nextStates.contains(newState);
        }
    }
}