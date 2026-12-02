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
    public void testDeterministicInitAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is your {content}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Sample body text", "alice@example.com", customFields, templateId, tags);

        // Render plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your notification.", renderedText,
            "Rendered text should correctly substitute placeholders");

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {undefined}, this is your {content}.";
        Main.apiUpdateField(templateId, "text", templateWithUnknownPlaceholder);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello {undefined}, this is your notification.", renderedText,
            "Unknown placeholders should remain unchanged");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}. Contact us at {contact}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");
        customFields.put("contact", "bob@example.com");
        Set<String> tags = new HashSet<>();
        tags.add("update");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial body text", "bob@example.com", customFields, templateId, tags);

        // Validate initial state is DRAFT
        assertEquals(Main(apiGetState(releaseId),.State.DRAFT.name(),
            "Initial state should be DRAFT");

        // Update a field and check new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size(), "There should be two versions after update.");
        assertTrue(versionNumbers.contains(2), "New version number should be 2.");

        // Submit and check state transition
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), State.REVIEW.name(),
            "State should be REVIEW after submission.");

        // Publish and check state transition
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), State.PUBLISHED.name(),
            "State should be PUBLISHED after publication.");

        // Ensure updates are rejected in PUBLISHED state
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Updated body text");
        });
        assertEquals("Update not allowed in PUBLISHED state.", exception.getMessage(),
            "Updates should not be allowed in PUBLISHED state.");
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");
        String releaseId1 = Main.apiCreateRelease("Alice Headline", "Alice message", "alice@example.com", customFields, Main.apiCreateTemplate("Template 1", "Hello {name}. This is your {content}."), tags1);

        customFields.put("name", "Bob");
        customFields.put("content", "reminder");
        Set<String> tags2 = new HashSet<>();
        tags2.add("reminder");
        String releaseId2 = Main.apiCreateRelease("Bob Headline", "Bob message", "bob@example.com", customFields, Main.apiCreateTemplate("Template 2", "Hello {name}. This is your {content}."), tags2);

        // Search with OR semantics (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("news", "reminder")), false);
        assertEquals(2, matchingReleasesOr.size(), "Two releases should match OR condition.");

        // Search with AND semantics (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("news", "reminder")), true);
        assertEquals(0, matchingReleasesAnd.size(), "No.release should match AND condition with mismatch.");

        // Search with full match in AND semantics
        List<String> matchingReleasesAndWithMatch = Main.apiSearchByAudience(new HashSet<>(List.of("news", "update")), true);
        assertEquals(1, matchingReleasesAndWithMatch.size(), "One release should match AND condition with full match.");
        assertEquals(releaseId1, matchingReleasesAndWithMatch.get(0), "Correct release should match AND condition.");
    }
}