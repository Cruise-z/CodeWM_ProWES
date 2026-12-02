import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "{{HEADLINE}} - {{BODY}} - {{CONTACT}} - {{CUSTOM_FIELD}}";
    private static final String HEADLINE = "Important Update";
    private static final String BODY = "Please update your application.";
    private static final String CONTACT = "support@example.com";
    private static final String CUSTOM_FIELD_KEY = "CUSTOM_FIELD";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";
    private static final String UPDATED_HEADLINE = "Urgent Update";
    private static final Set<String> TAGS = Set.of("tag1", "tag2");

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
        // Render plain-text and verify placeholder substitution
        String expectedRenderedText = HEADLINE + " - " + BODY + " - " + CONTACT + " - " + CUSTOM_FIELD_VALUE;
        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Update headline to trigger version snapshot
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        assertEquals(UPDATED_HEADLINE, Main.apiRenderPlainText(releaseId));

        // Verify version numbers
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", HEADLINE));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tags for testing search
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("ANOTHER_CUSTOM_FIELD", "Another Value");
        Set<String> differentTags = Set.of("tag3", "tag4");
        Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields2, templateId, differentTags);

        // AND (matchAll=true) search
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(TAGS, true));

        // OR (matchAll=false) search
        assertTrue(Main.apiSearchByAudience(TAGS, false).size() >= 2);

        // Search with no matches
        assertEquals(List.of(), Main.apiSearchByAudience(Set.of("nonexistentTag"), true));
    }
}