import java.util.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.function.*;

public class Main {

    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.addTemplate(name, templateText);
    }

    public static String apiCreateRelease(
            String headline,
            String body,
            String contact,
            Map<String, String> custom,
            String templateId,
            Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.addRelease(new Release(headline, body, contact, custom, templateId, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.getRelease(releaseId);
        switch (fieldKey) {
            case "headline":
                release.headline = newValue;
                break;
            case "body":
                release.body = newValue;
                break;
            case "contact":
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        Validator.validateFields(release.headline, release.body, release.contact);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit from state: " + release.state);
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.getRelease(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish from state: " + release.state);
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.getRelease(releaseId);
        return release.state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.getRelease(releaseId);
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
            if (matchAll && release.tags.containsAll(tags)) {
                matchingReleaseIds.add(entry.getKey());
            } else if (!matchAll && !Collections.disjoint(release.tags, tags)) {
                matchingReleaseIds.add(entry.getKey());
            }
        }
        return matchingReleaseIds;
    }

    // Nested Store class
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

        String addTemplate(String name, String text) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, text));
            return templateId;
        }

        String addRelease(Release release) {
            String releaseId = nextReleaseId();
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        Release getRelease(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found with ID: " + releaseId);
            }
            return release;
        }

        Template getTemplate(String templateId) {
            Template template = templates.get(templateId);
            if (template == null) {
                throw new IllegalArgumentException("Template not found with ID: " + templateId);
            }
            return template;
        }

        String nextTemplateId() {
            return "template-" + (++templateSeq);
        }

        String nextReleaseId() {
            return "release-" + (++releaseSeq);
        }
    }

    // Nested Template class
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

    // Nested Release class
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

        Release(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom != null ? custom : new HashMap<>();
            this.templateId = templateId;
            this.tags = tags != null ? tags : new HashSet<>();
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }
    }

    // Nested Version class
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
            this.customCopy = customCopy;
        }
    }

    // Nested Validator class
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

    // Nested PlaceholderEngine class
    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                if (templateText.charAt(i) == '{') {
                    int start = ++i;
                    while (i < templateText.length() && templateText.charAt(i) != '}') {
                        i++;
                    }
                    String key = templateText.substring(start, i++);
                    String value = release.custom.get(key);
                    if (value != null) {
                        result.append(value);
                    } else {
                        result.append("{").append(key).append("}");
                    }
                } else {
                    result.append(templateText.charAt(i++));
                }
            }
            return result.toString();
        }
    }

    // Enum State
    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }

    // MainTest class
    public static class MainTest {
        @BeforeEach
        void setup() {
            Main.resetInMemoryStore();
        }

        @Test
        void testBootstrapAndRendering() {
            String templateId = Main.apiCreateTemplate("Sample Template", "{headline}\n{body}\nContact us at {contact}");
            String releaseId = Main.apiCreateRelease("Hello World", "This is a sample release.", "info@example.com", Collections.emptyMap(), templateId, Collections.emptySet());
            Main.apiUpdateField(releaseId, "headline", "Greetings!");
            Main.apiUpdateField(releaseId, "body", "Welcome to the new release!");
            Main.apiUpdateField(releaseId, "contact", "support@example.com");

            String rendered = Main.apiRenderPlainText(releaseId);
            Assertions.assertEquals("Greetings!\nWelcome to the new release!\nContact us at support@example.com", rendered);
        }

        @Test
        void testLifecycleAndVersioning() {
            String templateId = Main.apiCreateTemplate("Sample Template", "{headline}\n{body}\nContact us at {contact}");
            String releaseId = Main.apiCreateRelease("Hello World", "This is a sample release.", "info@example.com", Collections.emptyMap(), templateId, Collections.emptySet());
            Main.apiSubmit(releaseId);
            Main.apiPublish(releaseId);

            Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

            List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
            Assertions.assertEquals(Arrays.asList(1, 2), versionNumbers);

            Executable publishFromDraft = () -> Main.apiPublish(releaseId);
            Executable updateAfterPublish = () -> Main.apiUpdateField(releaseId, "headline", "Greetings!");
            Executable publishAgain = () -> Main.apiPublish(releaseId);

            Assertions.assertThrows(IllegalStateException.class, publishFromDraft);
            Assertions.assertThrows(IllegalStateException.class, updateAfterPublish);
            Assertions.assertThrows(IllegalStateException.class, publishAgain);
        }

        @Test
        void testAudienceTagSearch() {
            String templateId1 = Main.apiCreateTemplate("Sample Template 1", "{headline}\n{body}\nContact us at {contact}");
            String templateId2 = Main.apiCreateTemplate("Sample Template 2", "{headline}\n{body}\nContact us at {contact}");
            Main.apiCreateRelease("Release 1", "Body 1", "info@example.com", Collections.emptyMap(), templateId1, Set.of("tag1", "tag2"));
            Main.apiCreateRelease("Release 2", "Body 2", "info@example.com", Collections.emptyMap(), templateId1, Set.of("tag2", "tag3"));
            Main.apiCreateRelease("Release 3", "Body 3", "info@example.com", Collections.emptyMap(), templateId2, Set.of("tag1", "tag3"));

            List<String> matchesOr = Main.apiSearchByAudience(Set.of("tag1"), false);
            List<String> matchesAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);

            Assertions.assertEquals(2, matchesOr.size());
            Assertions.assertEquals(1, matchesAnd.size());
        }
    }
}