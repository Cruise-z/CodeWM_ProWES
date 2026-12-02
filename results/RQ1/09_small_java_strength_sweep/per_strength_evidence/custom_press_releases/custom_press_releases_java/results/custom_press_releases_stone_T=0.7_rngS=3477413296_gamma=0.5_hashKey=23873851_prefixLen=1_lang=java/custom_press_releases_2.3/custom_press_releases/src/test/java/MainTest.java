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
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Validate template creation
        assertNotNull(templateId);
        assertTrue(templateId.startsWith("template-"));

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraField", "Extra Value");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId);
        assertTrue(releaseId.startsWith("release-"));
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        // Create a template and a release
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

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
        Main.apiUpdateField(releaseId, "extraField", "Updated Extra Value");

        // Validate field updates
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertTrue(renderedText.contains("Updated Headline"));
        assertTrue(renderedText.contains("Updated Body"));
        assertTrue(renderedText.contains("Updated Contact"));
        assertTrue(renderedText.contains("Updated Extra Value"));

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());

        // Submit and publish release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Validate state transitions
        String state = Main.apiGetState(releaseId);
        assertEquals(State.PUBLISHED.toString(), state);

        // Attempt to update after publishing (should fail)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update a published release", exception.getMessage());

        // Attempt to publish in incorrect state (should fail)
        Main.apiSubmit(releaseId);
        Main.apiSubmit(releaseId); // Try to move to review again after publish
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Release is not in REVIEW state", exception.getMessage());
    }

    @Test
    public void testSearchByAudience() {
        // Create templates and releases with different tags
        String templateName1 = "Test Template 1";
        String templateText1 = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId1 = Main.apiCreateTemplate(templateName1, templateText1);
        String templateName2 = "Test Template 2";
        String templateText2 = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId2 = Main.apiCreateTemplate(templateName2, templateText2);

        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("TagA");
        tags1.add("TagB");

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("TagB");
        tags2.add("TagC");

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        // Search with AND logic
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("TagB");
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(2, resultAnd.size());

        // Search with OR logic
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("TagA");
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultOr.size());

        // Search with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>();
        searchTagsNonExisting.add("TagD");
        List<String> resultNonExisting = Main.apiSearchByAudience(searchTagsNonExisting, false);
        assertEquals(0, resultNonExisting.size());

        // Search with multiple tags for AND logic
        Set<String> searchTagsMultipleAnd = new HashSet<>();
        searchTagsMultipleAnd.add("TagB");
        searchTagsMultipleAnd.add("TagC");
        List<String> resultMultipleAnd = Main.apiSearchByAudience(searchTagsMultipleAnd, true);
        assertEquals(1, resultMultipleAnd.size());
        assertEquals(releaseId2, resultMultipleAnd.get(0));

        // Search with multiple tags for OR logic
        Set<String> searchTagsMultipleOr = new HashSet<>();
        searchTagsMultipleOr.add("TagB");
        searchTagsMultipleOr.add("TagD");
        List<String> resultMultipleOr = Main.apiSearchByAudience(searchTagsMultipleOr, false);
        assertEquals(2, resultMultipleOr.size());

        // Validate result order (deterministic)
        List<String> orderedResult = Main.apiSearchByAudience(tags1, false);
        List<String> expectedOrder = Arrays.asList(releaseId1, releaseId2);
        assertEquals(expectedOrder, orderedResult);
    }
}