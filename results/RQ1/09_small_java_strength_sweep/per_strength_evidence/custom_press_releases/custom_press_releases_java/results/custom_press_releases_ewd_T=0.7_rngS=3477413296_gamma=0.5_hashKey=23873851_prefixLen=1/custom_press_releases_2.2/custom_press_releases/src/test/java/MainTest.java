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
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String expectedOutput = "Test Headline - Test Body - Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testUpdateField_LifecycleTransition_VersionHistory() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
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

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit and publish release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        String state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Attempt to update field after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Attempt to publish again
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish from REVIEW state", publishException.getMessage());
    }

    @Test
    public void testSearchByAudience_AND_OR_Semantics() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        Set<String> tags3 = new HashSet<>(List.of("tag1", "tag3"));

        Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), templateId, tags1);
        Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), templateId, tags2);
        Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", new HashMap<>(), templateId, tags3);

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>(List.of("tag1", "tag2"));
        List<String> andResults = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, andResults.size());

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>(List.of("tag1", "tag2"));
        List<String> orResults = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, orResults.size());

        // Search with non-matching tags
        Set<String> searchTagsNoMatch = new HashSet<>(List.of("tag4", "tag5"));
        List<String> noMatchResults = Main.apiSearchByAudience(searchTagsNoMatch, false);
        assertEquals(0, noMatchResults.size());

        // Search with single matching tag
        Set<String> searchSingleTag = new HashSet<>(List.of("tag3"));
        List<String> singleTagResults = Main.apiSearchByAudience(searchSingleTag, false);
        assertEquals(2, singleTagResults.size());
    }
}