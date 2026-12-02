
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
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom: {{customField}}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, new HashSet<>());

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: example@example.com\nCustom: Custom Value", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}\nUnknown: {{unknownPlaceholder}}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template with Unknown", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", new HashMap<>(), templateIdWithUnknown, new HashSet<>());
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Headline: Example Headline\nUnknown: {{unknownPlaceholder}}", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, new HashSet<>());

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Verify invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        Set<String> tags3 = new HashSet<>(List.of("tag1", "tag3", "tag4"));

        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", new HashMap<>(), templateId, tags3);

        // Search with matchAll=false (OR semantics)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), matchingReleasesOr);

        // Search with matchAll=true (AND semantics)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertEquals(List.of(releaseId1), matchingReleasesAnd);

        // Search with multiple tags in AND mode
        List<String> matchingReleasesAndMultipleTags = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        assertEquals(List.of(releaseId2), matchingReleasesAndMultipleTags);
    }
}