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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");
        customFields.put("customField2", "Value2");

        Set<String> tags = Set.of("audienceA", "audienceB");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                tags);

        // Verify the release was created correctly
        assertNotNull(releaseId);
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = Set.of("audienceA");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Initial body content.",
                "contact@example.com",
                customFields,
                templateId,
                tags);

        // Update fields and verify a new version is created
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body content.");
        Main.apiUpdateField(releaseId, "contact", "updated-contact@example.com");
        Main.apiUpdateField(releaseId, "customField1", "UpdatedValue1");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit the release and verify state transition
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release and verify state transition
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audienceA", "audienceB"));
        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audienceB", "audienceC"));
        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audienceA"));

        // Search with OR semantics (matchAll = false)
        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("audienceA"), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId3));
        assertFalse(searchResultsOr.contains(releaseId2));

        // Search with AND semantics (matchAll = true)
        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("audienceA", "audienceB"), true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId3));
    }

    @Test
    public void testRenderingPlainText() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        Set<String> tags = Set.of("audienceA");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body Content.",
                "contact@example.com",
                customFields,
                templateId,
                tags);

        // Render plain text and verify placeholder substitution
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body Content. Contact us at contact@example.com.", renderedText);
    }
}