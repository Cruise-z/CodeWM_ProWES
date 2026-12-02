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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact us at ${contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraInfo", "More info here");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, This is a test body. - Contact us at contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact us at ${contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body.",
                "initial@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body.");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "extraInfo", "Updated extra info");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create multiple templates and releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact us at ${contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("announcement");
        String releaseId1 = Main.apiCreateRelease(
                "News Headline",
                "News Body.",
                "news@example.com",
                new HashMap<>(),
                templateId,
                tags1
        );

        Set<String> tags2 = new HashSet<>();
        tags2.add("event");
        tags2.add("conference");
        String releaseId2 = Main.apiCreateRelease(
                "Event Headline",
                "Event Body.",
                "event@example.com",
                new HashMap<>(),
                templateId,
                tags2
        );

        Set<String> tags3 = new HashSet<>();
        tags3.add("news");
        tags3.add("event");
        String releaseId3 = Main.apiCreateRelease(
                "Joint News and Event Headline",
                "Joint News and Event Body.",
                "joint@example.com",
                new HashMap<>(),
                templateId,
                tags3
        );

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(tags3, true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId3));

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId3));

        orResults = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));
    }
}