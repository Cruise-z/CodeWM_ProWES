import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello ${name}, this is a ${type} press release.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "This is the body of the test press release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("type", "Special");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Hello John Doe, this is a Special press release.";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello ${name}, this is a ${type} press release.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "This is the body of the test press release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("type", "Special");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body of the test press release.");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals("REVIEW", stateAfterSubmit);

        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", stateAfterPublish);

        // Ensure no updates allowed after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello ${name}, this is a ${type} press release.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "contact1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        customFields1.put("type", "Special");
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("event");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "contact2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        customFields2.put("type", "Normal");
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Search with OR semantics (match any tag)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("news");
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), resultOr);

        // Search with AND semantics (match all tags)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("news");
        searchTagsAnd.add("event");
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId1), resultAnd);
    }
}