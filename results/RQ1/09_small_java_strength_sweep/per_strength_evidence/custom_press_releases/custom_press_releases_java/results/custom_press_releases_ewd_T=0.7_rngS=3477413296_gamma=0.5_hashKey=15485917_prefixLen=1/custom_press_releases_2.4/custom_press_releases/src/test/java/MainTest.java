import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello ${headline}, ${body}, Contact us at ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release
        String headline = "Welcome";
        String body = "This is a test body.";
        String contact = "test@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("testField", "testValue");
        Set<String> tags = Set.of("test", "sample");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome, This is a test body., Contact us at test@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}, Contact us at ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("testField", "testValue");
        Set<String> tags = Set.of("test", "sample");
        String releaseId = Main.apiCreateRelease("Welcome", "Initial body", "test@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial version + 2 updates

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should fail");
        });

        // Verify invalid transitions throw
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Test Template 1", "Template 1 Text");
        String templateId2 = Main.apiCreateTemplate("Test Template 2", "Template 2 Text");

        // Create releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("testField", "testValue");
        Set<String> tags1 = Set.of("tag1", "tag2");
        Set<String> tags2 = Set.of("tag1", "tag3");
        Set<String> tags3 = Set.of("tag4");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "test@example.com", customFields, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "test@example.com", customFields, templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "test@example.com", customFields, templateId1, tags3);

        // Search with matchAll = false (OR logic)
        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tag1", "tag4"), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));
        assertTrue(searchResultsOr.contains(releaseId3));

        // Search with matchAll = true (AND logic)
        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag4"), true);
        assertFalse(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId3));

        // Search with non-existing tags
        List<String> searchResultsNonExisting = Main.apiSearchByAudience(Set.of("tag5", "tag6"), false);
        assertTrue(searchResultsNonExisting.isEmpty());
    }
}