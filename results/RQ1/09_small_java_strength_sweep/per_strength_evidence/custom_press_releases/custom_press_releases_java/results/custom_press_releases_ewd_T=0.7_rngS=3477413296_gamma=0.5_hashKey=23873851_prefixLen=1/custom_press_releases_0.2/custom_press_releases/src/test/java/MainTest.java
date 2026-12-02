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

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("testTag");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testBootstrapAndRendering() {
        String expectedRenderedText = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{headline}\n{body}\nContact: {contact}\n{unknown}";
        templateId = Main.apiCreateTemplate("Test Template 2", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, new HashMap<>(), templateId, new HashSet<>());
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseId);
        String expectedRenderedTextWithUnknownPlaceholder = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT + "\n{unknown}";
        assertEquals(expectedRenderedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and verify state transition
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish and verify state transition
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state and verify exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        assertEquals("Cannot update fields in a PUBLISHED release", exception.getMessage());

        // Attempt to submit from PUBLISHED state and verify exception
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit a DRAFT release", exception.getMessage());

        // Attempt to publish from DRAFT state and verify exception
        Main.apiPublish(releaseId);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a REVIEW release", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create additional releases with different tags
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags2);

        // Search with matchAll=false (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tagA");
        searchTagsOr.add("tagC");
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));
        assertTrue(searchResultsOr.contains(releaseId));

        // Search with matchAll=true (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tagB");
        searchTagsAnd.add("tagC");
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId));
    }
}