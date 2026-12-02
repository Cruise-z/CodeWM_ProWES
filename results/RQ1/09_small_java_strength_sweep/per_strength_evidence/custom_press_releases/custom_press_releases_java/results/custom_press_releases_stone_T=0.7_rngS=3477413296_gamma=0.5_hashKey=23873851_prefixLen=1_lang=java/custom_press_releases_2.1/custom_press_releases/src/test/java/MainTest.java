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
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update a published release (should fail)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update a published release", exception.getMessage());

        // Attempt to publish an already published release (should fail)
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Release is not in REVIEW state", publishException.getMessage());
    }

    @Test
    public void testSearchByAudienceTags() {
        // Create templates and releases with different tags
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("TagA");
        tags1.add("TagB");

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("TagB");
        tags2.add("TagC");

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Search with AND logic (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("TagB");
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(2, searchResultsAnd.size()); // Both releases have TagB

        // Search with OR logic (matchAll = false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("TagA");
        searchTagsOr.add("TagC");
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, searchResultsOr.size()); // Both releases have either TagA or TagC

        // Search with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>();
        searchTagsNonExisting.add("TagD");
        List<String> searchResultsNonExisting = Main.apiSearchByAudience(searchTagsNonExisting, true);
        assertEquals(0, searchResultsNonExisting.size()); // No releases have TagD

        // Search with multiple tags not present in all
        Set<String> searchTagsMultiple = new HashSet<>();
        searchTagsMultiple.add("TagA");
        searchTagsMultiple.add("TagC");
        List<String> searchResultsMultiple = Main.apiSearchByAudience(searchTagsMultiple, true);
        assertEquals(0, searchResultsMultiple.size()); // No releases have both TagA and TagC
    }
}