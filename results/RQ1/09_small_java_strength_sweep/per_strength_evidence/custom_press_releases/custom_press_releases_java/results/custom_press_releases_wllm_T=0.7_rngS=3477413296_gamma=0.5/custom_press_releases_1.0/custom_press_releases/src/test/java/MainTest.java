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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${description}.");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("description", "test");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test.", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${description}.");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("description", "test");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${description}.");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        customFields1.put("description", "test");
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("example");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "contact1@example.com", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        customFields2.put("description", "test");
        Set<String> tags2 = new HashSet<>();
        tags2.add("test");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "contact2@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Charlie");
        customFields3.put("description", "test");
        Set<String> tags3 = new HashSet<>();
        tags3.add("example");
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "contact3@example.com", customFields3, templateId, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("test");
        searchTags1.add("example");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(3, matchingReleasesOr.size());

        // Search with AND semantics (matchAll=true)
        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("test");
        searchTags2.add("example");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(2, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId1));
        assertTrue(matchingReleasesAnd.contains(releaseId2));
    }
}