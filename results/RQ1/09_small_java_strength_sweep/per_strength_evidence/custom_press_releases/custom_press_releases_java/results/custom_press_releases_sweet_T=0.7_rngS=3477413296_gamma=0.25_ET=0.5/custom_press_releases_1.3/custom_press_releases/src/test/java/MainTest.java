import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Default Template";
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom Field: {{customField}}";
    private static final String HEADLINE = "Important Announcement";
    private static final String BODY = "This is the body of the announcement.";
    private static final String CONTACT = "contact@example.com";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Special Value";
    private static final Set<String> TAGS = new HashSet<>(List.of("news", "update"));
    private static final Set<String> SEARCH_TAGS_AND = new HashSet<>(List.of("news", "update"));
    private static final Set<String> SEARCH_TAGS_OR = new HashSet<>(List.of("news", "event"));

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Important Announcement\nBody: This is the body of the announcement.\nContact: contact@example.com\nCustom Field: Special Value";
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}\nUnknown: {{unknown}}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template with Unknown", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateIdWithUnknown, TAGS);
        String renderedWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        String expectedWithUnknown = "Headline: Important Announcement\nUnknown: {{unknown}}";
        assertEquals(expectedWithUnknown, renderedWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);

        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields should create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit should transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Cannot update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Event Announcement", "Event details.", CONTACT, customFields, templateId, new HashSet<>(List.of("event")));
        assertNotNull(releaseId2);

        // AND search: both tags must match
        List<String> andResults = Main.apiSearchByAudience(SEARCH_TAGS_AND, true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId1));

        // OR search: at least one tag must match
        List<String> orResults = Main.apiSearchByAudience(SEARCH_TAGS_OR, false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
    }
}