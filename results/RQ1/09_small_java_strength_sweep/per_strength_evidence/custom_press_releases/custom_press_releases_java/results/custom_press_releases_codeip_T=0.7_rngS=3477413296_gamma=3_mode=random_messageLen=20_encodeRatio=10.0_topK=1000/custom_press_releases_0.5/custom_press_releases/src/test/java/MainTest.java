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
    private static final String TEMPLATE_TEXT = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String UPDATED_HEADLINE = "Updated Headline";
    private static final String CUSTOM_FIELD_KEY = "customKey";
    private static final String CUSTOM_FIELD_VALUE = "customValue";
    private static final Set<String> TAGS = Set.of("tag1", "tag2");
    private static final Set<String> SEARCH_TAGS = Set.of("tag1");

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
    }

    @Test
    public void testBootstrapAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = String.format("Headline: %s\nBody: %s\nContact: %s", HEADLINE, BODY, CONTACT);
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "${unknown} ${headline}";
        templateId = Main.apiCreateTemplate("Template with Unknown", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, Map.of(), templateId, Set.of());
        renderedText = Main.apiRenderPlainText(releaseId);
        expectedText = String.format("${unknown} %s", HEADLINE);
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and verify state transition
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish and verify state transition
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", HEADLINE);
        });
        assertEquals("Cannot update fields in a PUBLISHED release.", exception.getMessage());

        // Attempt to submit in REVIEW state
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit a DRAFT release.", exception.getMessage());

        // Attempt to publish in DRAFT state
        Main.apiResetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, Map.of(), templateId, TAGS);
        Main.apiPublish(releaseId);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a REVIEW release.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create another release with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, Set.of("tag2", "tag3"));

        // Search with OR semantics
        List<String> searchResultsOr = Main.apiSearchByAudience(SEARCH_TAGS, false);
        assertEquals(List.of(releaseId, releaseId2), searchResultsOr);

        // Search with AND semantics
        Set<String> searchTagsAnd = Set.of("tag1", "tag2");
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId), searchResultsAnd);
    }
}