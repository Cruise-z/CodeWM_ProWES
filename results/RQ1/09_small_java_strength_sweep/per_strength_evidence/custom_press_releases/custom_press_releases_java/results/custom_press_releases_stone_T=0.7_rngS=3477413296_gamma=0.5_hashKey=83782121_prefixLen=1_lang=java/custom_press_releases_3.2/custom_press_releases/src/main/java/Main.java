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
                STORE.nextReleaseId(), templateId, headline, body, contact,
                customFields, tags);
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
            throw new IllegalStateException("Cannot update a published release");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateFields(release.headline, release.body, newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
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
        Release release = STORE.releases.get(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        return release.versions.stream()
                .map(version -> version.number)
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.entrySet().stream()
                .filter(entry -> matchTags(entry.getValue().tags, tags, matchAll))
                .sorted(Comparator.comparing(entry -> entry.getKey()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> searchTags, boolean matchAll) {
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
            return String.valueOf(++templateSeq);
        }

        String nextReleaseId() {
            return String.valueOf(++releaseSeq);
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

        Release(String id, String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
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
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || body == null || contact == null) {
                throw new IllegalArgumentException("Headline, body, and contact cannot be null");
            }
            // Additional validation rules can be added here
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String renderedText = templateText;
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                renderedText = renderedText.replace("{{" + entry.getKey() + "}}", entry.getValue());
            }
            renderedText = renderedText.replace("{{headline}}", release.headline)
                    .replace("{{body}}", release.body)
                    .replace("{{contact}}", release.contact);
            return renderedText;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}