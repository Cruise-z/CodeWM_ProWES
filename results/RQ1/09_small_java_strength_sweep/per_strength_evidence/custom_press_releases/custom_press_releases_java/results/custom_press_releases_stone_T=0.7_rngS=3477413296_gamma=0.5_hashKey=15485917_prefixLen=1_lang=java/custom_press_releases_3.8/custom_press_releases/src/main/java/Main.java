import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.registerTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> customFields,
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                store.nextReleaseId(), templateId, headline, body, contact, customFields, tags, State.DRAFT
        );
        release.snapshot();
        return store.registerRelease(release);
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Updates are not allowed in the PUBLISHED state.");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateHeadline(newValue);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateBody(newValue);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateContact(newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state == State.REVIEW || release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot submit from the current state: " + release.state);
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot publish from the current state: " + release.state);
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getRelease(releaseId).versions.stream()
                .map(version -> version.number)
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                .map(release -> release.id)
                .sorted()
                .collect(Collectors.toList());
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
            return "template-" + templateSeq++;
        }

        String nextReleaseId() {
            return "release-" + releaseSeq++;
        }

        String registerTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        String registerRelease(Release release) {
            releases.put(release.id, release);
            return release.id;
        }

        Template getTemplate(String templateId) {
            Template template = templates.get(templateId);
            if (template == null) {
                throw new IllegalArgumentException("Template not found: " + templateId);
            }
            return template;
        }

        Release getRelease(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found: " + releaseId);
            }
            return release;
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id, "ID must not be null");
            this.name = Objects.requireNonNull(name, "Name must not be null");
            this.text = Objects.requireNonNull(text, "Text must not be null");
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
              Map<String, String> customFields, Set<String> tags, State initialState) {
            this.id = Objects.requireNonNull(id, "ID must not be null");
            this.templateId = Objects.requireNonNull(templateId, "Template ID must not be null");
            this.headline = Objects.requireNonNull(headline, "Headline must not be null");
            this.body = Objects.requireNonNull(body, "Body must not be null");
            this.contact = Objects.requireNonNull(contact, "Contact must not be null");
            this.custom = new HashMap<>(customFields);
            this.tags = new HashSet<>(tags);
            this.state = Objects.requireNonNull(initialState, "Initial state must not be null");
            this.versions = new ArrayList<>();
        }

        void snapshot() {
            Version version = new Version(
                    nextVersionNumber++, headline, body, contact, new HashMap<>(custom)
            );
            versions.add(version);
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
            this.headline = Objects.requireNonNull(headline, "Headline must not be null");
            this.body = Objects.requireNonNull(body, "Body must not be null");
            this.contact = Objects.requireNonNull(contact, "Contact must not be null");
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            validateHeadline(headline);
            validateBody(body);
            validateContact(contact);
        }

        private static void validateHeadline(String headline) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline cannot be null or blank.");
            }
        }

        private static void validateBody(String body) {
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body cannot be null or blank.");
            }
        }

        private static void validateContact(String contact) {
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact cannot be null or blank.");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            result = result.replace("${headline}", release.headline);
            result = result.replace("${body}", release.body);
            result = result.replace("${contact}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            return result;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}