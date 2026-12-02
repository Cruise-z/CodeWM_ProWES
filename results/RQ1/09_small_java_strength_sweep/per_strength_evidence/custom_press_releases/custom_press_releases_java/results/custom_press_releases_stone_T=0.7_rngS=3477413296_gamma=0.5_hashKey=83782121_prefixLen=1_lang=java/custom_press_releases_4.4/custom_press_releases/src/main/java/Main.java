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
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
        release.snapshot();
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        Template template = STORE.templates.getOrDefault(release.templateId, null);
        if (template == null) {
            throw new IllegalArgumentException("Template not found for given templateId.");
        }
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
                if (release.state != State.DRAFT && release.state != State.REVIEW) {
                    throw new IllegalStateException("Cannot update " + fieldKey + " once release is published");
                }
                Validator.validateFields(fieldKey.equalsIgnoreCase("headline") ? newValue : release.headline,
                                         fieldKey.equalsIgnoreCase("body")     ? newValue : release.body,
                                         fieldKey.equalsIgnoreCase("contact")  ? newValue : release.contact);
                release.custom.replace(fieldKey, newValue);

            default:
                release.custom.put(fieldKey, newValue);
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        changeState(releaseId, State.DRAFT, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        changeState(releaseId, State.REVIEW, State.PUBLISHED);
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
        return release.versions.stream().map(version -> version.number).collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.entrySet().stream()
                .filter(e -> matchAudience(tags, matchAll, e.getValue()))
                .sorted(Comparator.comparing(entry -> entry.getKey()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private static boolean matchAudience(Set<String> searchTags, boolean matchAll, Release release) {
        if (matchAll) {
            return release.tags.containsAll(searchTags);
        } else {
            return !Collections.disjoint(release.tags, searchTags);
        }
    }

    private static void changeState(String releaseId, State expectedState, State newState) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        if (release.state != expectedState) {
            throw new IllegalArgumentException("Invalid transition from " + release.state + " to " + newState);
        }
        release.state = newState;
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release>  releases  = new HashMap<>();
        private int templateSeq;
        private int releaseSeq;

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
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id, "ID cannot be null");
            this.name = Objects.requireNonNull(name, "Name cannot be null");
            this.text = Objects.requireNonNull(text, "Text cannot be null");
        }
    }

    private static class Release {
        public final String               id;
        public final String               templateId;
        public       String               headline;
        public       String               body;
        public       String               contact;
        public final Map<String, String> custom;
        public final Set<String>          tags;
        public       State               state;
        public final List<Version>        versions;
        public int                        nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> customFields, Set<String> tags) {
            this.id = Objects.requireNonNull(id, "ID cannot be null");
            this.templateId = Objects.requireNonNull(templateId, "Template ID cannot be null");
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
            this.body = Objects.requireNonNull(body, "Body cannot be null");
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new LinkedList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        public void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }
    }

    private static class Version {
        public final int                 number;
        public final String              headline;
        public final String              body;
        public final String              contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = Objects.requireNonNullElse(number, 0);
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
            this.body = Objects.requireNonNull(body, "Body cannot be null");
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder(templateText);
            release.custom.forEach((placeholder, replacement) -> {
                String key = "${" + placeholder + "}";
                int start = 0;
                while ((start = result.indexOf(key, start)) != -1) {
                    result.replace(start, start + key.length(), Objects.requireNonNullElse(replacement, key));
                    // Increment start index to prevent endless loops
                    start += Objects.requireNonNullElse(replacement, "").length();
                }
            });
            return result.toString();
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || body == null || contact == null) {
                throw new IllegalArgumentException("Headline, body, and contact are required.");
            }
            // Additional rules can be enforced here as necessary
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}