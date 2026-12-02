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
    public void setup() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        assertNotNull(templateId, "Template ID should be non-null");

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> audienceTags = new HashSet<>(List.of("Tag1", "Tag2"));
        customFields.put("extraField", "extraValue");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, audienceTags);

        assertNotNull(releaseId, "Release ID should be non-null");

        // Verify the release state
        String state = Main.apiGetState(releaseId);
        assertEquals(Main.State.DRAFT.name(), state, "Initial release state should be DRAFT");

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size(), "There should be one initial version");

        // Verify plain-text rendering
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = templateText
                .replace("{headline}", headline)
                .replace("{body}", body)
                .replace("{contact}", contact);
        assertEquals(expectedText, renderedText, "Rendered text does not match expectation");
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create release
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> audienceTags = new HashSet<>(List.of("Tag1", "Tag2"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, audienceTags);

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "extraField", "updatedExtraValue");

        // Verify version history after updates
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size(), "There should be four versions");

        // Attempt to publish from REVIEW state
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId), "Cannot publish from REVIEW state directly after creation");

        // Try to update when in PUBLISHED state
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "This should fail"), "Cannot update PUBLISHED release");

        // Verify state transitions
        String stateInReview = Main.apiGetState(releaseId);
        assertEquals(Main.State.REVIEW.name(), stateInReview, "Release state after submission should be REVIEW");
    }

    @Test
    public void testSearchByAudience() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create first release
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> audienceTags1 = new HashSet<>(List.of("Tag1", "Tag2"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, audienceTags1);

        // Create second release
        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> audienceTags2 = new HashSet<>(List.of("Tag2", "Tag3"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, audienceTags2);

        // Perform OR (false) search
        Set<String> searchTagsOr = new HashSet<>(List.of("Tag2"));
        List<String> matchedReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchedReleasesOr.contains(releaseId1));
        assertTrue(matchedReleasesOr.contains(releaseId2));
        assertEquals(2, matchedReleasesOr.size());

        // Perform AND (true) search
        Set<String> searchTagsAnd = new HashSet<>(List.of("Tag2", "Tag3"));
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchedReleasesAnd.contains(releaseId2));
        assertEquals(1, matchedReleasesAnd.size());

        // Perform OR (false) search that results in no matches
        Set<String> searchTagsNoMatch = new HashSet<>(List.of("Tag4", "Tag5"));
        List<String> matchedReleasesNoMatch = Main.apiSearchByAudience(searchTagsNoMatch, false);
        assertTrue(matchedReleasesNoMatch.isEmpty());

        // Perform AND (true) search that results in no matches
        Set<String> searchTagsAndNoMatch = new HashSet<>(List.of("Tag1", "Tag3"));
        List<String> matchedReleasesAndNoMatch = Main.apiSearchByAudience(searchTagsAndNoMatch, true);
        assertTrue(matchedReleasesAndNoMatch.isEmpty());
    }
}