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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify initial state and versioning
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Attempt to update in REVIEW state (should throw)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state (should throw)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Yet Another Headline"));
    }

    @Test
    public void testRenderingAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustom: {customField}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: test@example.com\nCustom: customValue", renderedText);

        // Update headline and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(2, versionNumbers.get(1).intValue());

        // Re-render after update
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nTest Body\nContact: test@example.com\nCustom: customValue", updatedRenderedText);
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create releases with different tags
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with AND semantics
        List<String> andSearchResult = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, andSearchResult.size());
        assertEquals(releaseId1, andSearchResult.get(0));

        // Search with OR semantics
        List<String> orSearchResult = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, orSearchResult.size());
        assertTrue(orSearchResult.contains(releaseId1));
        assertTrue(orSearchResult.contains(releaseId2));
    }
}