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
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}}\n{{body}}\nContact: {{contact}}");

        // Validate template creation
        assertNotNull(templateId);
        assertEquals("T1", templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId);
        assertEquals("R1", releaseId);
    }

    @Test
    public void testRenderPlainText() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}}\n{{body}}\nContact: {{contact}}\nCustom: {{customField1}}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Validate rendered text
        assertEquals("Test Headline\nTest Body\nContact: test@example.com\nCustom: value1", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}}\n{{body}}\nContact: {{contact}}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "customField1", "updatedValue1");

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to publish again
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}}\n{{body}}\nContact: {{contact}}");

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("audience3");

        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields3, templateId, tags3);

        // Search with OR semantics (matchAny)
        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("audience1");
        searchTags1.add("audience3");

        List<String> results1 = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(List.of("R1", "R2", "R3"), results1);

        // Search with AND semantics (matchAll)
        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("audience2");
        searchTags2.add("audience3");

        List<String> results2 = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(List.of("R2"), results2);
    }
}