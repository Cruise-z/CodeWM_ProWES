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
    public void setUp() {
        // Initialize the store by resetting it
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}\nCustomField: ${customField}");
        Assertions.assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Render the plain text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Initial Headline\nInitial Body\nContact: contact@example.com\nCustomField: value1";
        Assertions.assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId);

        // Create a release using the template
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", null, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Update headline and body
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Get version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());
        Assertions.assertTrue(versionNumbers.contains(1));
        Assertions.assertTrue(versionNumbers.contains(2));

        // Attempt to update after publishing
        Main.apiSubmit(releaseId);
        Assertions.assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        Assertions.assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        Exception exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Not Work");
        });
        Assertions.assertEquals("Cannot update field in PUBLISHED state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");

        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId);

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", null, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", null, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", null, templateId, tags3);

        // Search for releases with AND semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        Assertions.assertEquals(1, matchingReleasesAnd.size());
        Assertions.assertTrue(matchingReleasesAnd.contains(releaseId1));

        // Search for releases with OR semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");

        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        Assertions.assertEquals(2, matchingReleasesOr.size());
        Assertions.assertTrue(matchingReleasesOr.contains(releaseId1));
        Assertions.assertTrue(matchingReleasesOr.contains(releaseId2));

        // Search for non-existent tag
        Set<String> nonExistentTag = new HashSet<>();
        nonExistentTag.add("tag4");

        List<String> matchingNonExistentTag = Main.apiSearchByAudience(nonExistentTag, false);
        Assertions.assertEquals(0, matchingNonExistentTag.size());
    }
}