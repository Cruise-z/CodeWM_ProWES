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
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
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

        // Update a field
        Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update a field after publishing should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Updated Headline");
        });
        assertEquals("Cannot update fields of a published release.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        // Define tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("example");

        // Create a release
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is the body of the test release 1.", "contact1@example.com", customFields1, templateId, tags1);

        // Define custom fields for second release
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        // Define tags for second release
        Set<String> tags2 = new HashSet<>();
        tags2.add("example");
        tags2.add("another");

        // Create a second release
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is the body of the test release 2.", "contact2@example.com", customFields2, templateId, tags2);

        // Search by tags with matchAll = false
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(Set.of("test")), false);
        assertEquals(2, resultsOr.size());

        // Search by tags with matchAll = true
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("test", "example")), true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId1, resultsAnd.get(0));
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

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! This is a test template.", renderedText);

        // Update a field and check rendering
        Main.apiUpdateField(releaseId, "name", "Bob");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Bob! This is a test template.", renderedText);
    }
}