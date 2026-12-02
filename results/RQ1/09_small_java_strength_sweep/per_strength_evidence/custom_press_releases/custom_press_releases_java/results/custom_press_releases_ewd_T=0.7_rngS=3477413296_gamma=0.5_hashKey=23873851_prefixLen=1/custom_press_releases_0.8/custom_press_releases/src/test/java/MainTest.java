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
    private static final String TEMPLATE_TEXT = "{headline}\n{body}\nContact: {contact}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customKey";
    private static final String CUSTOM_FIELD_VALUE = "customValue";
    private static final Set<String> TAGS = Set.of("tag1", "tag2");

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, createCustomFields(), templateId, TAGS);
    }

    private Map<String, String> createCustomFields() {
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        return customFields;
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        String result = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, result);
    }

    @Test
    public void testUpdateField() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        String result = Main.apiRenderPlainText(releaseId);
        assertTrue(result.contains(newHeadline));

        String newCustomValue = "Updated Custom Value";
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, newCustomValue);
        result = Main.apiRenderPlainText(releaseId);
        assertTrue(result.contains(newCustomValue));
    }

    @Test
    public void testLifecycleTransitions() {
        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state should throw exception
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testVersionHistory() {
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "Updated Custom Value");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
    }

    @Test
    public void testSearchByAudience() {
        // Test OR search
        Set<String> searchTagsOr = new HashSet<>(List.of("tag1"));
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(resultsOr.contains(releaseId));

        // Test AND search
        Set<String> searchTagsAnd = new HashSet<>(List.of("tag1", "tag2"));
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(resultsAnd.contains(releaseId));

        // Test non-matching search
        Set<String> searchTagsNonMatch = new HashSet<>(List.of("tag3"));
        List<String> resultsNonMatch = Main.apiSearchByAudience(searchTagsNonMatch, false);
        assertFalse(resultsNonMatch.contains(releaseId));
    }
}