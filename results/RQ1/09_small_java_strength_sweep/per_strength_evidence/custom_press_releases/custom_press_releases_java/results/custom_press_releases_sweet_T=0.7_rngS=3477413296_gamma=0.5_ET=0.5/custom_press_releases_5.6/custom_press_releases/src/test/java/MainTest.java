import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is your {{content}}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Test Headline", "Detailed content.", "contact@example.com", customFields, templateId, tags);

        // Render release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your notification.", renderedText);

        // Verify placeholders not found are left unchanged
        String templateWithUnknownPlaceholder = "Hello {{name}}, this is your {{content}}. This is unknown {{foo}}.";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("TemplateWithUnknownPlaceholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Test Headline", "Detailed content.", "contact@example.com", customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello Alice, this is your notification. This is unknown {{foo}}.", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is your {{content}}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial content.", "initial_contact@example.com", customFields, templateId, tags);

        // Update the fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated content.");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        Main.apiUpdateField(releaseId, "custom_field", "custom_value");

        // Check version count and state transitions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());

        assertEquals(Main.Draft.name(), Main.apiGetState(releaseId));

        // Submit
        Main.apiSubmit(releaseId);
        assertEquals(Main.Review.name(), Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        assertEquals(Main.Published.name(), Main.apiGetState(releaseId));

        // Ensure no updates allowed in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline After Publish"));
        assertEquals(Main.Published.name(), Main.apiGetState(releaseId)); // State shouldn't change after failed attempt

        // Ensure invalid lifecycle transitions are rejected
        Main.resetInMemoryStore(); // Reset store to start afresh
        String newReleaseId = Main.apiCreateRelease("Initial Headline", "Initial content.", "initial_contact@example.com", customFields, templateId, tags);
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(newReleaseId)); // Publish from DRAFT state directly
        assertEquals(Main.Draft.name(), Main.apiGetState(newReleaseId)); // State shouldn't change after failed attempt
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        Map<String, String> commonCustomFields = new HashMap<>();
        commonCustomFields.put("author", "John Doe");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");

        Set<String> tags3 = new HashSet<>();
        tags3.add("update");

        String templateId1 = Main.apiCreateTemplate("Template 1", "Content for template 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content for template 2");
        String templateId3 = Main.apiCreateTemplate("Template 3", "Content for template 3");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Content 1", "contact1@example.com", commonCustomFields, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Content 2", "contact2@example.com", commonCustomFields, templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Content 3", "contact3@example.com", commonCustomFields, templateId3, tags3);

        // Perform OR (matchAll=false) search
        List<String> orSearchResult = Main.apiSearchByAudience(tags1, false);
        assertEquals(3, orSearchResult.size());

        // Perform AND (matchAll=true) search
        List<String> andSearchResult = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, andSearchResult.size());
        assertTrue(andSearchResult.contains(releaseId1), "Expected releaseId1 in AND search results");
    }
}