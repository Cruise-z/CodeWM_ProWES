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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${purpose}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("purpose", "test");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${purpose}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("purpose", "test");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test.", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${purpose}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("purpose", "test");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update fields in PUBLISHED state should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());
    }

    @Test
    public void testSearchByAudience() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${purpose}.");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        customFields1.put("purpose", "test");

        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("example");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "contact1@example.com", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        customFields2.put("purpose", "test");

        Set<String> tags2 = new HashSet<>();
        tags2.add("test");
        tags2.add("sample");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "contact2@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with OR condition (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("test"), false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));

        // Search with AND condition (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("test", "example"), true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId1));

        // Search with non-existent tag
        List<String> matchingReleasesNonExistent = Main.apiSearchByAudience(Set.of("nonexistent"), false);
        assertEquals(0, matchingReleasesNonExistent.size());
    }
}