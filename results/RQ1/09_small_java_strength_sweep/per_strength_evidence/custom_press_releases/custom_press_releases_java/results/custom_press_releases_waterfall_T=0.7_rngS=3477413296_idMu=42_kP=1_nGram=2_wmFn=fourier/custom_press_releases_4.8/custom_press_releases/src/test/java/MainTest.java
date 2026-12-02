import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice!", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size()); // Initial snapshot and after update
    }

    @Test
    public void testAudienceTagSearch() {
        // Create template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        Set<String> tags1 = new HashSet<>();
        tags1.add("TestTag");
        tags1.add("AliceTag");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is a test body 1.", "contact1@example.com", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = new HashSet<>();
        tags2.add("TestTag");
        tags2.add("BobTag");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is a test body 2.", "contact2@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // Search by tags (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("TestTag");
        searchTagsAnd.add("AliceTag");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId1));

        // Search by tags (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("TestTag");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
    }
}