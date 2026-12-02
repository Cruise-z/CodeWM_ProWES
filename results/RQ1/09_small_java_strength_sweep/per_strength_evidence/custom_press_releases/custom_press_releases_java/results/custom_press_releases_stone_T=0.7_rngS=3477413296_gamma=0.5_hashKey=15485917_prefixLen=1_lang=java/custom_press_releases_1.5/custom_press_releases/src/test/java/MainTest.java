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

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body content.");
        Main.apiUpdateField(releaseId, "customField1", "Updated Value1");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 3 updates
        assertTrue(versionNumbers.contains(1)); // Initial version
        assertTrue(versionNumbers.contains(2)); // First update
        assertTrue(versionNumbers.contains(3)); // Second update

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempt to update");
        });
        assertEquals("Cannot update fields in PUBLISHED state.", exception.getMessage());

        // Verify invalid transitions throw exceptions
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot publish from PUBLISHED state.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = Set.of("audienceA", "audienceB");
        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Body content 1.",
                "contact@example.com",
                customFields,
                templateId,
                tags1);

        Set<String> tags2 = Set.of("audienceA");
        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Body content 2.",
                "contact@example.com",
                customFields,
                templateId,
                tags2);

        Set<String> tags3 = Set.of("audienceB");
        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "Body content 3.",
                "contact@example.com",
                customFields,
                templateId,
                tags3);

        // Search with matchAll = false (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("audienceA"), false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with matchAll = true (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("audienceA", "audienceB"), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));

        // Search with non-existent tag
        List<String> resultsNonExistent = Main.apiSearchByAudience(Set.of("audienceC"), false);
        assertEquals(0, resultsNonExistent.size());
    }

    @Test
    public void testRendering() {
        // Create a template with placeholders
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}. ${customField1}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Special Value");

        Set<String> tags = Set.of("audienceA");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body Content",
                "contact@example.com",
                customFields,
                templateId,
                tags);

        // Render the release as plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body Content. Contact us at contact@example.com. Special Value", renderedText);
    }
}