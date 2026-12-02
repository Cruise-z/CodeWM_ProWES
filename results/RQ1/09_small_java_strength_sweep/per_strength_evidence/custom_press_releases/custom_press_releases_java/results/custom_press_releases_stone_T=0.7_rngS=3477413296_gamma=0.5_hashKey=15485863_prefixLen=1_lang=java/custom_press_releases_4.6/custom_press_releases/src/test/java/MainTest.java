// Import necessary libraries
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setup() {
        // Initialize the in-memory store for each test
        Main.main(new String[]{});
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline} - ${body} - Contact: ${contact}");
        
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraField", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("AudienceA");
        tags.add("AudienceB");

        String releaseId = Main.apiCreateRelease("Sample Headline", "Detailed Body", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Expected output based on the placeholders
        String expectedOutput = "Sample Headline - Detailed Body - Contact: contact@example.com";
        Assertions.assertEquals(expectedOutput, renderedText, "Rendered text should match the expected template");

        // Update release with an unknown placeholder
        Main.apiUpdateField(releaseId, "unknownField", "unknownValue");
        renderedText = Main.apiRenderPlainText(releaseId);

        // Unknown placeholders should remain unchanged
        Assertions.assertTrue(renderedText.contains("${unknownField}"), "Unknown placeholder should be left unchanged");

        // Update release with a known placeholder
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);

        // Updated placeholder should reflect the new value
        Assertions.assertTrue(renderedText.contains("Updated Headline"), "Updated placeholder should reflect the new value");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a simple template
        String templateId = Main.apiCreateTemplate("Basic Template", "${headline} - ${body} - Contact: ${contact}");
        
        // Create a release using the template
        Set<String> tags = new HashSet<>();
        tags.add("AudienceA");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", new HashMap<>(), templateId, tags);

        // Initial state is DRAFT
        Assertions.assertEquals("DRAFT", Main.apiGetState(releaseId), "State after creation should be DRAFT");

        // Update headline and check that a version snapshot is created
        int versionsBeforeUpdate = Main.apiGetVersionNumbers(releaseId).size();
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        int versionsAfterUpdate = Main.apiGetVersionNumbers(releaseId).size();

        Assertions.assertEquals(versionsBeforeUpdate + 1, versionsAfterUpdate, "Should have one additional version after update");

        // Attempting to update when in PUBLISHED state
        Main.apiSubmit(releaseId); // Move to REVIEW
        Main.apiPublish(releaseId); // Move to PUBLISHED

        try {
            Main.apiUpdateField(releaseId, "headline", "Failed Update");
            Assertions.fail("Expected to throw IllegalStateException for updating in PUBLISHED state.");
        } catch (IllegalStateException ex) {
            Assertions.assertEquals("Cannot update release in PUBLISHED", ex.getMessage());
        }

        // Attempting an illegal state transition
        try {
            Main.changeState(releaseId, State.DRAFT, State.PUBLISHED);
            Assertions.fail("Expected to throw IllegalStateException for an illegal state transition.");
        } catch (IllegalStateException ex) {
            Assertions.assertEquals("Cannot move from PUBLISHED to PUBLISHED", ex.getMessage());
        }
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with various tags
        Set<String> tagsA = new HashSet<>();
        tagsA.add("AudienceA");
        tagsA.add("AudienceC");

        Set<String> tagsAB = new HashSet<>();
        tagsAB.add("AudienceA");
        tagsAB.add("AudienceB");

        Set<String> tagsB = new HashSet<>();
        tagsB.add("AudienceB");

        Set<String> tagsD = new HashSet<>();
        tagsD.add("AudienceD");

        String releaseId1 = Main.apiCreateRelease("Release A", "", "", new HashMap<>(), "0", tagsA);
        String releaseId2 = Main.apiCreateRelease("Release AB", "", "", new HashMap<>(), "0", tagsAB);
        String releaseId3 = Main.apiCreateRelease("Release B", "", "", new HashMap<>(), "0", tagsB);
        String releaseId4 = Main.apiCreateRelease("Release D", "", "", new HashMap<>(), "0", tagsD);

        // Search for releases with either AudienceA or AudienceB (matchAll false)
        List<String> result = Main.apiSearchByAudience(tagsAB, false);
        Assertions.assertTrue(result.contains(releaseId1) && result.contains(releaseId2) && result.contains(releaseId3),
                "OR search should return releases with either tag.");

        // Search for releases with both AudienceA and AudienceB (matchAll true)
        List<String> andResult = Main.apiSearchByAudience(tagsAB, true);
        Assertions.assertTrue(!andResult.contains(releaseId1) && andResult.contains(releaseId2) && !andResult.contains(releaseId3) && !andResult.contains(releaseId4),
                "AND search should return only releases with both tags.");

        // Search for a release with non-existing tag
        Set<String> tagsX = new HashSet<>();
        tagsX.add("AudienceX");

        List<String> emptyResult = Main.apiSearchByAudience(tagsX, true);
        Assertions.assertTrue(emptyResult.isEmpty(), "Search with non-existing tag should return an empty result.");
    }
}