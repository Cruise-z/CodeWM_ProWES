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
        // Initialize the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("T_1", templateId, "First template ID should be T_1");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertEquals("R_1", releaseId, "First release ID should be R_1");

        // Render the plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: test@example.com", renderedText, "Rendered text should match expected output");
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@contact.com", customFields, templateId, tags);

        // Update the headline (should trigger a new version snapshot)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers, "Version numbers should be [1, 2]");

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW", "State should be REVIEW after submitting");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED", "State should be PUBLISHED after publishing");

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"), "Updating field in PUBLISHED state should throw an exception");

        // Verify invalid lifecycle transition
        String newReleaseId = Main.apiCreateRelease("Invalid Transition Headline", "Invalid Body", "invalid@contact.com", customFields, templateId, tags);
        Main.apiPublish(newReleaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(newReleaseId), "Publishing from DRAFT state directly should throw an exception");
    }

    @Test
    void testAudienceTagSearch() {
        // Create templates and multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}");
        Map<String, String> customFields = new HashMap<>();

        // Release with tags "news" and "sports"
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("sports");
        String releaseId1 = Main.apiCreateRelease("Sports News", "Sports Body", "sports@contact.com", customFields, templateId, tags1);

        // Release with tags "news" and "technology"
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        tags2.add("technology");
        String releaseId2 = Main.apiCreateRelease("Tech News", "Tech Body", "tech@contact.com", customFields, templateId, tags2);

        // Release with tags "sports"
        Set<String> tags3 = new HashSet<>();
        tags3.add("sports");
        String releaseId3 = Main.apiCreateRelease("Only Sports", "Sports Only Body", "onlysports@contact.com", customFields, templateId, tags3);

        // Search with matchAll=false (OR semantics)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("news", "technology")), false);
        assertEquals(Set.of(releaseId1, releaseId2, releaseId3), new HashSet<>(matchingReleasesOr), "Search should return all releases with tags 'news', 'technology', or 'sports'");

        // Search with matchAll=true (AND semantics)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("news", "technology")), true);
        assertEquals(Set.of(releaseId2), new HashSet<>(matchingReleasesAnd), "Search should return only releases with tags 'news' and 'technology'");

        // Search with no matches
        List<String> matchingReleasesEmpty = Main.apiSearchByAudience(new HashSet<>(List.of("fiction", "gaming")), false);
        assertEquals(Collections.emptyList(), matchingReleasesEmpty, "Search should return no matches for tags 'fiction' and 'gaming'");
    }
}