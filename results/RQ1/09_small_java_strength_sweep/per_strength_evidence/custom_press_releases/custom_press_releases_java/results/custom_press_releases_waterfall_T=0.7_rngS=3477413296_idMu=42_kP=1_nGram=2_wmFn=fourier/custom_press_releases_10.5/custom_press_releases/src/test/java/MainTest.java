import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Define release fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define release tags
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Verify release creation
        assertNotNull(releaseId);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Define release fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define release tags
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Update a field
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("UPDATED", Main.apiGetVersionNumbers(releaseId).toString());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state (should throw)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in a PUBLISHED state.", exception.getMessage());

        // Attempt to publish from DRAFT state (should throw)
        // Reset state for testing
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);
        Main.apiPublish(releaseId); // This should not be allowed directly, thus will fail

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a release in REVIEW state.", exception.getMessage());
    }

    @Test
    public void testRenderingAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! Version ${version}.");

        // Define release fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("version", "1.0");

        // Define release tags
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! Version 1.0.", renderedText);

        // Update a field and verify versioning
        Main.apiUpdateField(releaseId, "version", "2.0");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Re-render after update
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! Version 2.0.", renderedText);
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Define release fields for first release
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        // Define release tags for first release
        Set<String> tags1 = new HashSet<>();
        tags1.add("TestTag");
        tags1.add("Alpha");

        // Create first release
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is a test body 1.", "contact1@example.com", customFields1, templateId, tags1);

        // Define release fields for second release
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        // Define release tags for second release
        Set<String> tags2 = new HashSet<>();
        tags2.add("TestTag");
        tags2.add("Beta");

        // Create second release
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is a test body 2.", "contact2@example.com", customFields2, templateId, tags2);

        // Search by tags (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId1, resultsAnd.get(0));

        // Search by tags (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}