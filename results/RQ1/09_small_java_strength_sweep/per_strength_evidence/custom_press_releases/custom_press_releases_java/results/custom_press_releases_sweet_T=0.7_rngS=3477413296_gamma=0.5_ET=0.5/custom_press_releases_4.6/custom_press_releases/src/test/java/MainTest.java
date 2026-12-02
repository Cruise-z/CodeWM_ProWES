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

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your notification.", renderedText);

        // Verify placeholder substitution with unknown placeholder remains unchanged
        String templateWithUnknownPlaceholder = "Hello {{name}}, this is your {{content}}. This is unknown {{placeholder}}.";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Test Headline", "Detailed content.", "contact@example.com", customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello Alice, this is your notification. This is unknown {{placeholder}}.", renderedTextWithUnknownPlaceholder);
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

        String releaseId = Main.apiCreateRelease("Test Headline", "Detailed content.", "contact@example.com", customFields, templateId, tags);

        // Update the fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated detailed content.");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        // Check version count
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Submit and Publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify the state transition
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no updates are possible after publish
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Release can only be submitted from DRAFT state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");
        String templateId3 = Main.apiCreateTemplate("Template 3", "Content 3");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("field1", "value1");
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field2", "value2");
        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("field3", "value3");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        tags2.add("promotion");

        Set<String> tags3 = new HashSet<>();
        tags3.add("update");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields3, templateId3, tags3);

        // Search with OR (matchAll = false)
        Set<String> queryTagsOr = new HashSet<>();
        queryTagsOr.add("news");
        List<String> matchingIdsOr = Main.apiSearchByAudience(queryTagsOr, false);
        assertTrue(matchingIdsOr.contains(releaseId1));
        assertTrue(matchingIdsOr.contains(releaseId2));
        assertFalse(matchingIdsOr.contains(releaseId3));

        // Search with AND (matchAll = true)
        Set<String> queryTagsAnd = new HashSet<>();
        queryTagsAnd.add("news");
        queryTagsAnd.add("update");
        List<String> matchingIdsAnd = Main.apiSearchByAudience(queryTagsAnd, true);
        assertTrue(matchingIdsAnd.contains(releaseId1));
        assertFalse(matchingIdsAnd.contains(releaseId2));
        assertFalse(matchingIdsAnd.contains(releaseId3));
    }
}