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
    public void testInitializationAndRendering() {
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

        // Check unknown placeholder remains unchanged
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template2", "Headline: {headline}\nUnknown: {unknown}");
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "unknown@example.com", new HashMap<>(), templateIdWithUnknownPlaceholder, new HashSet<>());
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Headline: Unknown Headline\nUnknown: {unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update the release (should create a new version)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify versions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit the release (change state to REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release (change state to PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        String templateId2 = Main.apiCreateTemplate("Template2", "Headline: {headline}\nBody: {body}\nContact: {contact}");

        // Release with tags "tech" and "news"
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields1, templateId1, tags1);

        // Release with tags "sports" and "news"
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields2, templateId2, tags2);

        // Release with tags "tech" and "sports"
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");
        tags3.add("sports");
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields3, templateId1, tags3);

        // Search with OR semantics (matchAll=false)
        Set<String> queryTagsOr = new HashSet<>();
        queryTagsOr.add("tech");
        queryTagsOr.add("sports");
        List<String> resultOr = Main.apiSearchByAudience(queryTagsOr, false);
        assertTrue(resultOr.containsAll(List.of(releaseId1, releaseId2, releaseId3)));

        // Search with AND semantics (matchAll=true)
        Set<String> queryTagsAnd = new HashSet<>();
        queryTagsAnd.add("tech");
        queryTagsAnd.add("news");
        List<String> resultAnd = Main.apiSearchByAudience(queryTagsAnd, true);
        assertEquals(List.of(releaseId1), resultAnd);
    }
}