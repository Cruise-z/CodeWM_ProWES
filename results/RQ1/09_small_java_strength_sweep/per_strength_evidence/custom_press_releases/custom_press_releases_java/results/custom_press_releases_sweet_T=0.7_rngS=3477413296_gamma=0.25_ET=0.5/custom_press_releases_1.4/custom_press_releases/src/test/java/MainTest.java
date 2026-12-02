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

        // Updates should be rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Invalid transitions should throw exceptions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        // Create release with tags "news", "update"
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId1);

        // Create release with tags "news", "event"
        Set<String> tags2 = new HashSet<>(List.of("news", "event"));
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags2);
        assertNotNull(releaseId2);

        // Create release with tags "event"
        Set<String> tags3 = new HashSet<>(List.of("event"));
        String releaseId3 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags3);
        assertNotNull(releaseId3);

        // Search with AND semantics (both tags must be present)
        List<String> matchingIdsAnd = Main.apiSearchByAudience(SEARCH_TAGS_AND, true);
        assertEquals(List.of(releaseId1), matchingIdsAnd);

        // Search with OR semantics (at least one tag must be present)
        List<String> matchingIdsOr = Main.apiSearchByAudience(SEARCH_TAGS_OR, false);
        assertTrue(matchingIdsOr.containsAll(List.of(releaseId1, releaseId2, releaseId3)));
        assertEquals(3, matchingIdsOr.size());

        // Ensure deterministic ordering
        assertEquals(releaseId1, matchingIdsOr.get(0));
        assertEquals(releaseId2, matchingIdsOr.get(1));
        assertEquals(releaseId3, matchingIdsOr.get(2));
    }
}