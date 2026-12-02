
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
    public void testUpdateField() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        String renderedTextAfterUpdate = Main.apiRenderPlainText(releaseId);
        assertTrue(renderedTextAfterUpdate.contains(newHeadline));
    }

    @Test
    public void testLifecycleTransitions() {
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioning() {
        List<Integer> versionNumbersBeforeUpdate = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbersBeforeUpdate.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbersAfterUpdate = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbersAfterUpdate.size());
    }

    @Test
    public void testSearchByAudience() {
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");
        List<String> orResults = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(orResults.contains(releaseId));

        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");
        List<String> andResults = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(andResults.contains(releaseId));

        Set<String> nonMatchingTags = new HashSet<>();
        nonMatchingTags.add("nonExistingTag");
        List<String> nonMatchingResults = Main.apiSearchByAudience(nonMatchingTags, false);
        assertTrue(nonMatchingResults.isEmpty());
    }
}