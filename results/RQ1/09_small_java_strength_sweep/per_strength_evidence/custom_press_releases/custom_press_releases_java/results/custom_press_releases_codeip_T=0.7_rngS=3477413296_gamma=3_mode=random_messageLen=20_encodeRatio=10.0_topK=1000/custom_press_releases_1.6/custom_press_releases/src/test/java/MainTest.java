import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRenderPlainText() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello {{HEADLINE}}, this is a {{BODY}}. Contact us at {{CONTACT}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Welcome";
        String body = "test body";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("CUSTOM_FIELD", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render the plain text
        String expectedOutput = "Hello Welcome, this is a test body. Contact us at info@example.com.";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello {{HEADLINE}}, this is a {{BODY}}. Contact us at {{CONTACT}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Welcome";
        String body = "test body";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("CUSTOM_FIELD", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update the headline
        Main.apiUpdateField(releaseId, "headline", "Updated Welcome");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update the release after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        assertEquals("Cannot update a release that is not in DRAFT or REVIEW state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello {{HEADLINE}}, this is a {{BODY}}. Contact us at {{CONTACT}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("example");

        Set<String> tags2 = new HashSet<>();
        tags2.add("test");

        Set<String> tags3 = new HashSet<>();
        tags3.add("example");

        Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), templateId, tags1);
        Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), templateId, tags2);
        Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", new HashMap<>(), templateId, tags3);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("test");
        searchTagsAnd.add("example");
        List<String> andResults = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, andResults.size());

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("test");
        List<String> orResults = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, orResults.size());
    }
}