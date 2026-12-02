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
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Custom: {{customField}}";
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
    public void testBootstrapAndRendering() {
        // Render the plain text and verify the placeholders are substituted correctly
        String expectedRenderedText = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Custom: Custom Value";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Unknown: {{unknown}}";
        Main.apiUpdateField(releaseId, "templateText", templateWithUnknownPlaceholder);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline, Body: Test Body, Contact: Test Contact, Unknown: {{unknown}}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Update the headline to create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update the release in PUBLISHED state should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));

        // Attempt to publish a non-REVIEW release should fail
        Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", Map.of(), templateId, Set.of());
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tags
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("anotherCustomField", "Another Custom Value");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields2, templateId, tags2);

        // Search with OR semantics (matchAll=false)
        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertTrue(searchResultsOr.contains(releaseId));
        assertTrue(searchResultsOr.contains(releaseId2));

        // Search with AND semantics (matchAll=true)
        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertTrue(searchResultsAnd.contains(releaseId));
        assertFalse(searchResultsAnd.contains(releaseId2));
    }
}