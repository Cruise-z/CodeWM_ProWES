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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = Set.of("audience1", "audience2");
        String releaseId = Main.apiCreateRelease("Welcome", "Welcome to our service!", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the state of the release
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Alice!");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 1);
        assertEquals(versionNumbers.get(0), 0);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = Set.of("audience1", "audience2");
        String releaseId = Main.apiCreateRelease("Welcome", "Welcome to our service!", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 3);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags1 = Set.of("audience1", "audience2");
        String releaseId1 = Main.apiCreateRelease("Welcome", "Welcome to our service!", "contact@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = Set.of("audience2", "audience3");
        String releaseId2 = Main.apiCreateRelease("Welcome", "Welcome to our service!", "contact@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("audience1", "audience2"), true);
        assertEquals(andResults.size(), 1);
        assertTrue(andResults.contains(releaseId1));

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("audience2", "audience3"), false);
        assertEquals(orResults.size(), 2);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
    }
}