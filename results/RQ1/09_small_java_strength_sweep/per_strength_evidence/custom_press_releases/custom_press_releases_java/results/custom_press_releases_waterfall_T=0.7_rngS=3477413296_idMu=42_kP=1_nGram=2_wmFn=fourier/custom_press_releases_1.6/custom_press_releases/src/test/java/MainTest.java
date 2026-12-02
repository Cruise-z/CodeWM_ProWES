import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello ${name}, this is a test template.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "This is the body of the test release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello ${name}, this is a test template.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "This is the body of the test release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test template.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello ${name}, this is a test template.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "This is the body of the test release.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "customField", "customValue");

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello ${name}, this is a test template.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "contact1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "contact2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Search by tags (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag2");
        searchTagsAnd.add("tag3");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId2, matchingReleasesAnd.get(0));

        // Search by tags (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");
        searchTagsOr.add("tag3");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
    }
}