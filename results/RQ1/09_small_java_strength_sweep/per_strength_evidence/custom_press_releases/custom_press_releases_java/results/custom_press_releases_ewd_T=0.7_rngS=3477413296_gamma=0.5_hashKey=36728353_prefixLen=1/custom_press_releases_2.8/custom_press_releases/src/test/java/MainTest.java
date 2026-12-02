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
    private final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private final String RELEASE_HEADLINE = "Test Headline";
    private final String RELEASE_BODY = "Test Body";
    private final String RELEASE_CONTACT = "Test Contact";
    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private final Set<String> TAGS = Set.of("tag1", "tag2");

    @BeforeEach
    void setUp() {
        CUSTOM_FIELDS.put("custom1", "Value1");
        CUSTOM_FIELDS.put("custom2", "Value2");
        Main.resetInMemoryStore();
    }

    @Test
    void testApiCreateTemplateAndRender() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = String.format("Headline: %s\nBody: %s\nContact: %s", RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT);
        
        assertEquals(expectedText, renderedText);
    }

    @Test
    void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        
        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Transition states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));
    }

    @Test
    void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        
        String releaseId1 = Main.apiCreateRelease("Release 1 Headline", "Release 1 Body", "Release 1 Contact", new HashMap<>(), templateId, Set.of("tag1", "tag3"));
        String releaseId2 = Main.apiCreateRelease("Release 2 Headline", "Release 2 Body", "Release 2 Contact", new HashMap<>(), templateId, Set.of("tag2"));
        String releaseId3 = Main.apiCreateRelease("Release 3 Headline", "Release 3 Body", "Release 3 Contact", new HashMap<>(), templateId, Set.of("tag1", "tag2"));

        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertEquals(3, searchResultsOr.size());

        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(2, searchResultsAnd.size());
        assertTrue(searchResultsAnd.contains(releaseId3));
        assertFalse(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));

        List<String> searchResultsEmpty = Main.apiSearchByAudience(Set.of("tag4"), true);
        assertTrue(searchResultsEmpty.isEmpty());
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed: expected true but got false");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Assertion failed: expected false but got true");
        }
    }
}