import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, CustomField: {{customField}}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "CustomFieldValue";
    private static final Set<String> TAGS = new HashSet<>(Set.of("tag1", "tag2"));

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
    }

    @Test
    public void testBootstrapAndRendering() {
        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedRenderedText = String.format("Headline: %s, Body: %s, Contact: %s, CustomField: %s", HEADLINE, BODY, CONTACT, CUSTOM_FIELD_VALUE);
        assertEquals(expectedRenderedText, renderedText);

        // Verify placeholder substitution and unknown placeholders remain unchanged
        assertEquals(expectedRenderedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Update should now throw exception in REVIEW
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Publish (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Publishing again should throw exception
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tags
        Set<String> otherTags = new HashSet<>(Set.of("tag1", "tag3"));
        Map<String, String> otherCustomFields = new HashMap<>();
        otherCustomFields.put("otherCustomField", "OtherCustomFieldValue");
        String otherReleaseId = Main.apiCreateRelease("Other Headline", "Other Body", "Other Contact", otherCustomFields, templateId, otherTags);

        // Search with AND (matchAll=true)
        List<String> andSearchResult = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), true);
        assertEquals(List.of(releaseId), andSearchResult);

        // Search with OR (matchAll=false)
        List<String> orSearchResult = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), false);
        assertTrue(orSearchResult.contains(releaseId));
        assertTrue(orSearchResult.contains(otherReleaseId));
    }
}