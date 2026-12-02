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
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your notification.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {{name}}, this is your {{unknown}}.";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template with Unknown", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateIdWithUnknown, tags);
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Hello Alice, this is your {{unknown}}.", renderedTextWithUnknown);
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
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and verify state transition
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish and verify state transition
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceB");
        tags2.add("audienceC");

        Set<String> tags3 = new HashSet<>();
        tags3.add("audienceD");

        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is your {{content}}.");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test1@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test2@example.com", customFields, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "test3@example.com", customFields, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        Set<String> queryTagsOr = new HashSet<>();
        queryTagsOr.add("audienceB");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(queryTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), matchingReleasesOr);

        // Search with AND semantics (matchAll=true)
        Set<String> queryTagsAnd = new HashSet<>();
        queryTagsAnd.add("audienceB");
        queryTagsAnd.add("audienceC");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(queryTagsAnd, true);
        assertEquals(List.of(releaseId2), matchingReleasesAnd);
    }
}