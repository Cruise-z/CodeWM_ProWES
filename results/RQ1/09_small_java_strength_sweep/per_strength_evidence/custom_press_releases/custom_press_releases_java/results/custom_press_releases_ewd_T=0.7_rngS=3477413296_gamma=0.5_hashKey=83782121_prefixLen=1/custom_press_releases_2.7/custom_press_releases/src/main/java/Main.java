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
            throw new IllegalStateException("Cannot submit from state: " + release.state);
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish from state: " + release.state);
        }
    }

    public static String apiGetState(String releaseId) {
        return STORE.releases.get(releaseId).state.toString();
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
                           .sorted(Map.Entry.comparingByKey())
                           .map(Map.Entry::getKey)
                           .collect(Collectors.toList());
    }

    private static class Store {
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
            return "template-" + (++templateSeq);
        }

        String nextReleaseId() {
            return "release-" + (++releaseSeq);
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
        final List<Version> versions = new ArrayList<>();
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state = State.DRAFT;
        int nextVersionNumber = 0;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(templateId);
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = custom == null ? Collections.emptyMap() : custom;
            this.tags = tags == null ? Collections.emptySet() : tags;
            snapshot();
        }

        void snapshot() {
            versions.add(new Version(++nextVersionNumber, headline, body, contact, new HashMap<>(custom)));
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
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.customCopy = Objects.requireNonNull(customCopy);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isBlank()) {
                throw new IllegalArgumentException("Headline is required");
            }
            if (body == null || body.isBlank()) {
                throw new IllegalArgumentException("Body is required");
            }
            if (contact == null || contact.isBlank()) {
                throw new IllegalArgumentException("Contact is required");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder(templateText);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String key = "${" + entry.getKey() + "}";
                String value = Objects.requireNonNullElse(entry.getValue(), "");
                int index;
                while ((index = result.indexOf(key)) != -1) {
                    result.replace(index, index + key.length(), value);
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