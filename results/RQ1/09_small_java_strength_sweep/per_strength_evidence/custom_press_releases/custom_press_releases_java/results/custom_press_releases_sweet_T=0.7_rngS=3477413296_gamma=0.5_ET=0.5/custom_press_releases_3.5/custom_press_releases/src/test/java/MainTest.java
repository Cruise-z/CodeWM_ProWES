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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is your {content}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "alice@example.com", customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your notification.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {unknown}, this is your {content}.";
        String newTemplateId = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String newReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "bob@example.com", customFields, newTemplateId, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(newReleaseId);
        assertEquals("Hello {unknown}, this is your notification.", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is your {content}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "alice@example.com", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "customValue");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertTrue(exception.getMessage().contains("Release can only be published when it's in REVIEW state."));

        // Ensure invalid transitions throw
        Main.resetInMemoryStore();
        String newReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "alice@example.com", customFields, templateId, tags);
        Main.apiPublish(newReleaseId);
        assertTrue(exception.getMessage().contains("Release can only be published when it's in REVIEW state."));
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
        tags3.add("event");

        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is your {content}.");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "alice@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "bob@example.com", customFields, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "charlie@example.com", customFields, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(3, matchingReleaseIdsOr.size());

        // Search with AND semantics (matchAll=true)
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, matchingReleaseIdsAnd.size());
        assertEquals(releaseId1, matchingReleaseIdsAnd.get(0));
    }
}