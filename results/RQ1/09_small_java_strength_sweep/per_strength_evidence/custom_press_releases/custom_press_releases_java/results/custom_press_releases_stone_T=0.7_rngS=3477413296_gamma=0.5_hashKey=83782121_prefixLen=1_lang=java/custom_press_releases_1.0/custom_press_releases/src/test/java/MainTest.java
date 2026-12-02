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
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("important");

        String releaseId = Main.apiCreateRelease("Welcome!", "This is a welcome message.", "contact@example.com", customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId);
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("important");

        String releaseId = Main.apiCreateRelease("Welcome!", "This is a welcome message.", "contact@example.com", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Welcome Back!");
        Main.apiUpdateField(releaseId, "custom.location", "Los Angeles");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        // Attempt to publish again
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testTagSearch() {
        // Create templates and releases
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("announcement");
        tags1.add("important");

        String releaseId1 = Main.apiCreateRelease("Welcome!", "This is a welcome message.", "contact@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("event");
        tags2.add("important");

        String releaseId2 = Main.apiCreateRelease("Event Announcement", "Join us for an event.", "event@example.com", customFields2, templateId, tags2);

        // Search for releases with tag "important"
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("important")), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search for releases with both tags "announcement" and "important"
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("announcement", "important")), true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId2));

        // Search for non-existent tags
        List<String> resultsEmpty = Main.apiSearchByAudience(new HashSet<>(List.of("nonexistent")), false);
        assertTrue(resultsEmpty.isEmpty());
    }

    @Test
    public void testRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("important");

        String releaseId = Main.apiCreateRelease("Welcome!", "This is a welcome message.", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome!, This is a welcome message. Contact us at contact@example.com.", renderedText);

        // Update a field and render again
        Main.apiUpdateField(releaseId, "headline", "Welcome Back!");
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome Back!, This is a welcome message. Contact us at contact@example.com.", updatedRenderedText);
    }
}