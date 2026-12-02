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

        // Define custom fields for release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags for release
        Set<String> tags = new HashSet<>();
        tags.add("Test");
        tags.add("Example");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields, templateId, tags);

        // Verify release creation
        assertNotNull(releaseId);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields for release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags for release
        Set<String> tags = new HashSet<>();
        tags.add("Test");
        tags.add("Example");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields, templateId, tags);

        // Update a field
        Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try updating a field after publishing (should throw exception)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Updated Body");
        });
        assertEquals("Cannot update fields of a published release.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields for release
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        // Define tags for release
        Set<String> tags1 = new HashSet<>();
        tags1.add("Test");
        tags1.add("Example");

        // Create a release
        String releaseId1 = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields1, templateId, tags1);

        // Define custom fields for another release
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        // Define tags for another release
        Set<String> tags2 = new HashSet<>();
        tags2.add("Test");

        // Create another release
        String releaseId2 = Main.apiCreateRelease("Another Test Headline", "This is another body of the test release.", "contact2@example.com", customFields2, templateId, tags2);

        // Search by tags (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));

        // Search by tags (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }

    @Test
    public void testRenderingPlainText() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields for release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags for release
        Set<String> tags = new HashSet<>();
        tags.add("Test");
        tags.add("Example");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! This is a test template.", renderedText);

        // Update a field and check rendering again
        Main.apiUpdateField(releaseId, "name", "Bob");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Bob! This is a test template.", renderedText);
    }
}