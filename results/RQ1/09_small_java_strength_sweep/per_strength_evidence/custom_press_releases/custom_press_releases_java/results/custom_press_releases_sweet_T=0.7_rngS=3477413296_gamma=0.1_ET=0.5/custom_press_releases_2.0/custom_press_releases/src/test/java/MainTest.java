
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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{headline}} about {{body}}. Contact us at {{contact}}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is a Test Headline about Test Body. Contact us at contact@example.com.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {{unknown}}, this is a {{headline}} about {{body}}. Contact us at {{contact}}.";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello {{unknown}}, this is a Test Headline about Test Body. Contact us at contact@example.com.", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - {{contact}}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Doe");
        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");
        tags.add("versioning");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial_contact@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        Main.apiUpdateField(releaseId, "name", "Jane Updated");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4, 5), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify that updating fields in PUBLISHED state throws an exception
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Verify that submitting from non-DRAFT state throws an exception
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Verify that publishing from non-REVIEW state throws an exception
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "{{headline}} - {{body}} - {{contact}}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "{{headline}} - {{body}} - {{contact}}");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);

        // Search with matchAll=false (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag2");
        searchTagsOr.add("tag3");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), matchingReleasesOr);

        // Search with matchAll=true (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag2");
        searchTagsAnd.add("tag3");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId2), matchingReleasesAnd);

        // Search with no matches
        Set<String> searchTagsNoMatch = new HashSet<>();
        searchTagsNoMatch.add("tag4");
        List<String> matchingReleasesNoMatch = Main.apiSearchByAudience(searchTagsNoMatch, true);
        assertTrue(matchingReleasesNoMatch.isEmpty());
    }
}