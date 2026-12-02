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

        // Ensure further updates are rejected
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Rejected Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Content");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Content");

        // Create releases with different tags
        Set<String> tagsA = new HashSet<>();
        tagsA.add("audienceA");

        Set<String> tagsB = new HashSet<>();
        tagsB.add("audienceB");

        Set<String> tagsAB = new HashSet<>();
        tagsAB.add("audienceA");
        tagsAB.add("audienceB");

        String releaseIdA = Main.apiCreateRelease("Headline A", "Body A", "contactA@example.com", new HashMap<>(), templateId1, tagsA);
        String releaseIdB = Main.apiCreateRelease("Headline B", "Body B", "contactB@example.com", new HashMap<>(), templateId2, tagsB);
        String releaseIdAB = Main.apiCreateRelease("Headline AB", "Body AB", "contactAB@example.com", new HashMap<>(), templateId1, tagsAB);

        // Search with matchAll=false (OR semantics)
        List<String> searchResultOr = Main.apiSearchByAudience(tagsA, false);
        assertEquals(3, searchResultOr.size()); // Should find releaseIdA, releaseIdAB

        // Search with matchAll=true (AND semantics)
        List<String> searchResultAnd = Main.apiSearchByAudience(tagsAB, true);
        assertEquals(1, searchResultAnd.size()); // Should find only releaseIdAB
    }
}