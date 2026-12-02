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
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom: ${customField}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: Initial Contact\nCustom: Custom Value", renderedText);

        // Update a field and check the rendered text again
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Initial Body\nContact: Initial Contact\nCustom: Custom Value", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Get version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update after publishing (should fail)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        assertEquals("Cannot update released press release", exception.getMessage());

        // Attempt to publish again (should fail)
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a press release in REVIEW state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "${headline}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "${headline}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId1, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields, templateId2, tags3);

        // Search with OR semantics (matchAll = false)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertEquals(3, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
        assertTrue(resultsOr.contains(releaseId3));

        // Search with AND semantics (matchAll = true)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));
    }
}