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
                "initial.contact@example.com",
                customFields,
                templateId,
                tags);

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body content.");
        Main.apiUpdateField(releaseId, "contact", "updated.contact@example.com");
        Main.apiUpdateField(releaseId, "customField1", "UpdatedValue1");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = Set.of("audienceA", "audienceB");
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                customFields,
                templateId,
                tags1);

        Set<String> tags2 = Set.of("audienceA", "audienceC");
        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                customFields,
                templateId,
                tags2);

        Set<String> tags3 = Set.of("audienceB", "audienceC");
        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact3@example.com",
                customFields,
                templateId,
                tags3);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("audienceA", "audienceB"), true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId1));

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("audienceB", "audienceC"), false);
        assertEquals(3, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));
    }

    @Test
    public void testRendering() {
        // Create a template
        String templateText = "Hello ${headline}, ${body}. Contact us at ${contact}. Custom field: ${customField1}";
        String templateId = Main.apiCreateTemplate("Test Template", templateText);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Special Value");

        Set<String> tags = Set.of("audienceA");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                tags);

        // Render the release and verify the output
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Hello Test Headline, This is a test body. Contact us at contact@example.com. Custom field: Special Value";
        assertEquals(expectedText, renderedText);

        // Render with an unknown placeholder
        String templateTextWithUnknownPlaceholder = templateText + " Unknown placeholder: ${unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Test Template With Unknown Placeholder", templateTextWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateIdWithUnknownPlaceholder,
                tags);

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        String expectedTextWithUnknownPlaceholder = "Hello Test Headline, This is a test body. Contact us at contact@example.com. Custom field: Special Value Unknown placeholder: ${unknown}";
        assertEquals(expectedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }
}