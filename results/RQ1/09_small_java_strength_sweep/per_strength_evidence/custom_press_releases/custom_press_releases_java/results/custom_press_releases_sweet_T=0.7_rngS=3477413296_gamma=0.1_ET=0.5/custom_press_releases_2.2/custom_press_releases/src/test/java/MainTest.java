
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

        // Attempt to update in PUBLISHED state (should throw exception)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to submit from PUBLISHED state (should throw exception)
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish from DRAFT state (should throw exception)
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        Set<String> tags3 = new HashSet<>(List.of("tag1", "tag3"));

        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", new HashMap<>(), templateId, tags3);

        // Search for releases with tags using OR semantics (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag1")), false);
        assertTrue(orSearchResults.contains(releaseId1));
        assertTrue(orSearchResults.contains(releaseId3));
        assertFalse(orSearchResults.contains(releaseId2));

        // Search for releases with tags using AND semantics (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertTrue(andSearchResults.contains(releaseId1));
        assertFalse(andSearchResults.contains(releaseId2));
        assertFalse(andSearchResults.contains(releaseId3));

        // Search with no matches
        List<String> noMatchResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag4")), false);
        assertTrue(noMatchResults.isEmpty());
    }
}