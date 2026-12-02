import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Hello, ${headline}! This is ${body}. Contact us at ${contact}.";

    private final String RELEASE_HEADLINE = "Test Headline";
    private final String RELEASE_BODY = "Test Body";
    private final String RELEASE_CONTACT = "Test Contact";

    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();

    private final Set<String> TAGS = Set.of("tag1", "tag2");

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        CUSTOM_FIELDS.clear();
        CUSTOM_FIELDS.put("headline", RELEASE_HEADLINE);
        CUSTOM_FIELDS.put("body", RELEASE_BODY);
        CUSTOM_FIELDS.put("contact", RELEASE_CONTACT);
        releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = String.format("Hello, %s! This is %s. Contact us at %s.", 
                                             RELEASE_HEADLINE, 
                                             RELEASE_BODY, 
                                             RELEASE_CONTACT);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testUpdateFieldDraftToReview() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        assertEquals(newHeadline, Main.apiRenderPlainText(releaseId).split("!")[0].trim().split(", ")[1]);
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
    }

    @Test
    public void testInvalidTransition() {
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testSearchByAudience() {
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", CUSTOM_FIELDS, templateId, Set.of("tag2", "tag3"));
        List<String> searchResultsAnd = Main.apiSearchByAudience(TAGS, true);
        List<String> searchResultsOr = Main.apiSearchByAudience(TAGS, false);

        assertEquals(0, searchResultsAnd.size()); // No release has both tag1 and tag3
        assertEquals(2, searchResultsOr.size());  // Both releases have either tag1 or tag2

        assertTrue(searchResultsOr.contains(releaseId));
        assertTrue(searchResultsOr.contains(anotherReleaseId));
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed");
        }
    }
}