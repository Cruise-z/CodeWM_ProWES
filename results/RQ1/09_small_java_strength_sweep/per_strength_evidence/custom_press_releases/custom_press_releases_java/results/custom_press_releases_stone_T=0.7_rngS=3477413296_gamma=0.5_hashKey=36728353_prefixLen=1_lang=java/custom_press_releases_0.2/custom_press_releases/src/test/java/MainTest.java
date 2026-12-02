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
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom: {customField}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom: Custom Value";

        assertEquals(expectedText, renderedText, "Rendered text does not match expected output");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size(), "Incorrect number of versions after updates");

        // Attempt to publish directly from DRAFT state (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Submit and publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Check state
        String state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state, "Incorrect state after publishing");

        // Attempt to update in PUBLISHED state (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template A", "{headline}");
        String templateId2 = Main.apiCreateTemplate("Template B", "{headline}");

        // Release 1 with tags A and B
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");
        String releaseId1 = Main.apiCreateRelease("Headline A", "Body A", "Contact A", new HashMap<>(), templateId1, tags1);

        // Release 2 with tags A only
        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceA");
        String releaseId2 = Main.apiCreateRelease("Headline B", "Body B", "Contact B", new HashMap<>(), templateId2, tags2);

        // Search for releases with either audienceA or audienceB (OR search)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);
        assertTrue(orResults.contains(releaseId1), "Release 1 should be found in OR search");
        assertTrue(orResults.contains(releaseId2), "Release 2 should be found in OR search");

        // Search for releases with both audienceA and audienceB (AND search)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertTrue(andResults.contains(releaseId1), "Release 1 should be found in AND search");
        assertFalse(andResults.contains(releaseId2), "Release 2 should NOT be found in AND search");
    }
}