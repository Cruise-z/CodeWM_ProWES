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

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body.", "initial_contact@example.com", new HashMap<>(), templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body.");

        // Get version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(3, versionNumbers.size()); // Initial creation + 2 updates
        Assertions.assertTrue(versionNumbers.contains(1));
        Assertions.assertTrue(versionNumbers.contains(2));
        Assertions.assertTrue(versionNumbers.contains(3));

        // Attempt to update in PUBLISHED state should fail
        Main.apiPublish(releaseId);
        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Not Update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Tech Update", "${headline}\n${body}\nContact: ${contact}");
        String templateId2 = Main.apiCreateTemplate("Marketing Campaign", "${headline}\n${body}\nContact: ${contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");

        Set<String> tags2 = new HashSet<>();
        tags2.add("marketing");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");
        tags3.add("update");

        String releaseId1 = Main.apiCreateRelease("Tech Headline", "Tech Body.", "tech_contact@example.com", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Marketing Headline", "Marketing Body.", "marketing_contact@example.com", new HashMap<>(), templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Tech Update Headline", "Tech Update Body.", "tech_update_contact@example.com", new HashMap<>(), templateId1, tags3);

        // Search for tech releases with OR semantics (matchAll=false)
        List<String> matchingReleasesOR = Main.apiSearchByAudience(tags1, false);
        Assertions.assertEquals(2, matchingReleasesOR.size());
        Assertions.assertTrue(matchingReleasesOR.contains(releaseId1));
        Assertions.assertTrue(matchingReleasesOR.contains(releaseId3));

        // Search for tech releases with AND semantics (matchAll=true)
        List<String> matchingReleasesAND = Main.apiSearchByAudience(tags3, true);
        Assertions.assertEquals(1, matchingReleasesAND.size());
        Assertions.assertTrue(matchingReleasesAND.contains(releaseId3));
    }
}