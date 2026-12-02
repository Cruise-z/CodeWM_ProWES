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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Sample Template";
        String templateText = "Hello {{HEADLINE}}, this is a {{BODY}}. Contact us at {{CONTACT}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Welcome to Our Company";
        String body = "We are excited to announce our new product launch!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("PRODUCT", "Amazing Product");

        Set<String> tags = new HashSet<>();
        tags.add("Launch");
        tags.add("New Product");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Verify release details
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Sample Template";
        String templateText = "Hello {{HEADLINE}}, this is a {{BODY}}. Contact us at {{CONTACT}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Welcome to Our Company";
        String body = "We are excited to announce our new product launch!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("PRODUCT", "Amazing Product");

        Set<String> tags = new HashSet<>();
        tags.add("Launch");
        tags.add("New Product");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update release fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Welcome to Our Amazing Company");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Attempt to update release in PUBLISHED state and verify exception
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateName = "Sample Template";
        String templateText = "Hello {{HEADLINE}}, this is a {{BODY}}. Contact us at {{CONTACT}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases
        Set<String> tags1 = new HashSet<>();
        tags1.add("Launch");
        tags1.add("New Product");

        Set<String> tags2 = new HashSet<>();
        tags2.add("Event");
        tags2.add("New Product");

        Main.apiCreateRelease("Headline 1", "Body 1", "contact1", new HashMap<>(), templateId, tags1);
        Main.apiCreateRelease("Headline 2", "Body 2", "contact2", new HashMap<>(), templateId, tags2);

        // Search with AND semantics
        Set<String> andSearchTags = new HashSet<>();
        andSearchTags.add("Launch");
        andSearchTags.add("New Product");
        assertEquals(1, Main.apiSearchByAudience(andSearchTags, true).size());

        // Search with OR semantics
        Set<String> orSearchTags = new HashSet<>();
        orSearchTags.add("Event");
        assertEquals(2, Main.apiSearchByAudience(orSearchTags, false).size());
    }

    @Test
    public void testPlainTextRendering() {
        // Create template
        String templateName = "Sample Template";
        String templateText = "Hello {{HEADLINE}}, this is a {{BODY}}. Contact us at {{CONTACT}}. Product: {{PRODUCT}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create release
        String headline = "Welcome to Our Company";
        String body = "We are excited to announce our new product launch!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("PRODUCT", "Amazing Product");

        Set<String> tags = new HashSet<>();
        tags.add("Launch");
        tags.add("New Product");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String expectedOutput = "Hello Welcome to Our Company, this is a We are excited to announce our new product launch!. Contact us at info@example.com. Product: Amazing Product";
        assertEquals(expectedOutput, Main.apiRenderPlainText(releaseId));
    }
}