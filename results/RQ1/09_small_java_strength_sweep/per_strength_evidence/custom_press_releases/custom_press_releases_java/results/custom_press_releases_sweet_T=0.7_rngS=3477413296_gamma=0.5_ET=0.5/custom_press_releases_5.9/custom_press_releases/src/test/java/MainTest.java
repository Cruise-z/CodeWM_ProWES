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
    void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}: ${body} Contact us at ${contact}");
        assertEquals("T1", templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "john.doe@example.com", customFields, templateId, tags);
        assertEquals("R1", releaseId);

        // Render plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is Test Headline: Test Body Contact us at john.doe@example.com", renderedText);

        // Check placeholders that are not replaced stay intact
        String templateWithUnknownPlaceholder = "Hello ${unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("TemplateWithUnknownPlaceholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Test Headline", "Test Body", "john.doe@example.com", new HashMap<>(), templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello ${unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}: ${body} Contact us at ${contact}");
        assertEquals("T1", templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "john.doe@example.com", customFields, templateId, tags);
        assertEquals("R1", releaseId);

        // Check initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update a field and check a new version is created
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}: ${body} Contact us at ${contact}");
        assertEquals("T1", templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("event");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "john.doe@example.com", customFields, templateId, tags1);
        assertEquals("R1", releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "john.doe@example.com", customFields, templateId, tags2);
        assertEquals("R2", releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("event");
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "john.doe@example.com", customFields, templateId, tags3);
        assertEquals("R3", releaseId3);

        // Search with OR semantics (matchAll=false)
        List<String> resultsOr = Main.apiSearchByAudience(tags2, false);
        assertEquals(Set.of("R1", "R2"), new HashSet<>(resultsOr));

        // Search with AND semantics (matchAll=true)
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(Set.of("R1"), new HashSet<>(resultsAnd));
    }
}