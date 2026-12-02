import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
        String templateName = "Test Template";
        String templateText = "Hello, ${name}! This is a ${type} message.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release
        String headline = "Welcome Message";
        String body = "Welcome to our service!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Customer");
        customFields.put("type", "personalized");
        Set<String> tags = Set.of("welcome", "personalized");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello, ${name}! This is a ${type} message.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release
        String headline = "Welcome Message";
        String body = "Welcome to our service!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Customer");
        customFields.put("type", "personalized");
        Set<String> tags = Set.of("welcome", "personalized");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String expectedRenderedText = "Hello, Customer! This is a personalized message.";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello, ${name}! This is a ${type} message.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release
        String headline = "Welcome Message";
        String body = "Welcome to our service!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Customer");
        customFields.put("type", "personalized");
        Set<String> tags = Set.of("welcome", "personalized");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Welcome Message");
        Main.apiUpdateField(releaseId, "body", "Updated welcome text!");
        Main.apiUpdateField(releaseId, "type", "updated");

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Text 1");
        assertNotNull(templateId1);
        String templateId2 = Main.apiCreateTemplate("Template 2", "Text 2");
        assertNotNull(templateId2);

        // Create releases with different tags
        String headline1 = "Message 1";
        String body1 = "Text for message 1";
        String contact1 = "contact1@example.com";
        Map<String, String> custom1 = Map.of();
        Set<String> tags1 = Set.of("tag1", "tag2");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, custom1, templateId1, tags1);
        assertNotNull(releaseId1);

        String headline2 = "Message 2";
        String body2 = "Text for message 2";
        String contact2 = "contact2@example.com";
        Map<String, String> custom2 = Map.of();
        Set<String> tags2 = Set.of("tag2", "tag3");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, custom2, templateId2, tags2);
        assertNotNull(releaseId2);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(List.of(releaseId1), andResults);

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertEquals(List.of(releaseId1, releaseId2), orResults);
    }
}