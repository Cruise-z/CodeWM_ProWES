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
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertEquals("Release can only be published from REVIEW state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        tags2.add("event");

        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is your {{content}}.");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Detailed content.", "contact@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Detailed content.", "contact@example.com", customFields, templateId, tags2);

        // Search with matchAll=false (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with matchAll=true (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId2));

        // Search with an empty query set (no matches)
        List<String> resultsEmptyQuery = Main.apiSearchByAudience(new HashSet<>(), false);
        assertTrue(resultsEmptyQuery.isEmpty());
    }
}