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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, {{greeting}}!");
        
        // Validate template creation
        assertNotNull(templateId);
        assertEquals("T1", templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("greeting", "Welcome");

        String releaseId = Main.apiCreateRelease("Greetings", "Welcome to the service!", "support@example.com", customFields, templateId, Set.of("welcome", "news"));

        // Validate release creation
        assertNotNull(releaseId);
        assertEquals("R1", releaseId);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, {{greeting}}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("greeting", "Welcome");
        String releaseId = Main.apiCreateRelease("Greetings", "Welcome to the service!", "support@example.com", customFields, templateId, Set.of("welcome", "news"));

        // Update a field and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Greetings");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(0, 1), versionNumbers);

        // Check updated field
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, Welcome!", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, {{greeting}}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("greeting", "Welcome");
        String releaseId = Main.apiCreateRelease("Greetings", "Welcome to the service!", "support@example.com", customFields, templateId, Set.of("welcome", "news"));

        // Submit and check state
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish and check state
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Ensure illegal transition throws exception
        Exception exception = assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertEquals("Cannot submit from PUBLISHED", exception.getMessage());
    }

    @Test
    public void testTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("field1", "value1");
        String releaseId1 = Main.apiCreateRelease("Release 1", "Content 1", "contact1", customFields1, templateId1, Set.of("tag1", "tag2"));

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field2", "value2");
        String releaseId2 = Main.apiCreateRelease("Release 2", "Content 2", "contact2", customFields2, templateId2, Set.of("tag2", "tag3"));

        // Search with OR condition
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertEquals(Set.of("R1", "R2"), new HashSet<>(resultsOr));

        // Search with AND condition
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(Set.of("R1"), new HashSet<>(resultsAnd));
    }
}