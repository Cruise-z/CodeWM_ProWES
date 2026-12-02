import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    private static final Store store = new Store();

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(new Template(store.nextTemplateId(), name, templateText));
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return store.createRelease(new Release(store.nextReleaseId(), templateId, headline, body, contact, custom, tags));
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.getRelease(releaseId);
        Template template = store.getTemplate(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateReleaseField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.changeState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getRelease(releaseId).state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getVersionNumbers(releaseId);
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleases(tags, matchAll);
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
            return String.format("T%03d", ++templateSeq);
        }

        public String nextReleaseId() {
            return String.format("R%03d", ++releaseSeq);
        }

        public String createTemplate(Template template) {
            templates.put(template.id, template);
            return template.id;
        }

        public String createRelease(Release release) {
            releases.put(release.id, release);
            release.snapshot();
            return release.id;
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = releases.get(releaseId);
            Validator.validateFields(release.headline, release.body, release.contact);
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
            release.snapshot();
        }

        public void changeState(String releaseId, State newState) {
            Release release = releases.get(releaseId);
            switch (newState) {
                case REVIEW:
                    if (release.state != State.DRAFT) {
                        throw new IllegalStateException("Cannot transition from " + release.state + " to REVIEW");
                    }
                    break;
                case PUBLISHED:
                    if (release.state != State.REVIEW) {
                        throw new IllegalStateException("Cannot transition from " + release.state + " to PUBLISHED");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid state transition requested");
            }
            release.state = newState;
        }

        public List<Integer> getVersionNumbers(String releaseId) {
            return releases.get(releaseId).versions.stream()
                    .map(v -> v.number)
                    .toList();
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            return releases.values().stream()
                    .filter(r -> matchAll ? r.tags.containsAll(tags) : !Collections.disjoint(r.tags, tags))
                    .map(r -> r.id)
                    .toList();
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
        int nextVersionNumber;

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
            this.nextVersionNumber = 1;
            snapshot();
        }

        void snapshot() {
            Version newVersion = new Version(
                    nextVersionNumber++,
                    headline,
                    body,
                    contact,
                    new HashMap<>(custom)
            );
            versions.add(newVersion);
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
            this.customCopy = customCopy;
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
            // Add more validation logic here if needed
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String renderedText = templateText;
            renderedText = renderedText.replace("{headline}", release.headline);
            renderedText = renderedText.replace("{body}", release.body);
            renderedText = renderedText.replace("{contact}", release.contact);
            for (Map.Entry<String, String> customField : release.custom.entrySet()) {
                renderedText = renderedText.replace("{" + customField.getKey() + "}", customField.getValue());
            }
            return renderedText;
        }
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}

// Unit tests
class MainTest {
    @Test
    void testInitialization() {
        Main.resetInMemoryStore();
        assertEquals(0, Main.apiGetVersionNumbers(Main.apiCreateRelease("h", "b", "c", Map.of(), "t", Set.of())).size());
    }

    @Test
    void testRenderingAndLifecycle() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\n{contact}\n{custom}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", Map.of("custom", "Custom Value"), templateId, Set.of("tag1", "tag2"));

        assertEquals("Initial Headline\nInitial Body\nInitial Contact\nCustom Value", Main.apiRenderPlainText(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
        assertEquals("Updated Headline\nInitial Body\nInitial Contact\nCustom Value", Main.apiRenderPlainText(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Too late"));
    }

    @Test
    void testSearchByAudience() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\n{contact}\n{custom}");
        Main.apiCreateRelease("h1", "b1", "c1", Map.of(), templateId, Set.of("tag1", "tag2"));
        Main.apiCreateRelease("h2", "b2", "c2", Map.of(), templateId, Set.of("tag2", "tag3"));
        Main.apiCreateRelease("h3", "b3", "c3", Map.of(), templateId, Set.of("tag1", "tag4"));

        assertEquals(Set.of("R001", "R003"), new LinkedHashSet<>(Main.apiSearchByAudience(Set.of("tag1", "tag2"), false)));
        assertEquals(Set.of(), new LinkedHashSet<>(Main.apiSearchByAudience(Set.of("tag1", "tag2"), true)));
        assertEquals(Set.of("R001", "R003"), new LinkedHashSet<>(Main.apiSearchByAudience(Set.of("tag1"), false)));
        assertEquals(Set.of(), new LinkedHashSet<>(Main.apiSearchByAudience(Set.of("non-existent"), false)));
    }
}