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
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease_RenderPlainText() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - Contact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Important Announcement";
        String body = "This is a sample body.";
        String contact = "example@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "announcement"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Act
        String result = Main.apiRenderPlainText(releaseId);

        // Assert
        String expected = headline + " - " + body + " - Contact: " + contact;
        assertEquals(expected, result);

        // Update fields
        String newHeadline = "Updated Annoucnement";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        String updatedResult = Main.apiRenderPlainText(releaseId);

        // Verify the updated result
        String updatedExpected = newHeadline + " - " + body + " - Contact: " + contact;
        assertEquals(updatedExpected, updatedResult);
    }

    @Test
    public void testLifeCycle_TransitionsAndValidation() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - Contact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Important Announcement";
        String body = "This is a sample body.";
        String contact = "example@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "announcement"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Initial state is Draft
        String initialState = Main.apiGetState(releaseId);
        assertEquals(State.DRAFT.name(), initialState);

        // Validate transitions
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals(State.REVIEW.name(), stateAfterSubmit);

        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals(State.PUBLISHED.name(), stateAfterPublish);

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        List<Integer> expectedVersionNumbers = List.of(1, 2, 3); // Initial, after submission, after publishing
        assertEquals(expectedVersionNumbers, versionNumbers);

        // Attempt to publish from draft directly (should fail)
        Exception illegalTransitionFromDraft = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiSubmit(Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags));
            Main.apiPublish(releaseId);
        });
        assertNotNull(illegalTransitionFromDraft);

        // Attempt to publish from draft directly (should fail)
        Exception illegalTransitionFromReview = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiSubmit(Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags));
            Main.apiSubmit(Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags));
        });
        assertNotNull(illegalTransitionFromReview);
    }

    @Test
    public void testSearchByAudience_AND_OR_Semantics() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - Contact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline1 = "Announcement 1";
        String body1 = "This is a sample body for Announcement 1.";
        String contact1 = "example1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("test", "announcement", "important"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Announcement 2";
        String body2 = "This is a sample body for Announcement 2.";
        String contact2 = "example2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("test", "update"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Act & Assert for OR (at least one matching tag)
        Set<String> searchTagsOr = new HashSet<>(List.of("test", "important"));
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        List<String> expectedOr = List.of(releaseId1, releaseId2); // Both releases have a 'test' tag
        assertEquals(expectedOr, resultOr);

        // Act & Assert for AND (all tags must match)
        Set<String> searchTagsAnd = new HashSet<>(List.of("test", "announcement", "important"));
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        List<String> expectedAnd = List.of(releaseId1);
        assertEquals(expectedAnd, resultAnd);

        // No tag matches
        Set<String> searchNoMatch = new HashSet<>(List.of("nonexistent", "tag"));
        List<String> resultNoMatch = Main.apiSearchByAudience(searchNoMatch, true); // matchAll = true
        List<String> resultNoMatchOr = Main.apiSearchByAudience(searchNoMatch, false); // matchAll = false
        List<String> expectedNoMatch = List.of(); // No release has both or either of these non-existing tags
        assertEquals(expectedNoMatch, resultNoMatch);
        assertEquals(expectedNoMatch, resultNoMatchOr);

        // Match all on subset of tags
        Set<String> searchPartialAnd = new HashSet<>(List.of("test"));
        List<String> resultPartialAnd = Main.apiSearchByAudience(searchPartialAnd, true); // matchAll = true
        List<String> resultPartialOr = Main.apiSearchByAudience(searchPartialAnd, false); // matchAll = false
        List<String> expectedPartial = List.of(releaseId1, releaseId2); // Both have a 'test' tag
        assertEquals(expectedPartial, resultPartialAnd);
        assertEquals(expectedPartial, resultPartialOr);

        // Match all on non-existing tag
        Set<String> searchNonExistingTag = new HashSet<>(List.of("nonexistentTag"));
        List<String> resultSearchNonExistingTag = Main.apiSearchByAudience(searchNonExistingTag, true); // matchAll = true
        List<String> resultSearchNonExistingTagOr = Main.apiSearchByAudience(searchNonExistingTag, false); // matchAll = false
        List<String> resultSearchEmptyTag = Main.apiSearchByAudience(new HashSet<>(), true); // empty set, should match everything
        List<String> resultSearchEmptyTagOr = Main.apiSearchByAudience(new HashSet<>(), false); // empty set, should match everything

        List<String> resultSearchExpected = List.of(); // No release has 'nonexistentTag'
        List<String> resultSearchExpectedEverything = List.of(releaseId1, releaseId2); // Both releases have a tag
        assertEquals(resultSearchExpected, resultSearchNonExistingTag);
        assertEquals(resultSearchExpected, resultSearchNonExistingTagOr);
        assertEquals(resultSearchExpectedEverything, resultSearchEmptyTag);
        assertEquals(resultSearchExpectedEverything, resultSearchEmptyTagOr);

        // Verify order of results
        // Order depends on iteration over a HashMap, which should be consistent within the same test session
        // Assuming insertion order preservation in iteration
        List<String> orderedSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("test")), true); // matchAll = true
        List<String> orderedExpectedResult = List.of(releaseId1, releaseId2); // Inserted order
        assertEquals(orderedExpectedResult, orderedSearchResult);
    }
}