
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Headline: $headline\nBody: $body\nContact: $contact\nCustom Field: $customField";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String expectedRenderedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Custom Value";
        String actualRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, actualRenderedText);
    }

    @Test
    public void testUpdateFieldInDraft() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        assertEquals(newHeadline, Main.apiRenderPlainText(releaseId).split("\n")[0].replace("Headline: ", ""));
    }

    @Test
    public void testUpdateFieldInReview() {
        Main.apiSubmit(releaseId);
        String newBody = "Updated Body";
        Main.apiUpdateField(releaseId, "body", newBody);
        assertEquals(newBody, Main.apiRenderPlainText(releaseId).split("\n")[1].replace("Body: ", ""));
    }

    @Test
    public void testUpdateFieldInPublishedThrowsException() {
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));
    }

    @Test
    public void testLifecycleTransitions() {
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testInvalidPublishFromDraftThrowsException() {
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testInvalidSubmitFromReviewThrowsException() {
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testVersioningOnUpdate() {
        List<Integer> initialVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, initialVersions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> updatedVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, updatedVersions.size());
    }

    @Test
    public void testAudienceTagSearchWithOrSemantics() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag1");
        List<String> results = Main.apiSearchByAudience(searchTags, false);
        assertTrue(results.contains(releaseId));

        searchTags.add("tag3");
        results = Main.apiSearchByAudience(searchTags, false);
        assertTrue(results.contains(releaseId));
    }

    @Test
    public void testAudienceTagSearchWithAndSemantics() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag1");
        searchTags.add("tag2");
        List<String> results = Main.apiSearchByAudience(searchTags, true);
        assertTrue(results.contains(releaseId));

        searchTags.add("tag3");
        results = Main.apiSearchByAudience(searchTags, true);
        assertFalse(results.contains(releaseId));
    }
}