import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom: ${customField}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: example@example.com\nCustom: Custom Value", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create a release
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", new HashMap<>(), templateId, tags);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        // Submit the release
        Main.apiSubmit(releaseId);

        // Publish the release
        Main.apiPublish(releaseId);

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial, after updates, after submit

        // Verify final state
        String state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Attempt to update in published state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Attempt to publish again
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Attempt to submit again
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceB");
        tags2.add("audienceC");

        Set<String> tags3 = new HashSet<>();
        tags3.add("audienceA");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", new HashMap<>(), templateId, tags3);

        // Search with OR semantics (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(Set.of("audienceA"), false);
        assertEquals(3, orSearchResults.size()); // All releases contain "audienceA" or other tags

        // Search with AND semantics (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(Set.of("audienceA", "audienceB"), true);
        assertEquals(1, andSearchResults.size()); // Only releaseId1 contains both "audienceA" and "audienceB"

        // Search with non-existent tags
        List<String> nonExistentSearchResults = Main.apiSearchByAudience(Set.of("audienceD"), true);
        assertEquals(0, nonExistentSearchResults.size()); // No releases contain "audienceD"
    }
}