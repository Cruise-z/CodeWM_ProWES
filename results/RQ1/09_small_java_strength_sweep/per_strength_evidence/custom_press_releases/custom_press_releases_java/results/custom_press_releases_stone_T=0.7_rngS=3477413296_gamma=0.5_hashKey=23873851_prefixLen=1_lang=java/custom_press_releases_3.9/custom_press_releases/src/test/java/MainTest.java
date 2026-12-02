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
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease_RenderPlainText() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "Headline: {{HEADLINE}}\nBody: {{BODY}}\nContact: {{CONTACT}}\nCustomField: {{CUSTOM_TESTFIELD}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Test Headline";
        String body = "This is a test body.";
        String contact = "example@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("testField", "Test Custom Value");

        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Act
        String result = Main.apiRenderPlainText(releaseId);

        // Assert
        String expectedOutput = "Headline: Test Headline\nBody: This is a test body.\nContact: example@example.com\nCustomField: Test Custom Value";
        assertEquals(expectedOutput, result, "Rendered plain text does not match expected output");
    }

    @Test
    public void testUpdateField_LifecycleTransition_VersionHistory() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{{HEADLINE}} - {{BODY}} - Contact: {{CONTACT}} - Version: {{CUSTOM_VERSION}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Initial Headline";
        String body = "Initial body.";
        String contact = "contact@example.com";
        Map<String, String> initialCustomFields = new HashMap<>();
        initialCustomFields.put("version", "1.0");

        Set<String> tags = new HashSet<>();
        tags.add("TestUpdate");

        String releaseId = Main.apiCreateRelease(headline, body, contact, initialCustomFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body.");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        Main.apiUpdateField(releaseId, "custom_VERSION", "1.1");

        // Lifecycle transitions
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size(), "There should be 4 versions");

        // Check state
        String state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state, "Release should be in PUBLISHED state");

        // Verify updates in published version
        String result = Main.apiRenderPlainText(releaseId);
        String expectedOutput = "Updated Headline - Updated body. - Contact: updated_contact@example.com - Version: 1.1";
        assertEquals(expectedOutput, result, "Rendered plain text does not match expected output");
    }

    @Test
    public void testSearchByAudience_AND_OR_Semantics() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{{HEADLINE}} - {{BODY}} - Contact: {{CONTACT}} - Tagged: {{CUSTOM_TAGS}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        createRelease(templateId, Set.of("Tag1", "Tag2"));
        createRelease(templateId, Set.of("Tag2", "Tag3"));
        createRelease(templateId, Set.of("Tag4", "Tag5"));

        // Act & Assert - AND Search (Both tags must match)
        Set<String> andTags = new HashSet<>(List.of("Tag2", "Tag3"));
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(1, andResults.size(), "AND search should return 1 result");

        // Act & Assert - OR Search (At least one tag must match)
        Set<String> orTags = new HashSet<>(List.of("Tag2", "Tag4"));
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(2, orResults.size(), "OR search should return 2 results");

        // No match
        Set<String> noMatchTags = new HashSet<>(List.of("Tag9", "Tag8"));
        List<String> noMatchResults = Main.apiSearchByAudience(noMatchTags, true);
        assertTrue(noMatchResults.isEmpty(), "No matching tags should return empty");
    }

    private void createRelease(String templateId, Set<String> tags) {
        String headline = "Headline for Tags";
        String body = "Body for Tags";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();

        Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
    }
}