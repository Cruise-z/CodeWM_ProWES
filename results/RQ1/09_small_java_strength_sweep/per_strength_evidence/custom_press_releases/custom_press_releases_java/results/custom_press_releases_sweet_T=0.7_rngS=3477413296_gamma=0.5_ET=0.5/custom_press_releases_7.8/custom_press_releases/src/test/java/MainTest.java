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
    public void testDeterministicInitAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Here is the body of the test release.", "john.doe@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is Test Headline", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial body of the test release.", "john.doe@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update the body and check versioning
        Main.apiUpdateField(releaseId, "body", "Updated body of the test release.");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main(apiGetState(releaseId), State.REVIEW.name()););

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), State.PUBLISHED.name());

        // Ensure updates are rejected after publish
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Another update to the body.");
        });
        assertTrue(exception.getMessage().contains("Release can only be modified when it's in DRAFT or REVIEW state."));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("event");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Body 1", "john.doe@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Jane Smith");
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Body 2", "jane.smith@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with OR logic, matchAny=true
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("news")), false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertEquals(2, matchingReleasesOr.size());

        // Search with AND logic, matchAny=false
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("news", "event")), true);
        assertTrue(matchingReleasesAnd.contains(releaseId1));
        assertFalse(matchingReleasesAnd.contains(releaseId2));
        assertEquals(1, matchingReleasesAnd.size());
    }
}