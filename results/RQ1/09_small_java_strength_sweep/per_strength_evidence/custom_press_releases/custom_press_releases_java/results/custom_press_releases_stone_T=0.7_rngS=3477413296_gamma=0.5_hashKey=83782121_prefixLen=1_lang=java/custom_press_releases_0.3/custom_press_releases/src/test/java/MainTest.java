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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{headline}}, {{body}}, Contact: {{contact}}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("event");

        String releaseId = Main.apiCreateRelease(
                "Annual Meeting",
                "Join us for our annual meeting.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Annual Meeting, Join us for our annual meeting., Contact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                tags
        );

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update a PUBLISHED release", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("event");
        Main.apiCreateRelease(
                "Event 1",
                "Description 1",
                "contact1@example.com",
                customFields1,
                templateId,
                tags1
        );

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        Main.apiCreateRelease(
                "News 1",
                "Description 2",
                "contact2@example.com",
                customFields2,
                templateId,
                tags2
        );

        Map<String, String> customFields3 = new HashSet<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("event");
        tags3.add("sports");
        Main.apiCreateRelease(
                "Sports Event 1",
                "Description 3",
                "contact3@example.com",
                customFields3,
                templateId,
                tags3
        );

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("news", "event"), true);
        assertEquals(1, andResults.size());

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("news", "sports"), false);
        assertEquals(3, orResults.size());
    }
}