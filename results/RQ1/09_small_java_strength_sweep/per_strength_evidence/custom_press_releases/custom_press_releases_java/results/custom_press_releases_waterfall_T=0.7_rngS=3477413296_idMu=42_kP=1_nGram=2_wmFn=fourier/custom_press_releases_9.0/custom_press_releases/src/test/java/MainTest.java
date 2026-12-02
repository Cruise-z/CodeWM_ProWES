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
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Update field
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try updating in published state (should throw)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in a PUBLISHED state.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        Set<String> tags1 = new HashSet<>();
        tags1.add("TestTag");
        tags1.add("Alpha");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is a test body 1.", "contact1@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = new HashSet<>();
        tags2.add("TestTag");
        tags2.add("Beta");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is a test body 2.", "contact2@example.com", customFields2, templateId, tags2);

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("TestTag");
        searchTagsAnd.add("Alpha");
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultAnd.size());
        assertTrue(resultAnd.contains(releaseId1));

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("TestTag");
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultOr.size());
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));
    }

    @Test
    public void testRenderingWithPlaceholders() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! Contact us at ${contact}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("contact", "contact@example.com");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! Contact us at contact@example.com.", renderedText);

        // Unknown placeholder remains unchanged
        String templateIdUnknown = Main.apiCreateTemplate("Test Template Unknown", "Hello, ${unknown}!");
        String releaseIdUnknown = Main.apiCreateRelease("Test Headline Unknown", "This is a test body unknown.", "contact@unknown.com", new HashMap<>(), templateIdUnknown, new HashSet<>());
        String renderedTextUnknown = Main.apiRenderPlainText(releaseIdUnknown);
        assertEquals("Hello, ${unknown}!", renderedTextUnknown);
    }
}