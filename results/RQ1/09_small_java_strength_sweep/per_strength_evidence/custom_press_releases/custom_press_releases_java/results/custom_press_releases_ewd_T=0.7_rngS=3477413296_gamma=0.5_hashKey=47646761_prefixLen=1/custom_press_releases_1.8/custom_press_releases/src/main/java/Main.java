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
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Cannot submit a non-DRAFT release.");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Cannot publish a non-REVIEW release.");
        }
    }

    public static String apiGetState(String releaseId) {
        return store.releases.get(releaseId).state.name();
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
        } else {
            for (String tag : tags) {
                if (releaseTags.contains(tag)) {
                    return true;
                }
            }
            return false;
        }
    }

    private static final Store store = new Store();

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
            return String.format("T%03d", ++templateSeq);
        }

        String nextReleaseId() {
            return String.format("R%03d", ++releaseSeq);
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        private final String id;
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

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
    }

    private static class Version {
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
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty.");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> values = new HashMap<>();
            values.put("headline", release.headline);
            values.put("body", release.body);
            values.put("contact", release.contact);
            values.putAll(release.custom);

            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                if (templateText.startsWith("${", i)) {
                    int j = templateText.indexOf('}', i);
                    if (j != -1) {
                        String key = templateText.substring(i + 2, j);
                        result.append(values.getOrDefault(key, "${" + key + "}"));
                        i = j + 1;
                    } else {
                        result.append(templateText.charAt(i));
                        i++;
                    }
                } else {
                    result.append(templateText.charAt(i));
                    i++;
                }
            }
            return result.toString();
        }
    }

    private static enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}

// ## src/test/java/MainTest.java
class MainTest {

    @Test
    void testInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact us: ${contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("tag1", "tag2"));
        assertEquals("Hello Test Headline, Test Body - Contact us: Test Contact", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "", "", Map.of(), templateId, Set.of());
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
    }

    @Test
    void testAudienceTagSearch() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "");

        String releaseId1 = Main.apiCreateRelease("", "", "", Map.of(), templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("", "", "", Map.of(), templateId, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("", "", "", Map.of(), templateId, Set.of("tag4"));

        assertEquals(Set.of(releaseId1, releaseId2), new HashSet<>(Main.apiSearchByAudience(Set.of("tag2"), false)));
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("tag2", "tag3"), true));
        assertEquals(List.of(), Main.apiSearchByAudience(Set.of("nonexistent"), true));
    }
}