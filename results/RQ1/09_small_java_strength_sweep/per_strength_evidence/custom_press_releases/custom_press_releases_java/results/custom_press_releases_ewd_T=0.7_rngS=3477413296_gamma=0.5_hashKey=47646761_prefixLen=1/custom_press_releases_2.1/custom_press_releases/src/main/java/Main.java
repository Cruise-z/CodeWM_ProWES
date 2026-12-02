import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {

    public static void main(String[] args) {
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

    public static String apiCreateRelease(
            String headline,
            String body,
            String contact,
            Map<String, String> customFields,
            String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Release release = new Release(
                store.nextReleaseId(),
                templateId,
                headline,
                body,
                contact,
                customFields,
                tags);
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
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.releases.get(releaseId).versions.stream()
                .map(version -> version.number)
                .toList();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.releases.values().stream()
                .filter(release -> matchTags(release.tags, tags, matchAll))
                .map(release -> release.id)
                .toList();
    }

    private static boolean matchTags(Set<String> releaseTags, Set<String> tags, boolean matchAll) {
        if (matchAll) {
            return releaseTags.containsAll(tags);
        }
        return !Collections.disjoint(releaseTags, tags);
    }

    private static final Store store = new Store();

    static class Store {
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
            return Integer.toString(++templateSeq);
        }

        String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }
    }

    static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        private final String id;
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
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
            Version version = new Version(
                    nextVersionNumber++,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom));
            versions.add(version);
        }

        void setState(State newState) {
            switch (newState) {
                case DRAFT:
                    throw new IllegalArgumentException("Cannot transition back to DRAFT");
                case REVIEW:
                    if (state != State.DRAFT) throw new IllegalStateException("Invalid state transition");
                    state = newState;
                    break;
                case PUBLISHED:
                    if (state != State.REVIEW) throw new IllegalStateException("Invalid state transition");
                    state = newState;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown state");
            }
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = Map.copyOf(customCopy);
        }
    }

    static class Validator {
        private static final Set<String> ALLOWED_FIELDS = Set.of("headline", "body", "contact");

        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty or null");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty or null");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty or null");
            }
        }
    }

    static class PlaceholderEngine {
        private static final String PLACEHOLDER_PREFIX = "${";
        private static final String PLACEHOLDER_SUFFIX = "}";

        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int i = 0;
            int prefixIndex = templateText.indexOf(PLACEHOLDER_PREFIX);
            while (prefixIndex != -1) {
                result.append(templateText, i, prefixIndex);
                int suffixIndex = templateText.indexOf(PLACEHOLDER_SUFFIX, prefixIndex);
                if (suffixIndex == -1) {
                    throw new IllegalArgumentException("Missing closing brace for placeholder at index " + prefixIndex);
                }
                String fieldName = templateText.substring(prefixIndex + PLACEHOLDER_PREFIX.length(), suffixIndex);
                String fieldValue = getFieldFromRelease(fieldName, release);
                result.append(fieldValue != null ? fieldValue : templateText.substring(prefixIndex, suffixIndex + PLACEHOLDER_SUFFIX.length()));
                i = suffixIndex + PLACEHOLDER_SUFFIX.length();
                prefixIndex = templateText.indexOf(PLACEHOLDER_PREFIX, i);
            }
            result.append(templateText.substring(i));
            return result.toString();
        }

        private static String getFieldFromRelease(String fieldName, Release release) {
            if (fieldName.equals("headline")) return release.headline;
            if (fieldName.equals("body")) return release.body;
            if (fieldName.equals("contact")) return release.contact;
            return release.custom.get(fieldName);
        }
    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}