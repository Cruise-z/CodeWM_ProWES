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

        String releaseId1 = Main.apiCreateRelease("Release A", "Body A", "contactA@example.com", new HashMap<>(), "templateId1", tagsA);
        String releaseId2 = Main.apiCreateRelease("Release AB", "Body AB", "contactAB@example.com", new HashMap<>(), "templateId1", tagsAB);
        String releaseId3 = Main.apiCreateRelease("Release B", "Body B", "contactB@example.com", new HashMap<>(), "templateId1", tagsB);
        String releaseId4 = Main.apiCreateRelease("Release D", "Body D", "contactD@example.com", new HashMap<>(), "templateId1", tagsD);

        // Search for releases with either AudienceA or AudienceB (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("AudienceA", "AudienceB"), false);
        Assertions.assertTrue(resultsOr.containsAll(List.of(releaseId1, releaseId2, releaseId3)), "OR Search for AudienceA or AudienceB should match Release A, AB, and B");
        Assertions.assertEquals(3, resultsOr.size(), "OR Search for AudienceA or AudienceB should match three releases");

        // Search for releases with both AudienceA and AudienceB (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("AudienceA", "AudienceB"), true);
        Assertions.assertTrue(resultsAnd.contains(releaseId2), "AND Search for both AudienceA and AudienceB should match only Release AB");

        // Search for a release with a non-existing tag
        List<String> resultsNonexistent = Main.apiSearchByAudience(Set.of("AudienceE"), false);
        Assertions.assertTrue(resultsNonexistent.isEmpty(), "OR Search for a non-existing tag should match nothing");
    }
}