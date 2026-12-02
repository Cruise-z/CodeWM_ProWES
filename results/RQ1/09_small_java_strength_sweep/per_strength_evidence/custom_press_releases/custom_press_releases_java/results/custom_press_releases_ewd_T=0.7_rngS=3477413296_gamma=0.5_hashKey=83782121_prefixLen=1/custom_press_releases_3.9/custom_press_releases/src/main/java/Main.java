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
            String headline,
            String body,
            String contact,
            Map<String, String> custom,
            String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                STORE.nextReleaseId(),
                templateId,
                headline,
                body,
                contact,
                custom,
                tags);
        STORE.releases.put(release.id, release);
        release.snapshot();
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalArgumentException("Cannot update a published release");
        }
        release.custom.put(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalArgumentException("Invalid transition from " + release.state + " to REVIEW");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalArgumentException("Invalid transition from " + release.state + " to PUBLISHED");
        }
    }

    public static String apiGetState(String releaseId) {
        return STORE.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return STORE.releases.get(releaseId)
                         .versions
                         .stream()
                         .map(version -> version.number)
                         .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.entrySet()
                           .stream()
                           .filter(entry -> matchAll
                                   ? entry.getValue().tags.containsAll(tags)
                                   : !Collections.disjoint(entry.getValue().tags, tags))
                           .sorted(Map.Entry.<String, Release>comparingByValue(Comparator.comparingLong(r -> r.nextVersionNumber)).reversed())
                           .map(Map.Entry::getKey)
                           .collect(Collectors.toList());
    }


    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }

    static class Store {
        final Map<String, Template> templates = new HashMap<>();
        final Map<String, Release> releases = new HashMap<>();
        int templateSeq = 0;
        int releaseSeq = 0;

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

    static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }
    }

    static class Release {
        final String id;
        final String templateId;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> custom;
        final Set<String> tags;
        State state = State.DRAFT;
        final List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 1;

        Release(
                String id,
                String templateId,
                String headline,
                String body,
                String contact,
                Map<String, String> custom,
                Set<String> tags) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = Objects.requireNonNull(custom);
            this.tags = Objects.requireNonNull(tags);
        }

        void snapshot() {
            versions.add(new Version(
                    nextVersionNumber,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
            ));
            nextVersionNumber++;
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
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = Objects.requireNonNull(customCopy);
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline is mandatory");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body is mandatory");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact is mandatory");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder(templateText);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String key = "${" + entry.getKey() + "}";
                String value = entry.getValue();
                int index;
                while ((index = result.indexOf(key)) != -1) {
                    result.replace(index, index + key.length(), value);
                }
            }
            return result.toString();
        }
    }
}