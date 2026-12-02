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
    public void testCreateTemplateAndRelease_RenderPlainText() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom: ${customField}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Test Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String expectedOutput = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom: Test Custom Value";
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedOutput, renderedText, "Rendered text does not match expected output");
    }

    @Test
    public void testUpdateField_Lifecycle_Transitions() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size(), "There should be two versions after updates");

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW", "Release state should be REVIEW after submission");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED", "Release state should be PUBLISHED after publication");

        // Attempt to update field when in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Invalid Update");
        });
        assertEquals("Cannot submit from PUBLISHED", exception.getMessage(), "Exception message mismatch");
    }

    @Test
    public void testSearchByAudience() {
        // Create template
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("TagA", "TagB"));

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("TagB", "TagC"));

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Search with AND condition
        Set<String> searchTagsAnd = new HashSet<>(List.of("TagA", "TagB"));
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultAnd.size(), "AND search should return one release");
        assertTrue(resultAnd.contains(releaseId1), "Result should contain releaseId1");

        // Search with OR condition
        Set<String> searchTagsOr = new HashSet<>(List.of("TagB", "TagC"));
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultOr.size(), "OR search should return two releases");
        assertTrue(resultOr.contains(releaseId1), "Result should contain releaseId1");
        assertTrue(resultOr.contains(releaseId2), "Result should contain releaseId2");
    }
}