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
    private static final String TEMPLATE_TEXT = "Hello {{name}},\n{{headline}}\n{{body}}\nContact us at {{contact}}.";
    private static final String HEADLINE = "Important Update";
    private static final String BODY = "Please find the details below.";
    private static final String CONTACT = "info@example.com";
    private static final String CUSTOM_FIELD_KEY = "name";
    private static final String CUSTOM_FIELD_VALUE = "John Doe";
    private static final Set<String> TAGS = new HashSet<>(Set.of("news", "update"));
    private static final Set<String> SEARCH_TAGS = new HashSet<>(Set.of("news"));
    private static final Set<String> SEARCH_TAGS_ALL = new HashSet<>(Set.of("news", "update"));

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);

        // Render plain text
        String expectedOutput = "Hello John Doe,\nImportant Update\nPlease find the details below.\nContact us at info@example.com.";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {{unknown}},\n{{headline}}\n{{body}}\nContact us at {{contact}}.";
        Main.apiUpdateField(releaseId, "templateText", templateWithUnknownPlaceholder);
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseId);
        String expectedOutputWithUnknown = "Hello {{unknown}},\nImportant Update\nPlease find the details below.\nContact us at info@example.com.";
        assertEquals(expectedOutputWithUnknown, renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);

        // Initial version
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versions);

        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Urgent Update");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versions);

        // Update body
        Main.apiUpdateField(releaseId, "body", "Critical details are provided below.");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versions);

        // Submit (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        // Attempt to publish again
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create release with tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);

        // Create another release with different tags
        Set<String> otherTags = new HashSet<>(Set.of("event", "conference"));
        String releaseId2 = Main.apiCreateRelease("Event Reminder", "Join us for the conference.", CONTACT, customFields, templateId, otherTags);

        // Search with OR semantics (matchAll=false)
        List<String> searchResultOr = Main.apiSearchByAudience(SEARCH_TAGS, false);
        assertTrue(searchResultOr.contains(releaseId1));
        assertFalse(searchResultOr.contains(releaseId2));

        // Search with AND semantics (matchAll=true)
        List<String> searchResultAnd = Main.apiSearchByAudience(SEARCH_TAGS_ALL, true);
        assertTrue(searchResultAnd.contains(releaseId1));
        assertFalse(searchResultAnd.contains(releaseId2));

        // Ensure deterministic ordering
        List<String> searchResultOrder = Main.apiSearchByAudience(TAGS, true);
        assertEquals(List.of(releaseId1), searchResultOrder);
    }
}