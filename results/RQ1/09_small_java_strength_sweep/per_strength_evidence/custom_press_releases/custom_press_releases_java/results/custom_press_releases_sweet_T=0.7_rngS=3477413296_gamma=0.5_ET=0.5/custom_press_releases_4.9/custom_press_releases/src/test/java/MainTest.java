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
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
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

        // Check version count and states
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Ensure further updates are rejected after publish
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline After Publish"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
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

        Set<String> tags3 = new HashSet<>();
        tags3.add("update");

        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is your {{content}}.");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Content 1.", "contact1@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Content 2.", "contact2@example.com", customFields, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Content 3.", "contact3@example.com", customFields, templateId, tags3);

        // Search with OR (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("news", "event")), false);
        assertEquals(3, orSearchResults.size());

        // Search with AND (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("news", "update")), true);
        assertEquals(1, andSearchResults.size());
        assertEquals(releaseId1, andSearchResults.get(0));

        // Search with no matches
        List<String> noMatchResults = Main.apiSearchByAudience(new HashSet<>(List.of("nonexistent")), false);
        assertEquals(0, noMatchResults.size());

        // Search with no tags
        List<String> noTagsSearchResults = Main.apiSearchByAudience(new HashSet<>(), false);
        assertEquals(0, noTagsSearchResults.size());
    }
}