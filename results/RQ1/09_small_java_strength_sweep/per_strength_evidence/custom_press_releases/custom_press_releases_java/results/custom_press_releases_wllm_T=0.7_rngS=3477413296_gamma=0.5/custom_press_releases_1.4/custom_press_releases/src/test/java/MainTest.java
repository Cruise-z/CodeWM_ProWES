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
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("greeting", "Welcome");

        Set<String> tags = new HashSet<>();
        tags.add("welcome");
        tags.add("test");

        String releaseId = Main.apiCreateRelease("Greetings", "Welcome to the test!", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the state of the release
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, {{greeting}}!");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("greeting", "Welcome");

        Set<String> tags = new HashSet<>();
        tags.add("welcome");
        tags.add("test");

        String releaseId = Main.apiCreateRelease("Greetings", "Welcome to the test!", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 3); // Initial version + 2 updates

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals(exception.getMessage(), "Cannot update from state: PUBLISHED");
    }

    @Test
    public void testTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Test Template 1", "Hello {{name}}, {{greeting}}!");
        String templateId2 = Main.apiCreateTemplate("Test Template 2", "Hi {{name}}, {{message}}!");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        customFields1.put("greeting", "Welcome");

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        customFields2.put("message", "Hi there");

        Set<String> tags1 = new HashSet<>();
        tags1.add("welcome");
        tags1.add("test");

        Set<String> tags2 = new HashSet<>();
        tags2.add("hello");
        tags2.add("test");

        String releaseId1 = Main.apiCreateRelease("Greetings", "Welcome to the test!", "contact@example.com", customFields1, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Greetings", "Hello Bob!", "contact@example.com", customFields2, templateId2, tags2);

        // Search with AND condition
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(resultsAnd.size(), 1);
        assertTrue(resultsAnd.contains(releaseId1));

        // Search with OR condition
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(resultsOr.size(), 2);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with non-matching tag
        Set<String> nonMatchingTags = new HashSet<>();
        nonMatchingTags.add("nonexistent");

        List<String> resultsNonMatching = Main.apiSearchByAudience(nonMatchingTags, true);
        assertEquals(resultsNonMatching.size(), 0);
    }

    @Test
    public void testRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, {{greeting}}!");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("greeting", "Welcome");

        Set<String> tags = new HashSet<>();
        tags.add("welcome");
        tags.add("test");

        String releaseId = Main.apiCreateRelease("Greetings", "Welcome to the test!", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Alice, Welcome!");

        // Render with unknown placeholder
        String templateId2 = Main.apiCreateTemplate("Test Template 2", "Hello {{name}}, {{unknown}}!");
        String releaseId2 = Main.apiCreateRelease("Greetings", "Welcome to the test!", "contact@example.com", customFields, templateId2, tags);
        String renderedText2 = Main.apiRenderPlainText(releaseId2);
        assertEquals(renderedText2, "Hello Alice, {{unknown}}!");
    }
}