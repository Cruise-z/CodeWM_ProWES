import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicInitAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}: ${body} - Contact us at ${contact}");
        assertNotNullNorEmpty(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "alice@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        // Render release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is Test Headline: Test Body - Contact us at alice@example.com", renderedText);

        // Verify placeholders not changed
        String templateWithUnknownPlaceholder = "Hello ${unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        assertNotNullNorEmpty(templateIdWithUnknownPlaceholder);

        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Test Headline", "Test Body", "alice@example.com", customFields, templateIdWithUnknownPlaceholder, tags);
        assertNotNullNorEmpty(releaseIdWithUnknownPlaceholder);

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello ${unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}: ${body} - Contact us at ${contact}");
        assertNotNullNorEmpty(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "alice@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        // Validate initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update and snapshot version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiGetVersionNumbers(releaseId), List.of(1, 2));

        // Submit and verify state transition
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish and verify state transition
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}: ${body} - Contact us at ${contact}");
        assertNotNullNorEmpty(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("event");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "alice@example.com", customFields, templateId, tags1);
        assertNotNullNorEmpty(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "alice@example.com", customFields, templateId, tags2);
        assertNotNullNorEmpty(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("event");
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "alice@example.com", customFields, templateId, tags3);
        assertNotNullNorEmpty(releaseId3);

        // Search with OR (matchAll=false)
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(resultsOr, List.of(releaseId1, releaseId2, releaseId3));

        // Search with AND (matchAll=true)
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(resultsAnd, List.of(releaseId1));

        // Search with no matches
        Set<String> nonExistentTags = new HashSet<>();
        nonExistentTags.add("nonexistent");
        List<String> resultsNone = Main.apiSearchByAudience(nonExistentTags, true);
        assertEquals(resultsNone, List.of()); // Empty list, no matches
    }

    private void assertNotNullNorEmpty(String str) {
        assertNotNull(str);
        assertFalse(str.isEmpty());
    }

    private void assertNotNull(Object obj) {
        assertEquals(true, obj != null);
    }

    private void assertFalse(boolean condition) {
        assertEquals(false, condition);
    }
}