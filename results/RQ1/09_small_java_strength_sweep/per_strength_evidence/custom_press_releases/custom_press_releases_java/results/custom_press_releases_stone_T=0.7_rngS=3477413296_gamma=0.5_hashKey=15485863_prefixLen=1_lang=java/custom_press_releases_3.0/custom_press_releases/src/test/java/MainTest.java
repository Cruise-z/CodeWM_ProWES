// src/test/java/MainTest.java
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
        // Initialize the store by resetting it before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}\nCustomField: ${customField}");
        
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "ExampleValue");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Sample Headline", "This is a sample body.", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify the rendered text
        Assertions.assertEquals("Sample Headline\nThis is a sample body.\nContact: contact@example.com\nCustomField: ExampleValue", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");
        
        // Create a release using the template
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", new HashMap<>(), templateId, tags);

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Get version numbers and check
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());
        Assertions.assertTrue(versionNumbers.contains(1));
        Assertions.assertTrue(versionNumbers.contains(2));

        // Transition from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Transition from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempting to update after publishing should throw an exception
        try {
            Main.apiUpdateField(releaseId, "headline", "Should not work");
            Assertions.fail("Expected an exception when trying to update after publishing");
        } catch (IllegalStateException e) {
            Assertions.assertEquals("Cannot update fields in non-draft/review state", e.getMessage());
        }
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Tech News", "${headline}\n${body}\nContact: ${contact}");
        String templateId2 = Main.apiCreateTemplate("Entertainment News", "${headline}\n${body}\nContact: ${contact}");
        
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("update");

        Set<String> tags2 = new HashSet<>();
        tags2.add("movies");
        tags2.add("update");

        Set<String> tags3 = new HashSet<>();
        tags3.add("sports");

        String releaseId1 = Main.apiCreateRelease("Tech Headline", "Tech Content", "contact@tech.com", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Movies Headline", "Movies Content", "contact@movies.com", new HashMap<>(), templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Sports Headline", "Sports Content", "contact@sports.com", new HashMap<>(), templateId1, tags3);

        // Search for releases with either 'tech' or 'movies' tags
        List<String> matchingReleaseIdsOR = Main.apiSearchByAudience(tags1, false);
        Assertions.assertEquals(2, matchingReleaseIdsOR.size());
        Assertions.assertTrue(matchingReleaseIdsOR.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIdsOR.contains(releaseId2));

        // Search for releases with both 'tech' and 'update' tags
        List<String> matchingReleaseIdsAND = Main.apiSearchByAudience(tags1, true);
        Assertions.assertEquals(1, matchingReleaseIdsAND.size());
        Assertions.assertTrue(matchingReleaseIdsAND.contains(releaseId1));

        // Search for releases with no matches
        Set<String> noMatchingTags = new HashSet<>();
        noMatchingTags.add("nonexistent_tag");
        List<String> noMatchingReleaseIds = Main.apiSearchByAudience(noMatchingTags, true);
        Assertions.assertTrue(noMatchingReleaseIds.isEmpty());
    }
}