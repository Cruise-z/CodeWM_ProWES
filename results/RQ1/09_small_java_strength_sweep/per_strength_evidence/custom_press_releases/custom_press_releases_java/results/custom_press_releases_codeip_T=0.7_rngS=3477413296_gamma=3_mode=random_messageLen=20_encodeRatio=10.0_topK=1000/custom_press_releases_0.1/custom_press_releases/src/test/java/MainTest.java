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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease("Important News", "Details of the news.", "info@example.com", customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId);
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease("Important News", "Details of the news.", "info@example.com", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Important News");
        Main.apiUpdateField(releaseId, "location", "Los Angeles");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update a published release (should fail)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in a PUBLISHED release.", exception.getMessage());

        // Attempt to publish a non-review release (should fail)
        Main.resetInMemoryStore();
        releaseId = Main.apiCreateRelease("Important News", "Details of the news.", "info@example.com", customFields, templateId, tags);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a REVIEW release.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create multiple releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("announcement");

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");

        Set<String> tags3 = new HashSet<>();
        tags3.add("event");

        Main.apiCreateRelease("News 1", "Details of news 1.", "info@example.com", new HashMap<>(), templateId, tags1);
        Main.apiCreateRelease("News 2", "Details of news 2.", "info@example.com", new HashMap<>(), templateId, tags2);
        Main.apiCreateRelease("Event 1", "Details of event 1.", "info@example.com", new HashMap<>(), templateId, tags3);

        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, resultsAnd.size());

        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, resultsOr.size());

        // Search with no matches
        Set<String> tags4 = new HashSet<>();
        tags4.add("nonexistent");
        List<String> resultsNoMatch = Main.apiSearchByAudience(tags4, false);
        assertEquals(0, resultsNoMatch.size());
    }

    @Test
    public void testRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease("Important News", "Details of the news.", "info@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Important News, Details of the news. Contact us at info@example.com.", renderedText);

        // Update a field and render again
        Main.apiUpdateField(releaseId, "headline", "Updated Important News");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Updated Important News, Details of the news. Contact us at info@example.com.", renderedText);

        // Check unknown placeholders remain unchanged
        templateId = Main.apiCreateTemplate("Template with Unknown Placeholder", "Hello ${unknown}.");
        releaseId = Main.apiCreateRelease("Important News", "Details of the news.", "info@example.com", new HashMap<>(), templateId, tags);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello ${unknown}.", renderedText);
    }
}