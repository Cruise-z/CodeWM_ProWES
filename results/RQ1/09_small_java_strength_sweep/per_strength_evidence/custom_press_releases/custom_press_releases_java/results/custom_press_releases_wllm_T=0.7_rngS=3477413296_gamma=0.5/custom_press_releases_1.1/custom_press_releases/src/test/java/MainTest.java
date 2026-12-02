import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        
        // Verify template creation
        assertEquals("template-1", templateId);
        
        // Verify release creation
        assertEquals("release-1", releaseId);
    }

    @Test
    public void testUpdateFieldsAndVersioning() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        
        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        Main.apiUpdateField(releaseId, "newField", "New Value");
        
        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4, 5), versionNumbers);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        
        // Submit and Publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        
        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        
        // Attempt illegal transitions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Hello ${name}!");
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Hello ${name}!");
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);

        String templateId3 = Main.apiCreateTemplate("Template 3", "Hello ${name}!");
        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Charlie");
        Set<String> tags3 = new HashSet<>();
        tags3.add("audience1");
        tags3.add("audience2");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields3, templateId3, tags3);

        // Search with OR semantics
        List<String> orSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience1")), false);
        assertTrue(orSearchResults.containsAll(List.of("release-1", "release-3")));

        // Search with AND semantics
        List<String> andSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience2")), true);
        assertTrue(andSearchResults.containsAll(List.of("release-3")));
        assertFalse(andSearchResults.containsAll(List.of("release-1", "release-2")));
    }

    @Test
    public void testRendering() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${organization}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("organization", "TechCorp");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        
        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is TechCorp!", renderedText);
    }
}