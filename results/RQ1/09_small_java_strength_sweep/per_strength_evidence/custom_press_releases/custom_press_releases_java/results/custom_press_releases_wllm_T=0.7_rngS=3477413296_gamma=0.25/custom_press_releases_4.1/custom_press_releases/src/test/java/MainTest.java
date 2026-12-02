
import static org.junit.jupiter.api.Assertions.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Initialize store before each test to ensure a clean state
        Main.resetInMemoryStore();
    }

    @Test
    void testInitializationAndRendering() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Custom Field: {{custom_field}}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "custom_value");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, new HashSet<>());

        // Render the plaintext of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Initial Headline, Body: Initial Body, Contact: contact@example.com, Custom Field: custom_value";
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}, Unknown: {{unknown_field}}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template Name with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateIdWithUnknownPlaceholder, new HashSet<>());
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        String expectedTextWithUnknownPlaceholder = "Headline: Initial Headline, Unknown: {{unknown_field}}";
        assertEquals(expectedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}, Body: {{body}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", Collections.emptyMap(), templateId, new HashSet<>());

        // Verify initial state is DRAFT
        String state = Main.apiGetState(releaseId);
        assertEquals("DRAFT", state);

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);
        // Verify initial snapshot version
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);
        // Verify no further state transition is possible after PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        // Verify update acceptance in DRAFT state
        Main.apiUpdateField(releaseId, "state", "DRAFT");
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        // Verify new snapshot version creation
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create releases with tags
        String templateId1 = Main.apiCreateTemplate("Template Name1", "Headline: {{headline}}, Body: {{body}}");
        String templateId2 = Main.apiCreateTemplate("Template Name2", "Headline: {{headline}}, Body: {{body}}");

        // Release with tags "tech" and "innovation"
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact@example.com", Collections.emptyMap(), templateId1, Set.of("tech", "innovation"));
        // Release with tags "tech"
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact@example.com", Collections.emptyMap(), templateId1, Set.of("tech"));
        // Release with tags "innovation"
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact@example.com", Collections.emptyMap(), templateId1, Set.of("innovation"));
        // Release with tags "sports" and "news"
        String releaseId4 = Main.apiCreateRelease("Headline4", "Body4", "contact@example.com", Collections.emptyMap(), templateId1, Set.of("sports", "news"));

        // Tag search with matchAll=false (OR semantics)
        List<String> matchesOr = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        // Verify results
        assertTrue(matchesOr.containsAll(Set.of(releaseId1, releaseId2, releaseId3, releaseId4)));

        // Tag search with matchAll=true (AND semantics)
        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("tech", "innovation"), true);
        // Verify results
        assertEquals(List.of(releaseId1), matchesAnd);
    }
}