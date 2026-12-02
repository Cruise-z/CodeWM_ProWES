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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${template}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("template", "test");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the state of the release
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testLifecycleTransitionsAndValidation() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${template}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("template", "test");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers, List.of(1, 2, 3));

        // Verify validation
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId)); // Should not allow publishing again
    }

    @Test
    public void testRenderingAndPlaceholderSubstitution() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${template}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("template", "test");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Alice, this is a test.");

        // Update a field and verify placeholder substitution
        Main.apiUpdateField(releaseId, "name", "Bob");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Bob, this is a test.");
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        assertNotNull(templateId1);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("field1", "value1");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact@example.com", customFields1, templateId1, tags1);
        assertNotNull(releaseId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");
        assertNotNull(templateId2);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field2", "value2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact@example.com", customFields2, templateId2, tags2);
        assertNotNull(releaseId2);

        // Search with OR condition
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with AND condition
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId2));
    }
}