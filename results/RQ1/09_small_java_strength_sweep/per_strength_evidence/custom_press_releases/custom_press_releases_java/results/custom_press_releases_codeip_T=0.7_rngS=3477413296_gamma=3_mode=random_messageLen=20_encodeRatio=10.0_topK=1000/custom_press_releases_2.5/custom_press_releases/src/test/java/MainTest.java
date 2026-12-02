import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, CustomField: {{customField}}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";

    private String templateId;
    private String releaseId;

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    void testBootstrapAndRendering() {
        // Verify that rendering produces expected plain text
        String expectedRenderedText = String.format("Headline: %s, Body: %s, Contact: %s, CustomField: %s", HEADLINE, BODY, CONTACT, CUSTOM_FIELD_VALUE);
        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        // Update headline to trigger version snapshot
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Try to update release when in PUBLISHED state and expect an exception
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Verify lifecycle transitions
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create another release with different tags for searching
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("anotherField", "Value");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields2, templateId, tags2);

        // Search with AND (matchAll=true)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId2));

        // Search with OR (matchAll=false)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag1", "tag4"), false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId));
        assertTrue(resultsOr.contains(releaseId2));
    }
}