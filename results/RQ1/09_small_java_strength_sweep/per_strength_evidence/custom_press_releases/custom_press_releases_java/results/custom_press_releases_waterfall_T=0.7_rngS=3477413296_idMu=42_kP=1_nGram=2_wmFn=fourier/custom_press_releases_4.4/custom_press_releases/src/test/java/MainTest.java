import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRenderPlainText() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {$name}! This is a {$adjective} release.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alex");
        customFields.put("adjective", "great");
        Set<String> tags = new HashSet<>(Arrays.asList("alpha", "beta"));
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Contact Info", customFields, templateId, tags);

        // Render plain text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alex! This is a great release.", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Template Text");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Arrays.asList("alpha"));
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Contact Info", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size()); // Initial snapshot and one update

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Try to update in REVIEW state (should throw)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Updated Body");
        });
        assertTrue(exception.getMessage().contains("Cannot update fields in published state"));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to publish again (should throw)
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertTrue(publishException.getMessage().contains("Invalid transition: Publish from non-Review state"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Template Text");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(Arrays.asList("alpha", "beta"));
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(Arrays.asList("beta", "gamma"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId, tags2);

        // Search with AND semantics
        List<String> andSearchResult = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("alpha", "beta")), true);
        assertEquals(1, andSearchResult.size());
        assertEquals(releaseId1, andSearchResult.get(0));

        // Search with OR semantics
        List<String> orSearchResult = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("alpha", "gamma")), false);
        assertEquals(2, orSearchResult.size());
        assertTrue(orSearchResult.contains(releaseId1));
        assertTrue(orSearchResult.contains(releaseId2));
    }
}