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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraInfo", "Extra details here.");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("press");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body.", "info@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, This is the body. Contact us at info@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body.", "initial@example.com", customFields, templateId, tags);

        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Update body
        Main.apiUpdateField(releaseId, "body", "Updated Body.");
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "updated@example.com"));

        // Attempt to publish again
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Text");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Text");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("press");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("news");
        tags3.add("technology");

        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields3, templateId1, tags3);

        // Search for releases with tags (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("news");
        searchTagsOr.add("technology");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId3));
        assertTrue(resultsOr.contains(releaseId2)); // This should be included because we're using OR semantics

        // Search for releases with tags (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("news");
        searchTagsAnd.add("technology");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId3));
    }
}