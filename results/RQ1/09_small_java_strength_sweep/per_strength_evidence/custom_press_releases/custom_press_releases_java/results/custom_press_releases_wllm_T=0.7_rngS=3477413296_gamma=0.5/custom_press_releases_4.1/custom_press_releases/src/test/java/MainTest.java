import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        // Initialize store before each test to ensure a clean environment
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "More details here.");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Render the plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, this is Test Body.", renderedText);

        // Verify placeholders not found remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${unknown}";
        String templateUnknownPlaceholderId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateUnknownPlaceholderId, tags);
        String renderedUnknownText = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        assertEquals("Hello ${unknown}", renderedUnknownText);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "More details here.");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", customFields, templateId, tags);

        // Validate creation and initial state
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        // Submit and verify transition
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish and verify transition
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify version snapshots created during transitions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        // Verify update in DRAFT state (need to create another release)
        String releaseId2 = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", customFields, templateId, tags);
        Main.apiUpdateField(releaseId2, "headline", "Updated Headline");
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId2));

        // Verify version snapshot creation after update in DRAFT state
        List<Integer> updatedVersionNumbers = Main.apiGetVersionNumbers(releaseId2);
        assertEquals(2, updatedVersionNumbers.size());

        // Verify update rejection on submit if validation fails
        Main.apiUpdateField(releaseId2, "headline", "");
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId2));
    }

    @Test
    void testAudienceTagSearch() {
        // Create multiple releases with different tags
        Map<String, String> noCustomFields = new HashMap<>();

        // Release with tags "tech" and "news"
        String releaseId1 = Main.apiCreateRelease("Tech News", "Latest tech developments", "tech@news.com", noCustomFields, apiCreateTemplate("Template 1", "Content 1"), Set.of("tech", "news"));

        // Release with tags "sports" and "news"
        String releaseId2 = Main.apiCreateRelease("Sports Event", "Today’s sports results", "sports@news.com", noCustomFields, apiCreateTemplate("Template 2", "Content 2"), Set.of("sports", "news"));

        // Release with only tag "music"
        String releaseId3 = Main.apiCreateRelease("Music Album", "New album released", "music@news.com", noCustomFields, apiCreateTemplate("Template 3", "Content 3"), Set.of("music"));

        // Search with OR condition
        List<String> orSearchResults = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        assertEquals(Set.of(releaseId1, releaseId2), new HashSet<>(orSearchResults));

        // Search with AND condition
        List<String> andSearchResults = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        assertEquals(Set.of(releaseId1), new HashSet<>(andSearchResults));

        // Search with no matching tags
        List<String> noMatchResults = Main.apiSearchByAudience(Set.of("gaming"), false);
        assertEquals(Set.of(), new HashSet<>(noMatchResults));
    }
}