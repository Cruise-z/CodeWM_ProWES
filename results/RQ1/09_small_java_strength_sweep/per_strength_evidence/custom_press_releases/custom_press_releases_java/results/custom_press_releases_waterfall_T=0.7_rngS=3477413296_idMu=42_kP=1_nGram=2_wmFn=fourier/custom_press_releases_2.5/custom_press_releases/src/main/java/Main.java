import java.util.*;
import org.junit.jupiter.api.*;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        // Initialize or reset the in-memory store
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        store.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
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
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update fields in a PUBLISHED release");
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
            throw new IllegalStateException("Can only submit a DRAFT release");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Can only publish a REVIEW release");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            String releaseId = entry.getKey();
            Release release = entry.getValue();
            if (matchAll) {
                if (release.tags.containsAll(tags)) {
                    matchingReleaseIds.add(releaseId);
                }
            } else {
                if (!Collections.disjoint(release.tags, tags)) {
                    matchingReleaseIds.add(releaseId);
                }
            }
        }
        return matchingReleaseIds;
    }

    static class Store {
        private Map<String, Template> templates = new HashMap<>();
        private Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return "T" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "R" + ++releaseSeq;
        }
    }

    static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public Map<String, String> custom = new HashMap<>();
        public Set<String> tags = new HashSet<>();
        public State state = State.DRAFT;
        public List<Version> versions = new ArrayList<>();
        public int nextVersionNumber = 1;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom.putAll(custom);
            this.tags.addAll(tags);
        }

        public void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                if (templateText.charAt(i) == '{') {
                    int closeIndex = templateText.indexOf('}', i);
                    if (closeIndex != -1) {
                        String placeholder = templateText.substring(i + 1, closeIndex);
                        String value = resolvePlaceholder(placeholder, release);
                        renderedText.append(value);
                        i = closeIndex + 1;
                    } else {
                        renderedText.append(templateText.charAt(i));
                        i++;
                    }
                } else {
                    renderedText.append(templateText.charAt(i));
                    i++;
                }
            }
            return renderedText.toString();
        }

        private static String resolvePlaceholder(String placeholder, Release release) {
            switch (placeholder) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(placeholder, "{" + placeholder + "}");
            }
        }
    }

    static enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}