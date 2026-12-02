
import static org.junit.jupiter.api.Assertions.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Initialize store before each test to ensure a clean state
        Main.resetInMemoryStore();
    }

    @Test
    void testLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", customFields, templateId, new HashSet<>(List.of("tech", "breaking")));

        // Check initial state is DRAFT
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify cannot update once published
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    void testInvalidLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", customFields, templateId, new HashSet<>(List.of("tech", "breaking")));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);

        // Verify cannot publish directly from DRAFT to PUBLISHED
        Main.resetInMemoryStore();
        String newReleaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", customFields, templateId, new HashSet<>(List.of("tech", "breaking")));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(newReleaseId));

        // Verify cannot update once published
        Main.apiPublish(newReleaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(newReleaseId, "headline", "Updated Headline"));
    }

    @Test
    void testRenderingAndPlaceholders() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom Field: {{custom_field}}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", customFields, templateId, new HashSet<>(List.of("tech", "breaking")));

        // Render release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Initial Headline\nBody: Initial Body\nContact: test@example.com\nCustom Field: Custom Value";
        assertEquals(expectedText, renderedText);

        // Update a field and take a snapshot
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        expectedText = "Headline: Updated Headline\nBody: Initial Body\nContact: test@example.com\nCustom Field: Custom Value";
        assertEquals(expectedText, renderedText);

        // Verify version snapshotting
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    void testTagSearch() {
        // Create some templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template Name 1", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String templateId2 = Main.apiCreateTemplate("Template Name 2", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "test1@example.com", customFields1, templateId1, new HashSet<>(List.of("tech", "breaking")));

        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "test2@example.com", customFields2, templateId1, new HashSet<>(List.of("tech")));

        Map<String, String> customFields3 = new HashMap<>();
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "test3@example.com", customFields3, templateId2, new HashSet<>(List.of("entertainment")));

        // Search with OR (matchAll=false)
        List<String> matchedIdsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tech")), false);
        assertTrue(matchedIdsOr.containsAll(List.of(releaseId1, releaseId2)));

        // Search with AND (matchAll=true)
        List<String> matchedIdsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tech", "breaking")), true);
        assertEquals(Collections.singletonList(releaseId1), matchedIdsAnd);
    }
}