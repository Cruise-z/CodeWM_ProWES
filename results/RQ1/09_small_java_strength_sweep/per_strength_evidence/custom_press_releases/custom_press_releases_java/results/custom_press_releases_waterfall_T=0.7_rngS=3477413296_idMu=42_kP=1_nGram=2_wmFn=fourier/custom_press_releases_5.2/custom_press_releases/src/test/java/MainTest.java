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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields, templateId, tags);

        // Verify release creation
        assertNotNull(releaseId);
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields, templateId, tags);

        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Update body
        Main.apiUpdateField(releaseId, "body", "Updated body of the test release.");
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update published release (should throw exception)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Updated Headline");
        });
        assertEquals("Cannot update fields of a published release.", exception.getMessage());

        // Attempt to publish from draft state (should throw exception)
        String anotherReleaseId = Main.apiCreateRelease("Another Test Headline", "Another body of the test release.", "contact@example.com", customFields, templateId, tags);
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        assertEquals("Can only publish a REVIEW release.", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags for first release
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("example");

        // Define tags for second release
        Set<String> tags2 = new HashSet<>();
        tags2.add("example");
        tags2.add("another");

        // Create two releases with different tags
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is the body of the test release 1.", "contact@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is the body of the test release 2.", "contact@example.com", customFields, templateId, tags2);

        // Search by tags (AND operation)
        List<String> andSearchResult = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, andSearchResult.size());
        assertTrue(andSearchResult.contains(releaseId1));
        assertFalse(andSearchResult.contains(releaseId2));

        // Search by tags (OR operation)
        List<String> orSearchResult = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, orSearchResult.size());
        assertTrue(orSearchResult.contains(releaseId1));
        assertTrue(orSearchResult.contains(releaseId2));
    }

    @Test
    public void testRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! This is a test template.", renderedText);

        // Unknown placeholder remains unchanged
        String templateIdWithUnknown = Main.apiCreateTemplate("Test Template with Unknown", "Hello, ${unknown}! This is a test template.");
        String releaseIdWithUnknown = Main.apiCreateRelease("Test Headline with Unknown", "This is the body of the test release with unknown.", "contact@example.com", customFields, templateIdWithUnknown, tags);
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Hello, ${unknown}! This is a test template.", renderedTextWithUnknown);
    }
}