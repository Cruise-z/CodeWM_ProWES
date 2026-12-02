import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

## src/test/java/MainTest.java
public class MainTest {

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private final String HEADLINE = "Test Headline";
    private final String BODY = "Test Body";
    private final String CONTACT = "Test Contact";

    private final String FIELD_KEY = "customKey";
    private final String FIELD_VALUE = "customValue";

    private final Set<String> TAGS = new HashSet<>();
    private final Set<String> SEARCH_TAGS = new HashSet<>();
    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();

    @BeforeEach
    void setUp() {
        TAGS.add("tag1");
        TAGS.add("tag2");
        SEARCH_TAGS.add("tag1");

        CUSTOM_FIELDS.put(FIELD_KEY, FIELD_VALUE);

        Main.resetInMemoryStore(); // Ensure clean state before each test
    }

    @Test
    void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertEquals("1", templateId, "Template ID should be '1'");
    }

    @Test
    void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertEquals("1", releaseId, "Release ID should be '1'");
    }

    @Test
    void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = String.format("Headline: %s\nBody: %s\nContact: %s", HEADLINE, BODY, CONTACT);
        assertEquals(expectedText, renderedText, "Rendered text should match the expected content");
    }

    @Test
    void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = String.format("Headline: %s\nBody: %s\nContact: %s", newHeadline, BODY, CONTACT);
        assertEquals(expectedText, renderedText, "Updated headline should reflect in rendered text");
        
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size(), "There should be 2 versions after the update");
    }

    @Test
    void testApiSubmitPublish() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals("REVIEW", stateAfterSubmit, "State after submit should be 'REVIEW'");
        
        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", stateAfterPublish, "State after publish should be 'PUBLISHED'");
    }

    @Test
    void testInvalidTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId),
                     "Should throw IllegalStateException on publishing a DRAFT");
        
        Main.apiSubmit(releaseId);
        
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"),
                     "Should throw IllegalStateException on updating a REVIEW release");
        
        Main.apiPublish(releaseId);
        
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId),
                     "Should throw IllegalStateException on re-publishing an already PUBLISHED release");
        
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update Again"),
                     "Should throw IllegalStateException on updating a PUBLISHED release");
    }

    @Test
    void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        
        Set<String> differentTags = new HashSet<>();
        differentTags.add("tag3");
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, differentTags);
        
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(SEARCH_TAGS, true);
        assertEquals(1, matchingReleaseIdsAnd.size(), "AND search should find only one match");
        assertEquals(releaseId1, matchingReleaseIdsAnd.get(0), "AND search should find releaseId1");

        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(SEARCH_TAGS, false);
        assertEquals(2, matchingReleaseIdsOr.size(), "OR search should find both matches");
        assertTrue(matchingReleaseIdsOr.contains(releaseId1), "OR search should find releaseId1");
        assertTrue(matchingReleaseIdsOr.contains(releaseId2), "OR search should find releaseId2");
    }
}