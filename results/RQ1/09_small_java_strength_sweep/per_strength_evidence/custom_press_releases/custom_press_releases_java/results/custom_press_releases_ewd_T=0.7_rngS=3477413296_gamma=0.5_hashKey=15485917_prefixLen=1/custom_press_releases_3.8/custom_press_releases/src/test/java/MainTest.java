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

        // Create a release
        Map<String, String> customFields = Map.of("world", "Universe");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("tag1", "tag2"))
        );
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Universe", renderedText);
    }

    @Test
    public void testApiLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${custom.world}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = Map.of("world", "Universe");
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("tag1"))
        );
        assertNotNull(releaseId);

        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1)); // Initial version
        assertTrue(versionNumbers.contains(2)); // After updates

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });
    }

    @Test
    public void testApiSearchByAudience() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${custom.world}");
        assertNotNull(templateId);

        // Create releases with different tags
        Map<String, String> customFields = Map.of("world", "Universe");
        String releaseId1 = Main.apiCreateRelease(
                "Headline1",
                "Body1",
                "Contact1",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("tag1"))
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline2",
                "Body2",
                "Contact2",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("tag1", "tag2"))
        );
        assertNotNull(releaseId2);

        // Search with AND semantics
        List<String> searchWithAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertEquals(1, searchWithAnd.size());
        assertEquals(releaseId2, searchWithAnd.get(0));

        // Search with OR semantics
        List<String> searchWithOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag3")), false);
        assertEquals(2, searchWithOr.size());
        assertTrue(searchWithOr.contains(releaseId1));
        assertTrue(searchWithOr.contains(releaseId2));
    }
}