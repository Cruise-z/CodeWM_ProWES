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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("important");

        String releaseId = Main.apiCreateRelease(
                "Meeting Reminder",
                "The meeting is scheduled for tomorrow.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Validate release creation
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Meeting Reminder, The meeting is scheduled for tomorrow. Contact us at contact@example.com.", renderedText);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Event Template", "Event: ${headline}, Description: ${body}, Location: ${location}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "Conference Room");
        Set<String> tags = new HashSet<>();
        tags.add("event");

        String releaseId = Main.apiCreateRelease(
                "Annual Meeting",
                "Annual meeting for all employees.",
                "admin@example.com",
                customFields,
                templateId,
                tags
        );

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Annual Meeting");
        Main.apiUpdateField(releaseId, "location", "Main Hall");

        // Render the updated release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Event: Updated Annual Meeting, Description: Annual meeting for all employees, Location: Main Hall.", renderedText);

        // Check versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("News Template", "Breaking News: ${headline}, Details: ${body}, Contact: ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("news");

        String releaseId = Main.apiCreateRelease(
                "New Product Launch",
                "We are excited to announce our new product!",
                "info@example.com",
                customFields,
                templateId,
                tags
        );

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update the published release
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        });
        assertEquals("Cannot update a published release", exception.getMessage());

        // Attempt to submit the published release
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Cannot submit a non-draft release", exception.getMessage());

        // Attempt to publish the published release
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot publish a non-review release", exception.getMessage());
    }

    @Test
    public void testSearchByAudience() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Content.");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Content.");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease(
                "Release 1",
                "Release 1 Content.",
                "contact1@example.com",
                customFields1,
                templateId1,
                tags1
        );

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease(
                "Release 2",
                "Release 2 Content.",
                "contact2@example.com",
                customFields2,
                templateId2,
                tags2
        );

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId1, resultsAnd.get(0));

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag2");
        searchTagsOr.add("tag3");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}