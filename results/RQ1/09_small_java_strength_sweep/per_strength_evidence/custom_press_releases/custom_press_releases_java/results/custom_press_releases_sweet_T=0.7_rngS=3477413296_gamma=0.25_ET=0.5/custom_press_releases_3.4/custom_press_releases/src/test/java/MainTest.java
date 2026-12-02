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
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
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
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template Name with Unknown Placeholder", "Headline: {headline}\nBody: {unknown_placeholder}");
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "contact@example.com", new HashMap<>(), templateIdWithUnknownPlaceholder, new HashSet<>());
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Headline: Unknown Headline\nBody: {unknown_placeholder}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(releaseId);

        // Update the headline (should create a new version)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Trying to update a published release should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));

        // Trying to submit a published release should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Trying to publish a draft release should throw an exception
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());
        Main.apiPublish(anotherReleaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create some releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");

        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");
        tags3.add("entertainment");

        String releaseId1 = Main.apiCreateRelease("Tech News", "News Body", "contact@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Sports Update", "Sports Body", "contact@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Tech Entertainment", "Entertainment Body", "contact@example.com", new HashMap<>(), templateId, tags3);

        // Search with OR semantics (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(Set.of("tech"), false);
        assertEquals(List.of(releaseId1, releaseId3), orSearchResults);

        // Search with AND semantics (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        assertEquals(List.of(releaseId1), andSearchResults);

        // Search with multiple tags OR semantics (matchAll=false)
        List<String> multiOrSearchResults = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), multiOrSearchResults);

        // Search with multiple tags AND semantics (matchAll=true)
        List<String> multiAndSearchResults = Main.apiSearchByAudience(Set.of("tech", "sports"), true);
        assertEquals(List.of(), multiAndSearchResults);
    }
}