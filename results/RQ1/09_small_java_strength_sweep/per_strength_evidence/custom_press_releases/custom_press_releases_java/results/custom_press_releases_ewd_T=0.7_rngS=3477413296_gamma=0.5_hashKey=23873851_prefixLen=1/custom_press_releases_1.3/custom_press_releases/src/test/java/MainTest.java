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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline}\n{body}\nContact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Test Headline";
        String body = "This is a test body.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain-text
        String expectedOutput = "Test Headline\nThis is a test body.\nContact: contact@example.com";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{unknown}\n{headline}";
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Test Template 2", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(headline, body, contact, customFields, templateWithUnknownPlaceholderId, tags);
        String renderedWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        String expectedOutputWithUnknownPlaceholder = "{unknown}\nTest Headline";
        assertEquals(expectedOutputWithUnknownPlaceholder, renderedWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline}\n{body}\nContact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Test Headline";
        String body = "This is a test body.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        Main.apiUpdateField(releaseId, "field1", "updated_value1");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial snapshot + 3 updates

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Attempt to publish from REVIEW state
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertTrue(exception.getMessage().contains("Cannot update from PUBLISHED"));

        // Attempt to submit from PUBLISHED state
        Exception submitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertTrue(submitException.getMessage().contains("Cannot submit from PUBLISHED"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateName = "Test Template";
        String templateText = "{headline}\n{body}\nContact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create first release
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "contact1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        // Create second release
        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "contact2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Create third release
        String headline3 = "Headline 3";
        String body3 = "Body 3";
        String contact3 = "contact3@example.com";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag2");
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, searchResultsOr.size());
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, searchResultsAnd.size());
        assertTrue(searchResultsAnd.contains(releaseId1));

        // Search with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>();
        searchTagsNonExisting.add("tag5");
        List<String> searchResultsNonExisting = Main.apiSearchByAudience(searchTagsNonExisting, false);
        assertEquals(0, searchResultsNonExisting.size());

        // Search with multiple tags not present in any release
        Set<String> searchTagsMultipleNonExisting = new HashSet<>();
        searchTagsMultipleNonExisting.add("tag5");
        searchTagsMultipleNonExisting.add("tag6");
        List<String> searchResultsMultipleNonExisting = Main.apiSearchByAudience(searchTagsMultipleNonExisting, false);
        assertEquals(0, searchResultsMultipleNonExisting.size());

        // Search with empty tags set (should return all releases)
        Set<String> searchTagsEmpty = new HashSet<>();
        List<String> searchResultsEmpty = Main.apiSearchByAudience(searchTagsEmpty, false);
        assertEquals(3, searchResultsEmpty.size());
        assertTrue(searchResultsEmpty.contains(releaseId1));
        assertTrue(searchResultsEmpty.contains(releaseId2));
        assertTrue(searchResultsEmpty.contains(releaseId3));
    }
}