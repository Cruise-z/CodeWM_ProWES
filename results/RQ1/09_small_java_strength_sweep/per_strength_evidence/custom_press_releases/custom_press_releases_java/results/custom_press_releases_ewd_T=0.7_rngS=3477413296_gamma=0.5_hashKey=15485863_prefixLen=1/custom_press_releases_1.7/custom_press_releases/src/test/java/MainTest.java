import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Initialize the store by resetting it
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${description}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alex");
        customFields.put("description", "test");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("sample");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alex, this is a test.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${description}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alex");
        customFields.put("description", "test");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("sample");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "name", "John");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Attempt to update fields in REVIEW state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "name", "Jane"));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to publish again from PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${description}.");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alex");
        customFields1.put("description", "test");
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("sample");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "John");
        customFields2.put("description", "example");
        Set<String> tags2 = new HashSet<>();
        tags2.add("example");
        tags2.add("sample");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId, tags2);

        // Search for releases with AND semantics
        Set<String> andTags = new HashSet<>();
        andTags.add("test");
        andTags.add("sample");
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(1, andResults.size());
        assertEquals(releaseId1, andResults.get(0));

        // Search for releases with OR semantics
        Set<String> orTags = new HashSet<>();
        orTags.add("sample");
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
    }

    @Test
    public void testValidation() {
        // Attempt to create a release with invalid fields
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("test");

        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Valid Body", "contact@example.com", customFields, "template_0", tags));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "", "contact@example.com", customFields, "template_0", tags));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid Body", "", customFields, "template_0", tags));
    }
}