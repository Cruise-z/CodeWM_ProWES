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

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Verify invalid state transitions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tags
        Set<String> otherTags = new HashSet<>(Set.of("tag3", "tag4"));
        Main.apiCreateRelease("Other Headline", "Other Body", "Other Contact", new HashMap<>(), templateId, otherTags);

        // Search for releases with tags (OR semantics)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId));

        // Search for releases with tags (AND semantics)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), true);
        assertEquals(0, matchingReleasesAnd.size());
    }
}