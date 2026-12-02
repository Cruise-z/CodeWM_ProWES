
import static org.junit.jupiter.api.Assertions.*;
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
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testApiCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Announcement";
        String templateText = "Headline: {headline}\nBody: {body}\nContact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release based on the template
        String headline = "New Product Launch";
        String body = "We are excited to announce our new product!";
        String contact = "support@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("date", "2023-12-31");
        Set<String> tags = new HashSet<>();
        tags.add("launch");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify placeholders in the rendered text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: New Product Launch\nBody: We are excited to announce our new product!\nContact: support@example.com";
        assertEquals(expectedText, renderedText);
    }

    @Test
    void testLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Template Text");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());

        // Verify initial state is DRAFT
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Submit and verify state transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish and verify state transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    void testVersionHistory() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Template Text");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());

        // Record initial version numbers
        List<Integer> versionNumbersBefore = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbersBefore.size());

        // Update the release and record version numbers
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbersAfter = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbersAfter.size());

        // Verify new version number
        assertFalse(versionNumbersBefore.equals(versionNumbersAfter));
    }

    @Test
    void testApiSearchByAudience() {
        // Create some templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template Text 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template Text 2");
        String templateId3 = Main.apiCreateTemplate("Template 3", "Template Text 3");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact@example.com", new HashMap<>(), templateId1, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tech");
        tags2.add("launch");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact@example.com", new HashMap<>(), templateId2, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("launch");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact@example.com", new HashMap<>(), templateId3, tags3);

        // Search with matchAll=false (OR semantics)
        Set<String> orTags = new HashSet<>();
        orTags.add("tech");
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertTrue(orResults.containsAll(List.of(releaseId1, releaseId2)));

        // Search with matchAll=true (AND semantics)
        Set<String> andTags = new HashSet<>();
        andTags.add("tech");
        andTags.add("launch");
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(List.of(releaseId2), andResults);
    }
}