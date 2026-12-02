import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template with placeholders
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n$body\n${contact}");
        Assertions.assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customKey", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease("Hello World", "This is a test.", "Contact info", customFields, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Render the release using the template
        String rendered = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Hello World\nThis is a test.\nContact info", rendered);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n$body\n${contact}");
        Assertions.assertNotNull(templateId);

        // Create a release
        Set<String> tags = Set.of("tag1");
        String releaseId = Main.apiCreateRelease("Hello World", "Initial version.", "Contact info", Collections.emptyMap(), templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Initial version check
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(1, versions.size());
        Assertions.assertEquals(1, (int) versions.get(0));

        // Update headline and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versions.size());
        Assertions.assertEquals(2, (int) versions.get(1));

        // Attempting to publish from DRAFT state
        try {
            Main.apiPublish(releaseId);
            Assertions.fail("Expected exception due to invalid state transition.");
        } catch (IllegalStateException e) {
            // Expected
        }

        // Move to REVIEW state
        Main.apiSubmit(releaseId);
        Assertions.assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Version count should remain the same
        versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versions.size()); // Publish doesn't increment version count

        // Attempting to update after publishing
        try {
            Main.apiUpdateField(releaseId, "headline", "Should fail");
            Assertions.fail("Expected exception due to update attempt after publishing.");
        } catch (IllegalStateException e) {
            // Expected
        }

        // Move to PUBLISHED state
        Main.apiPublish(releaseId);
        Assertions.assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Version count should remain the same
        versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versions.size()); // Publish doesn't increment version count
    }

    @Test
    public void testAudienceTagSearchSemantic() {
        // Create a template
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n$body\n${contact}");
        Assertions.assertNotNull(templateId);

        // Create multiple releases with different tags
        Set<String> tags1 = Set.of("tag1", "tag2");
        String releaseId1 = Main.apiCreateRelease("Hello World 1", "Body 1.", "Contact 1", Collections.emptyMap(), templateId, tags1);
        Assertions.assertNotNull(releaseId1);

        Set<String> tags2 = Set.of("tag2", "tag3");
        String releaseId2 = Main.apiCreateRelease("Hello World 2", "Body 2.", "Contact 2", Collections.emptyMap(), templateId, tags2);
        Assertions.assertNotNull(releaseId2);

        // Search for releases with either tag1 or tag2
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        Assertions.assertTrue(resultsOr.contains(releaseId1));
        Assertions.assertEquals(1, resultsOr.size());

        resultsOr = Main.apiSearchByAudience(Set.of("tag2"), false);
        Assertions.assertTrue(resultsOr.contains(releaseId1));
        Assertions.assertTrue(resultsOr.contains(releaseId2));
        Assertions.assertEquals(2, resultsOr.size());

        resultsOr = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        Assertions.assertTrue(resultsOr.contains(releaseId1));
        Assertions.assertTrue(resultsOr.contains(releaseId2));
        Assertions.assertEquals(2, resultsOr.size());

        // Search for releases with both tag1 and tag2
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        Assertions.assertTrue(resultsAnd.contains(releaseId1));
        Assertions.assertEquals(1, resultsAnd.size());

        resultsAnd = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        Assertions.assertTrue(resultsAnd.contains(releaseId2));
        Assertions.assertEquals(1, resultsAnd.size());
    }
}