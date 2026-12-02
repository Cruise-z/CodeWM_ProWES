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
    }

    @Test
    public void testApiUpdateFieldAndSnapshot() {
        // Setup template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${custom.world}");
        Map<String, String> customFields = Map.of("world", "World");
        Set<String> tags = Set.of("news", "announcement");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                tags);

        // Update fields and check snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 3);  // Initial version + 2 updates
        assertEquals(versions.get(0), 1);
        assertEquals(versions.get(1), 2);
        assertEquals(versions.get(2), 3);
    }

    @Test
    public void testApiLifecycleTransitions() {
        // Setup template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${custom.world}");
        Map<String, String> customFields = Map.of("world", "World");
        Set<String> tags = Set.of("news", "announcement");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                tags);

        // Transition through states
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Check illegal transitions
        Exception e = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertTrue(e.getMessage().contains("Cannot publish non-REVIEW release"));
    }

    @Test
    public void testApiSearchByAudience() {
        // Setup templates and multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${custom.world}");
        Map<String, String> customFields = Map.of("world", "World");

        Set<String> tags1 = Set.of("news", "announcement");
        Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "Test Contact 1",
                customFields,
                templateId,
                tags1);

        Set<String> tags2 = Set.of("news", "event");
        Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "Test Contact 2",
                customFields,
                templateId,
                tags2);

        Set<String> tags3 = Set.of("sport");
        Main.apiCreateRelease(
                "Test Headline 3",
                "Test Body 3",
                "Test Contact 3",
                customFields,
                templateId,
                tags3);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("news", "announcement"), true);
        assertEquals(andResults.size(), 1);
        assertTrue(andResults.contains("rel-1"));  // Assuming rel-1 is the first release

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("news", "sport"), false);
        assertEquals(orResults.size(), 3);
        assertTrue(orResults.contains("rel-1"));  // News & Announcement
        assertTrue(orResults.contains("rel-2"));  // News & Event
        assertTrue(orResults.contains("rel-3"));  // Sport
    }
}