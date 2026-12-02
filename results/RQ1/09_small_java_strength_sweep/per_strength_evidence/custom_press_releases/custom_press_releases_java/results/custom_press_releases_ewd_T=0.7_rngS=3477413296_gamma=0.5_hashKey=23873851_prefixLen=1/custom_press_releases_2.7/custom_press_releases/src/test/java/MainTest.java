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
        customFields.put("customField1", "customValue1");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("sample");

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
        assertEquals(3, versionNumbers.size());

        // Submit and publish release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        String state = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), state);

        // Attempt to update after publishing should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Failed Update");
        });
        assertEquals("Release can only be updated in DRAFT or REVIEW state", exception.getMessage());

        // Attempt to publish again should fail
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Release can only be published from REVIEW state", publishException.getMessage());
    }

    @Test
    public void testSearchByAudience() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create first release with tags
        String headline1 = "First Headline";
        String body1 = "First Body";
        String contact1 = "First Contact";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("sample");

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        // Create second release with different tags
        String headline2 = "Second Headline";
        String body2 = "Second Body";
        String contact2 = "Second Contact";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("test");
        tags2.add("different");

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("test");
        searchTagsAnd.add("sample");

        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultAnd.size());
        assertTrue(resultAnd.contains(releaseId1));

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("test");

        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultOr.size());
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));
    }
}