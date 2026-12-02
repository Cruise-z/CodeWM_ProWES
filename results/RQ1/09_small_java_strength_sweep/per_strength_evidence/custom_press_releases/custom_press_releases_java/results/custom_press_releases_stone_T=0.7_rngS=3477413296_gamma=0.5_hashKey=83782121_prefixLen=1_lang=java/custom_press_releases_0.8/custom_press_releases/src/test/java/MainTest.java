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
        String templateId = Main.apiCreateTemplate("Event Template", "Event: ${headline}, Details: ${body}, Contact: ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("event");

        String releaseId = Main.apiCreateRelease(
                "Tech Conference",
                "Details about the tech conference.",
                "info@techconf.com",
                customFields,
                templateId,
                tags
        );

        // Update the headline
        Main.apiUpdateField(releaseId, "headline", "Annual Tech Conference");

        // Validate versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Render the updated release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Event: Annual Tech Conference, Details: Details about the tech conference., Contact: info@techconf.com.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("News Template", "News: ${headline}, Description: ${body}, Contact: ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("news");

        String releaseId = Main.apiCreateRelease(
                "New Product Launch",
                "Description of the new product.",
                "sales@example.com",
                customFields,
                templateId,
                tags
        );

        // Submit the release (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update the release when it's PUBLISHED
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        });
        assertEquals("Cannot update a published release", exception.getMessage());

        // Attempt to submit again when it's PUBLISHED
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Cannot submit a non-draft release", exception.getMessage());

        // Attempt to publish again when it's PUBLISHED
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot publish a non-review release", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Generic Template", "Content: ${headline}, More: ${body}, Reach: ${contact}.");

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");

        String releaseId1 = Main.apiCreateRelease(
                "Company Update",
                "Update on company performance.",
                "hr@example.com",
                customFields1,
                templateId,
                tags1
        );

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("event");
        tags2.add("conference");

        String releaseId2 = Main.apiCreateRelease(
                "Tech Conference",
                "Details about the tech conference.",
                "info@techconf.com",
                customFields2,
                templateId,
                tags2
        );

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("news");
        tags3.add("event");

        String releaseId3 = Main.apiCreateRelease(
                "Event Reminder",
                "Reminder for upcoming event.",
                "events@example.com",
                customFields3,
                templateId,
                tags3
        );

        // Search for releases with tags using OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("news", "conference"), false);
        assertEquals(3, resultsOr.size());

        // Search for releases with tags using AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("news", "event"), true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId3, resultsAnd.get(0));
    }
}