import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        store.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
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
            throw new IllegalStateException("Cannot update fields in PUBLISHED state");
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
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit from state: " + release.state);
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish from state: " + release.state);
        }
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.releases.get(releaseId).versions.stream()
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
        final Map<String, String> custom = new HashMap<>();
        final Set<String> tags;
        State state = State.DRAFT;
        final List<Version> versions = new ArrayList<>();
        int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom.putAll(custom);
            this.tags = new HashSet<>(tags);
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

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText;
            result = replacePlaceholder(result, "{{headline}}", release.headline);
            result = replacePlaceholder(result, "{{body}}", release.body);
            result = replacePlaceholder(result, "{{contact}}", release.contact);
            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = replacePlaceholder(result, "{{" + entry.getKey() + "}}", entry.getValue());
            }
            return result;
        }

        private static String replacePlaceholder(String text, String placeholder, String replacement) {
            if (replacement == null) {
                return text;
            }
            return text.replace(placeholder, replacement);
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}