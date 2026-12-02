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
        STORE.templates.put(template.id, template);
        return template.id;
    }

    public static String apiCreateRelease(
            String headline, String body, String contact,
            Map<String, String> customFields, String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                STORE.nextReleaseId(),
                templateId,
                headline,
                body,
                contact,
                customFields,
                tags
        );
        release.snapshot();
        STORE.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        switch (fieldKey.toLowerCase()) {
            case "headline":
                Validator.validateFields(newValue, null, null);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateFields(null, newValue, null);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateFields(null, null, newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalArgumentException("Cannot submit from state: " + release.state);
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalArgumentException("Cannot publish from state: " + release.state);
        }
    }

    public static String apiGetState(String releaseId) {
        return STORE.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return STORE.releases.get(releaseId).versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        if (matchAll) {
            return STORE.releases.entrySet().stream()
                    .filter(entry -> entry.getValue().tags.containsAll(tags))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
        } else {
            return STORE.releases.entrySet().stream()
                    .filter(entry -> !Collections.disjoint(entry.getValue().tags, tags))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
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
        final Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags) {
            this.id = Objects.requireNonNull(id, "ID cannot be null");
            this.templateId = Objects.requireNonNull(templateId, "Template ID cannot be null");
            this.headline = Objects.requireNonNull(headline, "Headline cannot be null");
            this.body = Objects.requireNonNull(body, "Body cannot be null");
            this.contact = Objects.requireNonNull(contact, "Contact cannot be null");
            this.custom = new HashMap<>(Objects.requireNonNull(custom, "Custom fields map cannot be null"));
            this.tags = new HashSet<>(Objects.requireNonNull(tags, "Tags set cannot be null"));
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
        }

        void snapshot() {
            versions.add(new Version(
                    nextVersionNumber++,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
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
            this.customCopy = new HashMap<>(Objects.requireNonNull(customCopy, "Custom copy map cannot be null"));
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline != null && headline.length() < 10) {
                throw new IllegalArgumentException("Headline must be at least 10 characters long.");
            }
            if (body != null && body.length() < 50) {
                throw new IllegalArgumentException("Body must be at least 50 characters long.");
            }
            if (contact != null && !contact.matches("\\S+@\\S+\\.\\S+")) {
                throw new IllegalArgumentException("Contact must be a valid email address.");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> values = new HashMap<>();
            values.put("HEADLINE", release.headline);
            values.put("BODY", release.body);
            values.put("CONTACT", release.contact);
            values.putAll(release.custom);

            StringBuilder rendered = new StringBuilder(templateText);
            for (Map.Entry<String, String> entry : values.entrySet()) {
                String key = "${" + entry.getKey() + "}";
                String value = entry.getValue();
                while (rendered.indexOf(key) != -1) {
                    int start = rendered.indexOf(key);
                    int end = start + key.length();
                    rendered.replace(start, end, value);
                }
            }
            return rendered.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}