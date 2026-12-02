import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        Template template = new Template(store.nextTemplateId(), name, templateText);
        store.templates.put(template.id, template);
        return template.id;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Template template = store.templates.get(templateId);
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
        release.snapshot();
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Updates are only allowed in DRAFT or REVIEW state");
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
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Can only submit from DRAFT state");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only publish from REVIEW state");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.versions.stream()
                              .map(version -> version.number)
                              .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                           .filter(release -> matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags))
                           .map(release -> release.id)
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
            return "template-" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "release-" + (++releaseSeq);
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions;
        public int nextVersionNumber = 0;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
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

        public void snapshot() {
            Version version = new Version(++nextVersionNumber, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || body == null || contact == null) {
                throw new IllegalArgumentException("Headline, body, and contact cannot be null");
            }
            // Additional validation rules can be added here
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder(templateText);
            renderedText = replacePlaceholder(renderedText, "{{headline}}", release.headline);
            renderedText = replacePlaceholder(renderedText, "{{body}}", release.body);
            renderedText = replacePlaceholder(renderedText, "{{contact}}", release.contact);

            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                String key = "{{" + entry.getKey() + "}}";
                renderedText = replacePlaceholder(renderedText, key, entry.getValue());
            }

            return renderedText.toString();
        }

        private static StringBuilder replacePlaceholder(StringBuilder text, String placeholder, String replacement) {
            int index;
            while ((index = text.indexOf(placeholder)) != -1) {
                text.replace(index, index + placeholder.length(), replacement);
            }
            return text;
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}