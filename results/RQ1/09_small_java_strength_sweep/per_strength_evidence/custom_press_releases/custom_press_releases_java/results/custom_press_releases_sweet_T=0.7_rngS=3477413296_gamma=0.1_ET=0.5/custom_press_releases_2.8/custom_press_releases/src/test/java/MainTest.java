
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

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        Set<String> tags1 = new HashSet<>(List.of("audience1", "audience2"));
        Set<String> tags2 = new HashSet<>(List.of("audience2", "audience3"));
        Set<String> tags3 = new HashSet<>(List.of("audience1", "audience3"));

        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                new HashMap<>(),
                templateId,
                tags1
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                new HashMap<>(),
                templateId,
                tags2
        );

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact3@example.com",
                new HashMap<>(),
                templateId,
                tags3
        );

        // Search with matchAll=false (OR)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience1")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId3));
        assertFalse(orResults.contains(releaseId2));

        orResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience2")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertFalse(orResults.contains(releaseId3));

        // Search with matchAll=true (AND)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience2")), true);
        assertTrue(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId2));
        assertFalse(andResults.contains(releaseId3));

        andResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience3")), true);
        assertTrue(andResults.contains(releaseId3));
        assertFalse(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId2));
    }
}