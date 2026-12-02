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
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: Initial Contact", renderedText);

        // Update fields and check placeholder substitution
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Initial Body\nContact: Initial Contact", renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nUnknown: ${unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        assertNotNull(unknownTemplateId);

        String unknownReleaseId = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "Unknown Contact", null, unknownTemplateId, new HashSet<>());
        assertNotNull(unknownReleaseId);

        String renderedUnknownText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Headline: Unknown Headline\nUnknown: ${unknown}", renderedUnknownText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", null, templateId, tags);
        assertNotNull(releaseId);

        // Validate initial state
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Update fields and take snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update after publishing (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to submit from PUBLISHED state (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish from PUBLISHED state (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId2);

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", null, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", null, templateId1, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", null, templateId2, tags3);

        assertNotNull(releaseId1);
        assertNotNull(releaseId2);
        assertNotNull(releaseId3);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleaseIdsAnd.size());
        assertTrue(matchingReleaseIdsAnd.contains(releaseId1));

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");
        searchTagsOr.add("tag3");
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, matchingReleaseIdsOr.size());
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId2));
        assertTrue(matchingReleaseIdsOr.contains(releaseId3));

        // Search with no matches
        Set<String> searchTagsNoMatch = new HashSet<>();
        searchTagsNoMatch.add("nonexistent");
        List<String> matchingReleaseIdsNoMatch = Main.apiSearchByAudience(searchTagsNoMatch, false);
        assertEquals(0, matchingReleaseIdsNoMatch.size());
    }
}