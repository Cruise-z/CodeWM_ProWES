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
        // Initialize the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Example Headline");
        customFields.put("body", "Example Body");
        customFields.put("contact", "Example Contact");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: Example Contact", renderedText);

        // Unknown placeholders should remain unchanged
        String templateWithUnknownPlaceholders = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}";
        String newTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholders);
        String newReleaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, newTemplateId, tags);

        String renderedTextWithUnknownPlaceholders = Main.apiRenderPlainText(newReleaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: Example Contact\nUnknown: ${unknown}", renderedTextWithUnknownPlaceholders);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Example Headline");
        customFields.put("body", "Example Body");
        customFields.put("contact", "Example Contact");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId).split("\n")[0].substring(10));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update after publishing should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId).split("\n")[0].substring(10));

        // Attempt to publish from DRAFT state should throw an exception
        String newReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", new HashMap<>(), templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(newReleaseId));
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(newReleaseId));

        // Versioning check
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(Integer.valueOf(1), versionNumbers.get(0));
        assertEquals(Integer.valueOf(2), versionNumbers.get(1));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");
        String releaseId1 = Main.apiCreateRelease("Headline A", "Body A", "Contact A", new HashMap<>(), templateId, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceA");
        tags2.add("audienceC");
        String releaseId2 = Main.apiCreateRelease("Headline B", "Body B", "Contact B", new HashMap<>(), templateId, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("audienceD");
        String releaseId3 = Main.apiCreateRelease("Headline C", "Body C", "Contact C", new HashMap<>(), templateId, tags3);

        // Search for releases with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("audienceA");
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchingReleaseIdsOr.size());
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId2));

        // Search for releases with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("audienceA");
        searchTagsAnd.add("audienceB");
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleaseIdsAnd.size());
        assertTrue(matchingReleaseIdsAnd.contains(releaseId1));

        // Search with no matches
        Set<String> noMatchingTags = new HashSet<>();
        noMatchingTags.add("audienceE");
        List<String> noMatchingReleaseIds = Main.apiSearchByAudience(noMatchingTags, false);
        assertEquals(0, noMatchingReleaseIds.size());
    }
}