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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("event");

        String releaseId = Main.apiCreateRelease("Welcome Event", "Join us for an exciting event.", "info@example.com", customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome Event, Join us for an exciting event. Contact us at info@example.com.", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("event");

        String releaseId = Main.apiCreateRelease("Welcome Event", "Join us for an exciting event.", "info@example.com", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Try to publish again
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("event");

        String releaseId1 = Main.apiCreateRelease("Event 1", "Event details 1", "info@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        tags2.add("conference");

        String releaseId2 = Main.apiCreateRelease("Conference 1", "Conference details 1", "info@example.com", customFields2, templateId, tags2);

        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(List.of(releaseId1), resultsAnd);

        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(List.of(releaseId1, releaseId2), resultsOr);
    }
}