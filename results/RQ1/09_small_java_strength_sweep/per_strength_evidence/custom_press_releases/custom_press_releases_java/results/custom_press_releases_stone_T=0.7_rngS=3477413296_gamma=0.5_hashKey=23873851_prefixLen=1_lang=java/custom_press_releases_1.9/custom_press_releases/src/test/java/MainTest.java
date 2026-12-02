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
        customFields.put("custom1", "value1");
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
    public void testUpdateField_LifecycleTransitions_VersionHistory() {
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
        assertEquals(3, versionNumbers.size());

        // Submit and publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        String state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Attempt to update after publishing should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testSearchByAudience() {
        // Create templates
        String templateName1 = "Template 1";
        String templateText1 = "{headline} - {body} - {contact}";
        String templateId1 = Main.apiCreateTemplate(templateName1, templateText1);

        String templateName2 = "Template 2";
        String templateText2 = "{headline} - {body} - {contact}";
        String templateId2 = Main.apiCreateTemplate(templateName2, templateText2);

        // Create releases
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId2, tags2);

        // Search with AND semantics
        Set<String> andTags = new HashSet<>();
        andTags.add("audience2");
        andTags.add("audience1");
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId1));

        // Search with OR semantics
        Set<String> orTags = new HashSet<>();
        orTags.add("audience2");
        orTags.add("audience3");
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
    }
}