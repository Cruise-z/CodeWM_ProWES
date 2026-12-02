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

        // Check initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update a field in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline After Publishing"));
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
        tags1.add("update");
        String releaseId1 = Main.apiCreateRelease("First Headline", "First body of the test release.", "john.doe@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Jane Smith");
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Second Headline", "Second body of the test release.", "jane.smith@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with OR (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("news")), false);
        assertEquals(2, matchingReleasesOr.size());

        // Search with AND (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("news", "update")), true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId1, matchingReleasesAnd.get(0));
    }
}