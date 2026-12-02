import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");

        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: contact@example.com", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template2", templateWithUnknownPlaceholder);
        assertNotNull(templateIdWithUnknown);

        String releaseIdWithUnknown = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "unknown@example.com", new HashMap<>(), templateIdWithUnknown, new HashSet<>());
        assertNotNull(releaseIdWithUnknown);

        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Headline: Unknown Headline\nBody: Unknown Body\nContact: unknown@example.com\nUnknown: {unknown}", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");

        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update the release in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update the release in PUBLISHED state (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Attempt invalid state transitions
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId)); // Already PUBLISHED
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));   // Cannot go back to REVIEW
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template2", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId2);

        // Create release1 with tags "tech" and "news"
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");
        String releaseId1 = Main.apiCreateRelease("Tech News", "Latest tech news", "tech@example.com", new HashMap<>(), templateId1, tags1);
        assertNotNull(releaseId1);

        // Create release2 with tags "sports" and "news"
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Sports Update", "Latest sports news", "sports@example.com", new HashMap<>(), templateId2, tags2);
        assertNotNull(releaseId2);

        // Create release3 with tags "tech"
        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");
        String releaseId3 = Main.apiCreateRelease("Tech Article", "Detailed tech article", "tech@example.com", new HashMap<>(), templateId1, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics (any of the tags)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tech");
        searchTagsOr.add("sports");
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), searchResultsOr);

        // Search with AND semantics (all of the tags)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tech");
        searchTagsAnd.add("news");
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId1), searchResultsAnd);
    }
}