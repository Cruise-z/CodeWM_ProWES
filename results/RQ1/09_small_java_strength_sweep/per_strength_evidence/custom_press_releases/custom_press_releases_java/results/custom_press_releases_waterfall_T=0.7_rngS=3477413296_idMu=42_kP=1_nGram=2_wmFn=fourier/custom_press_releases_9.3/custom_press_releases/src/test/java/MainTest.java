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
        Main.apiPublish(releaseId); // This should not be allowed directly, thus should throw
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a release in REVIEW state.", publishException.getMessage());
    }

    @Test
    public void testRenderingAndPlaceholderSubstitution() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! Contact us at ${contact}.");

        // Define release fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("contact", "contact@example.com");

        // Define release tags
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! Contact us at contact@example.com.", renderedText);

        // Unknown placeholders should remain unchanged
        templateId = Main.apiCreateTemplate("Test Template", "Hello, ${unknownPlaceholder}!");
        releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, ${unknownPlaceholder}!", renderedText);
    }

    @Test
    public void testAudienceTagSearch() {
        // Create template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Define release fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define release tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("TestTag");
        tags1.add("Alpha");

        Set<String> tags2 = new HashSet<>();
        tags2.add("TestTag");
        tags2.add("Beta");

        // Create releases
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is a test body.", "contact@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is another test body.", "contact@example.com", customFields, templateId, tags2);

        // Search by tags (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));

        // Search by tags (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("Alpha");
        searchTagsOr.add("Beta");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}