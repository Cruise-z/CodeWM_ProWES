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

        // Initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields should create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit should transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Cannot update fields in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));

        // Invalid transition should throw exception
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields1, templateId, TAGS);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>(List.of("news", "event"));
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put(CUSTOM_FIELD_KEY, "Another Value");

        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // AND search (matchAll=true)
        List<String> resultAnd = Main.apiSearchByAudience(SEARCH_TAGS_AND, true);
        assertEquals(List.of(releaseId1), resultAnd);

        // OR search (matchAll=false)
        List<String> resultOr = Main.apiSearchByAudience(SEARCH_TAGS_OR, false);
        assertEquals(List.of(releaseId1, releaseId2), resultOr);
    }
}