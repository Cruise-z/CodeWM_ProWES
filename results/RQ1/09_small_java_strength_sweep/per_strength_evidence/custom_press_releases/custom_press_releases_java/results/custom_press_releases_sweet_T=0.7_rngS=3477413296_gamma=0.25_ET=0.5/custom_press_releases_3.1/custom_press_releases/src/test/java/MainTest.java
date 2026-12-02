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
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Example Headline", "This is an example body.", "john.doe@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: This is an example body.\nContact: john.doe@example.com", renderedText);

        // Verify placeholders remain unchanged for unknown fields
        String templateWithUnknownPlaceholder = "Headline: {headline}\nUnknown: {unknown}";
        String templateIdUnknown = Main.apiCreateTemplate("Template With Unknown", templateWithUnknownPlaceholder);
        String releaseIdUnknown = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "unknown@example.com", new HashMap<>(), templateIdUnknown, new HashSet<>());
        String renderedTextUnknown = Main.apiRenderPlainText(releaseIdUnknown);
        assertEquals("Headline: Unknown Headline\nUnknown: {unknown}", renderedTextUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}");
        assertNotNull(templateId);

        // Create a release
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(releaseId);

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the headline (should create a new version)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit the release (state changes to REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release (state changes to PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update is not allowed in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create some releases with different tags
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}");
        assertNotNull(templateId);

        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact@example.com", new HashMap<>(), templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tech");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact@example.com", new HashMap<>(), templateId, tags2);
        assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("sports");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact@example.com", new HashMap<>(), templateId, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics (default)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("tech"), false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertFalse(matchingReleasesOr.contains(releaseId3));

        // Search with AND semantics
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        assertTrue(matchingReleasesAnd.contains(releaseId1));
        assertFalse(matchingReleasesAnd.contains(releaseId2));
        assertFalse(matchingReleasesAnd.contains(releaseId3));
    }
}