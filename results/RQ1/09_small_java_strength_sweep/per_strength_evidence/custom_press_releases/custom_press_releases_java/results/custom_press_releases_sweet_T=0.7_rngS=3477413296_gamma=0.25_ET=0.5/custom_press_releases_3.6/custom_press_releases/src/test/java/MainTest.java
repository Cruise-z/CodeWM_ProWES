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
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom: {{custom_field}}");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "example@example.com", customFields, templateId, Set.of("audience1", "audience2"));

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: example@example.com\nCustom: Custom Value", renderedText);

        // Verify placeholders remain unchanged for unknown fields
        String templateWithUnknownPlaceholder = "Unknown Placeholder: {{unknown_field}}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "unknown@example.com", new HashMap<>(), templateIdWithUnknownPlaceholder, Set.of());

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Unknown Placeholder: {{unknown_field}}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "example@example.com", customFields, templateId, Set.of("audience1"));

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "custom_field", "Updated Custom Value");

        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", new HashMap<>(), templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", new HashMap<>(), templateId, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", new HashMap<>(), templateId, Set.of("tag3", "tag4"));

        // Search with OR semantics (matchAll=false)
        Set<String> orTags = Set.of("tag2", "tag4");
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), orResults);

        // Search with AND semantics (matchAll=true)
        Set<String> andTags = Set.of("tag2", "tag3");
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(List.of(releaseId2), andResults);
    }
}