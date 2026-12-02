import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testApiCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${custom.world}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = Map.of("world", "World");
        Set<String> tags = Set.of("news", "announcement");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                tags);

        assertNotNull(releaseId);
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Render the release to plain text
        String plainText = Main.apiRenderPlainText(releaseId);
        assertEquals(plainText, "Hello World");
    }

    @Test
    public void testApiLifecycleAndVersioning() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${custom.world}");
        assertNotNull(templateId);

        Map<String, String> customFields = Map.of("world", "World");
        Set<String> tags = Set.of("news", "announcement");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                tags);

        assertNotNull(releaseId);
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 1);
        assertEquals(versions.get(0), 1);

        // Update the release and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 2);
        assertEquals(versions.get(1), 2);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });
    }

    @Test
    public void testApiSearchByAudience() {
        // Create multiple releases with different tags
        Map<String, String> customFields = Map.of("world", "World");
        Set<String> tags1 = Set.of("news", "announcement");
        Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "Test Contact 1",
                customFields,
                Main.apiCreateTemplate("Test Template 1", "Template 1 Text"),
                tags1);

        Map<String, String> customFields2 = Map.of("universe", "Universe");
        Set<String> tags2 = Set.of("science", "discovery");
        Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "Test Contact 2",
                customFields2,
                Main.apiCreateTemplate("Test Template 2", "Template 2 Text"),
                tags2);

        Map<String, String> customFields3 = Map.of("greetings", "Greetings");
        Set<String> tags3 = Set.of("news", "greeting");
        Main.apiCreateRelease(
                "Test Headline 3",
                "Test Body 3",
                "Test Contact 3",
                customFields3,
                Main.apiCreateTemplate("Test Template 3", "Template 3 Text"),
                tags3);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("news", "greeting"), true);
        assertEquals(andResults.size(), 1);
        assertTrue(andResults.contains("rel-3"));

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("news", "discovery"), false);
        assertEquals(orResults.size(), 3);
        assertTrue(orResults.contains("rel-1"));
        assertTrue(orResults.contains("rel-2"));
        assertTrue(orResults.contains("rel-3"));
    }
}