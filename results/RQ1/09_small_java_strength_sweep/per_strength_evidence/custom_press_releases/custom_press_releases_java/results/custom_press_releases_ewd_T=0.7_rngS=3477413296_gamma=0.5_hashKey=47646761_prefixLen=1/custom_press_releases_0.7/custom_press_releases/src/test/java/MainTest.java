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

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("purpose", "test");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the release state
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${purpose}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");
        customFields.put("purpose", "test");
        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields to create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update in PUBLISHED state (should throw an exception)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        assertNotNull(templateId1);
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);
        assertNotNull(releaseId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");
        assertNotNull(templateId2);
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tagA");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);
        assertNotNull(releaseId2);

        // Search with OR semantics (matchAny)
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tagA")), false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with AND semantics (matchAll)
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tagA", "tagB")), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));
    }

    @Test
    public void testPlainTextRendering() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${purpose}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Charlie");
        customFields.put("purpose", "test");
        Set<String> tags = new HashSet<>();
        tags.add("rendering");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Charlie, this is a test.", renderedText);

        // Update a field and render again to check versioning
        Main.apiUpdateField(releaseId, "purpose", "update");
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Charlie, this is a update.", updatedRenderedText);
    }
}