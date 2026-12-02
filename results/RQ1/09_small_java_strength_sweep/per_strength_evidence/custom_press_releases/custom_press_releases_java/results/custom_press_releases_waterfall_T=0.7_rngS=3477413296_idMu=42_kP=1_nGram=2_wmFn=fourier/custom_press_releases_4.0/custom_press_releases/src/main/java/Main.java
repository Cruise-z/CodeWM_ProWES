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
        Template template = new Template(store.nextTemplateId(), name, templateText);
        store.templates.put(template.id, template);
        return template.id;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(store.nextReleaseId(), templateId, headline, body, contact, custom, tags);
        release.snapshot();
        store.releases.put(release.id, release);
        return release.id;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (!release.state.equals(State.DRAFT) && !release.state.equals(State.REVIEW)) {
            throw new IllegalStateException("Cannot update fields once published.");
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
        Release release = store.releases.get(releaseId);
        if (release.state.equals(State.DRAFT)) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Can only submit from DRAFT state.");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state.equals(State.REVIEW)) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Can only publish from REVIEW state.");
        }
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
            Release release = entry.getValue();
            if (matchAll) {
                if (release.tags.containsAll(tags)) {
                    matchingReleaseIds.add(release.id);
                }
            } else {
                if (!Collections.disjoint(release.tags, tags)) {
                    matchingReleaseIds.add(release.id);
                }
            }
        }
        return matchingReleaseIds;
    }

    private static class Store {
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
            return "template-" + ++templateSeq;
        }

        public String nextReleaseId() {
            return "release-" + ++releaseSeq;
        }
    }

    private static class Template {
        private String id;
        private String name;
        private String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        private String id;
        private String templateId;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom = new HashMap<>();
        private Set<String> tags = new HashSet<>();
        private State state = State.DRAFT;
        private List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 0;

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
            Version version = new Version(++nextVersionNumber, headline, body, contact, new HashMap<>(custom));
            versions.add(version);
        }
    }

    private static class Version {
        private int number;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> customCopy = new HashMap<>();

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy.putAll(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty.");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty.");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            int placeholderStart = -1;
            for (int i = 0; i < templateText.length(); i++) {
                char c = templateText.charAt(i);
                if (c == '{') {
                    placeholderStart = i;
                } else if (c == '}') {
                    if (placeholderStart != -1) {
                        String placeholder = templateText.substring(placeholderStart + 1, i);
                        String value = getValueFromRelease(placeholder, release);
                        renderedText.append(value);
                        placeholderStart = -1;
                    }
                } else {
                    if (placeholderStart == -1) {
                        renderedText.append(c);
                    }
                }
            }
            return renderedText.toString();
        }

        private static String getValueFromRelease(String placeholder, Release release) {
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

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}