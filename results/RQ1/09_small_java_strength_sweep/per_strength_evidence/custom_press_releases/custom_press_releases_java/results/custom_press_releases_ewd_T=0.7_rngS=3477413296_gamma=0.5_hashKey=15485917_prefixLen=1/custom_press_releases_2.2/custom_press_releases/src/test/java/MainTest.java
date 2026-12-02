import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
        String templateName = "Test Template";
        String templateText = "Hello ${headline}, ${body}, Contact us at ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release
        String headline = "Welcome";
        String body = "This is a test body.";
        String contact = "test@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("greeting", "Hi");
        Set<String> tags = Set.of("test", "example");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the state of the release
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}, Contact us at ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("greeting", "Hi");
        Set<String> tags = Set.of("test", "example");
        String releaseId = Main.apiCreateRelease("Welcome", "This is a test body.", "test@example.com", customFields, templateId, tags);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update the release in the PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        });
        assertTrue(exception.getMessage().contains("Cannot update fields in current state: PUBLISHED"));
    }

    @Test
    public void testVersionHistory() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}, Contact us at ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("greeting", "Hi");
        Set<String> tags = Set.of("test", "example");
        String releaseId = Main.apiCreateRelease("Welcome", "This is a test body.", "test@example.com", customFields, templateId, tags);

        // Initial version
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 1);
        assertEquals(versions.get(0), 1);

        // Update fields and create new versions
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 4);
        assertEquals(versions.get(0), 1);
        assertEquals(versions.get(1), 2);
        assertEquals(versions.get(2), 3);
        assertEquals(versions.get(3), 4);
    }

    @Test
    public void testTagSearch() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}, Contact us at ${contact}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("greeting", "Hi");
        Set<String> tags1 = Set.of("test", "example");
        Main.apiCreateRelease("Welcome", "This is a test body.", "test@example.com", customFields, templateId, tags1);

        customFields = new HashMap<>();
        customFields.put("greeting", "Hello");
        Set<String> tags2 = Set.of("test");
        Main.apiCreateRelease("Another Release", "Another test body.", "another@example.com", customFields, templateId, tags2);

        customFields = new HashMap<>();
        customFields.put("greeting", "Hey");
        Set<String> tags3 = Set.of("example", "sample");
        Main.apiCreateRelease("Third Release", "Third test body.", "third@example.com", customFields, templateId, tags3);

        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("test", "example"), true);
        assertEquals(resultsAnd.size(), 1);

        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("test", "sample"), false);
        assertEquals(resultsOr.size(), 3);
    }

    @Test
    public void testPlaceholderRendering() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}, Contact us at ${contact}, ${greeting}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("greeting", "Hi");
        Set<String> tags = Set.of("test", "example");
        String releaseId = Main.apiCreateRelease("Welcome", "This is a test body.", "test@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Welcome, This is a test body., Contact us at test@example.com, Hi");
    }
}