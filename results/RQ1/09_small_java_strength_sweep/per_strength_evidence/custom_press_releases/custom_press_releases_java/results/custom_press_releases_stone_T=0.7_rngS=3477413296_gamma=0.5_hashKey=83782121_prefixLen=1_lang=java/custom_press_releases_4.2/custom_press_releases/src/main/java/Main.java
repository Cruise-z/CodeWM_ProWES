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
        Template template = STORE.templates.get(templateId);
        Release release = new Release(template, headline, body, contact, customFields, tags);
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalArgumentException("Cannot update fields in non-draft/review release");
        }
        switch (fieldKey) {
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
        if (release.state != State.DRAFT) {
            throw new IllegalArgumentException("Cannot submit non-draft release");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Cannot publish non-review release");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        return release.versions.stream().map(version -> version.number).collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.entrySet()
                .stream()
                .filter(entry -> matchAll
                        ? releaseMatchAllTags(entry.getValue(), tags)
                        : releaseMatchAnyTag(entry.getValue(), tags))
                .sorted(Comparator.comparing(entry -> entry.getKey()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private static boolean releaseMatchAllTags(Release release, Set<String> tags) {
        return tags.isEmpty() || release.tags.containsAll(tags);
    }

    private static boolean releaseMatchAnyTag(Release release, Set<String> tags) {
        return tags.isEmpty() || !Collections.disjoint(tags, release.tags);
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
            this.id = id;
            this.name = name;
            this.text = text;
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

        Release(Template template, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = STORE.nextReleaseId();
            this.templateId = template.id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom != null ? custom : Collections.emptyMap());
            this.tags = new HashSet<>(tags != null ? tags : Collections.emptySet());
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot();
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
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
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy != null ? customCopy : Collections.emptyMap());
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || body == null || contact == null) {
                throw new IllegalArgumentException("Headline, body, and contact must not be null");
            }
            // Additional validation logic can be added here if needed
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String renderedText = templateText;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String key = "${" + entry.getKey() + "}";
                renderedText = renderedText.replace(key, entry.getValue());
            }
            return renderedText;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}