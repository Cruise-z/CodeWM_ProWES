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
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update published release (should throw)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields of a PUBLISHED release.", exception.getMessage());

        // Attempt to publish from draft (should throw)
        String anotherReleaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);
        Main.apiPublish(anotherReleaseId);
        assertEquals("Can only publish a REVIEW release.", exception.getMessage());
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
        String releaseId1 = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = new HashSet<>();
        tags2.add("TestTag");
        tags2.add("Beta");
        String releaseId2 = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields2, templateId, tags2);

        // Search by tags with matchAll = false
        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("TestTag");
        List<String> result1 = Main.apiSearchByAudience(searchTags1, false);
        assertTrue(result1.contains(releaseId1));
        assertTrue(result1.contains(releaseId2));

        // Search by tags with matchAll = true
        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("TestTag");
        searchTags2.add("Alpha");
        List<String> result2 = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(1, result2.size());
        assertEquals(releaseId1, result2.get(0));
    }

    @Test
    public void testRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! Contact us at ${email}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("email", "alice@example.com");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! Contact us at alice@example.com.", renderedText);

        // Unknown placeholder remains unchanged
        String templateId2 = Main.apiCreateTemplate("Test Template 2", "Hello, ${unknown}!");
        String releaseId2 = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", new HashMap<>(), templateId2, new HashSet<>());
        String renderedText2 = Main.apiRenderPlainText(releaseId2);
        assertEquals("Hello, ${unknown}!", renderedText2);
    }
}