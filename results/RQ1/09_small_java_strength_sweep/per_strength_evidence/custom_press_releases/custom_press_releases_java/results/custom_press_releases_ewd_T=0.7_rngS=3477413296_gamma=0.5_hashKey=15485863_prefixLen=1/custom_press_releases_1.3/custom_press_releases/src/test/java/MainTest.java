import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

## src/test/java/MainTest.java
public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRenderRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is a {event}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("event", "meeting");

        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("internal");

        String releaseId = Main.apiCreateRelease(
                "Meeting Reminder",
                "Reminder for the team meeting.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a meeting.", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Event: {event}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("event", "Conference");

        Set<String> tags = new HashSet<>();
        tags.add("external");

        String releaseId = Main.apiCreateRelease(
                "Conference Reminder",
                "Reminder for the conference event.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Conference Reminder");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempting to update after publishing should throw an exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });

        // Attempting to publish from incorrect state should throw an exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiPublish(releaseId);
        });
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Event: {event}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Event: {event}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("conference");

        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("conference");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("event", "Tech Conference");

        Main.apiCreateRelease(
                "Tech Conference Reminder",
                "Reminder for the tech conference event.",
                "contact@example.com",
                customFields,
                templateId1,
                tags1
        );

        customFields.put("event", "Sports Event");

        Main.apiCreateRelease(
                "Sports Event Reminder",
                "Reminder for the sports event.",
                "contact@example.com",
                customFields,
                templateId2,
                tags2
        );

        customFields.put("event", "Tech Workshop");

        Main.apiCreateRelease(
                "Tech Workshop Reminder",
                "Reminder for the tech workshop.",
                "contact@example.com",
                customFields,
                templateId1,
                tags3
        );

        // Search for releases with tags using AND semantics
        List<String> andResults = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, andResults.size());

        // Search for releases with tags using OR semantics
        List<String> orResults = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, orResults.size());
    }
}