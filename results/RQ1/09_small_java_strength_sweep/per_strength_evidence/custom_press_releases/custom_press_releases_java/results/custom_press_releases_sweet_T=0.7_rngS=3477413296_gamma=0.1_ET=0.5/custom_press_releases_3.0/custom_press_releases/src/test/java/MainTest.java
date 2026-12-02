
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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom: {{custom_field}}");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Sample Headline",
                "This is the body of the release.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(List.of("audience1", "audience2"))
        );

        // Render the plain text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Sample Headline\nBody: This is the body of the release.\nContact: contact@example.com\nCustom: Custom Value", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}\nUnknown: {{unknown_placeholder}}";
        templateId = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);

        releaseId = Main.apiCreateRelease(
                "Another Headline",
                "Another body.",
                "another_contact@example.com",
                customFields,
                templateId,
                new HashSet<>(List.of("audience3"))
        );

        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Another Headline\nUnknown: {{unknown_placeholder}}", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial body.",
                "initial_contact@example.com",
                customFields,
                templateId,
                new HashSet<>(List.of("audience1"))
        );

        // Verify initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body.");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        Main.apiUpdateField(releaseId, "custom_field", "Updated Custom Value");

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4, 5), versionNumbers);

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify that updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempted Update");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Verify invalid transitions
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish from REVIEW state", exception.getMessage());

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit from DRAFT state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Text");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Text");

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                customFields,
                templateId1,
                new HashSet<>(List.of("tagA", "tagB"))
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                customFields,
                templateId2,
                new HashSet<>(List.of("tagB", "tagC"))
        );

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact3@example.com",
                customFields,
                templateId1,
                new HashSet<>(List.of("tagA", "tagC"))
        );

        // Verify OR search (matchAll=false)
        List<String> orSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("tagA", "tagD")), false);
        assertEquals(List.of(releaseId1, releaseId3), orSearchResult);

        // Verify AND search (matchAll=true)
        List<String> andSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("tagA", "tagC")), true);
        assertEquals(List.of(releaseId3), andSearchResult);

        // Verify deterministic ordering
        List<String> orderedSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("tagB")), false);
        assertEquals(List.of(releaseId1, releaseId2), orderedSearchResult);
    }
}