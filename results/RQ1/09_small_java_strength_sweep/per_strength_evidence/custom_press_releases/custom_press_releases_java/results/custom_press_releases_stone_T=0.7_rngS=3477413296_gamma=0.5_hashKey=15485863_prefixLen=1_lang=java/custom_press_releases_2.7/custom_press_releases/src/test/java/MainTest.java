import org.junit.jupiter.api.Assertions;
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
        // Initialize the store by resetting it before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}\nCustomField: ${customField}");
        
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "ExampleValue");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Sample Headline", "This is a sample body.", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify the rendered text
        String expectedText = "Sample Headline\nThis is a sample body.\nContact: contact@example.com\nCustomField: ExampleValue";
        Assertions.assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");

        // Create a release using the template
        Set<String> tags = new HashSet<>();
        tags.add("tech");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial body.", "contact@example.com", new HashMap<>(), templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body.");

        // Get version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(3, versionNumbers.size());  // Initial + 2 updates
        Assertions.assertTrue(versionNumbers.contains(1));
        Assertions.assertTrue(versionNumbers.contains(2));
        Assertions.assertTrue(versionNumbers.contains(3));

        // Submit the release
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempting to update after publishing should throw an exception
        Exception exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not work");
        });
        Assertions.assertEquals("Cannot update fields in non-draft/review state", exception.getMessage());

        // Attempting to publish from a non-review state should throw an exception
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Another Template", "${headline}\n${body}\nContact: ${contact}");
        releaseId = Main.apiCreateRelease("Another Headline", "Another body.", "contact@example.com", new HashMap<>(), templateId, tags);

        exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        Assertions.assertEquals("Cannot publish from non-review state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with various tags
        String templateId1 = Main.apiCreateTemplate("Tech Update", "${headline}\n${body}\nContact: ${contact}");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("update");

        String releaseId1 = Main.apiCreateRelease("Tech Headline 1", "Tech Body 1.", "contact1@example.com", new HashMap<>(), templateId1, tags1);

        String templateId2 = Main.apiCreateTemplate("Marketing Campaign", "${headline}\n${body}\nContact: ${contact}");
        Set<String> tags2 = new HashSet<>();
        tags2.add("marketing");
        tags2.add("campaign");

        String releaseId2 = Main.apiCreateRelease("Marketing Headline 1", "Marketing Body 1.", "contact2@example.com", new HashMap<>(), templateId2, tags2);

        String releaseId3 = Main.apiCreateRelease("Marketing Headline 2", "Marketing Body 2.", "contact3@example.com", new HashMap<>(), templateId2, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");
        tags3.add("campaign");

        String releaseId4 = Main.apiCreateRelease("Tech Campaign Headline", "Tech Campaign Body.", "contact4@example.com", new HashMap<>(), templateId1, tags3);

        // Search with AND semantics (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(tags3, true);
        Assertions.assertEquals(1, andResults.size());
        Assertions.assertTrue(andResults.contains(releaseId4));

        // Search with OR semantics (matchAll=false)
        List<String> orResults = Main.apiSearchByAudience(tags2, false);
        Assertions.assertEquals(3, orResults.size());
        Assertions.assertTrue(orResults.contains(releaseId2));
        Assertions.assertTrue(orResults.contains(releaseId3));
        Assertions.assertTrue(orResults.contains(releaseId4));
    }
}