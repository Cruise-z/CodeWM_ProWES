import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testTemplateAndReleaseCreation() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! Contact us at ${contact} for more info.");

        // Validate template creation
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("contact", "alice@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());
    }

    @Test
    void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial body.", "bob@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body.");
        Main.apiUpdateField(releaseId, "customField", "CustomValue");

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial, Updated, Updated again
    }

    @Test
    void testAudienceTagSearch() {
        // Create template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Charlie");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1.", "charlie@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "David");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2.", "david@example.com", customFields2, templateId, tags2);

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
    void testRenderingAndPlaceholderSubstitution() {
        // Create template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! Contact us at ${contact} for more info.");

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Eve");
        customFields.put("contact", "eve@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Eve! Contact us at eve@example.com for more info.", renderedText);

        // Update field and render again
        Main.apiUpdateField(releaseId, "name", "Frank");
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Frank! Contact us at eve@example.com for more info.", updatedRenderedText);
    }
}