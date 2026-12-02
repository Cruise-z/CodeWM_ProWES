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
        // Initialize the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "john.doe@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: This is the body of the test release.\nContact: john.doe@example.com", renderedText);

        // Verify placeholder substitution, unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nAuthor: ${author}\nUnknown: ${unknown}";
        String templateId2 = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is the body of the test release 2.", "john.doe@example.com", customFields, templateId2, tags);
        String renderedText2 = Main.apiRenderPlainText(releaseId2);
        assertEquals("Headline: Test Headline 2\nBody: This is the body of the test release 2.\nContact: john.doe@example.com\nAuthor: John Doe\nUnknown: ${unknown}", renderedText2);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Initial body.", "john.doe@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update headline (should trigger a snapshot)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit (DRAFT -> REVIEW) then publish (REVIEW -> PUBLISHED)
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.REVIEW.toString());
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.PUBLISHED.toString());

        // Verify invalid transitions throw
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId)); // Cannot publish from PUBLISHED
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));   // Cannot submit from PUBLISHED

        // Verify updates are rejected in PUBLISHED
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();

        // Release 1: news, technology
        customFields.put("author", "John Doe");
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("technology");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Body 1.", "john.doe@example.com", customFields, templateId, tags1);

        // Release 2: news, science
        customFields.put("author", "Jane Smith");
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        tags2.add("science");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Body 2.", "jane.smith@example.com", customFields, templateId, tags2);

        // Release 3: sports
        customFields.put("author", "Alice Johnson");
        Set<String> tags3 = new HashSet<>();
        tags3.add("sports");
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Body 3.", "alice.johnson@example.com", customFields, templateId, tags3);

        // Verify OR (matchAll=false) returns any with overlapping tags
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("news", "sports")), false);
        assertTrue(matchingReleasesOr.containsAll(List.of(releaseId1, releaseId2, releaseId3)));

        // Verify AND (matchAll=true) returns only those containing all requested tags
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("news", "technology")), true);
        assertEquals(List.of(releaseId1), matchingReleasesAnd);
    }
}