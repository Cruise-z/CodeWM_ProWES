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
        customFields.put("customField1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body, Contact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{headline}}, {{body}}, Contact: {{contact}}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial snapshot + 2 updates

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Try to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{headline}}, {{body}}, Contact: {{contact}}");

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact@example.com", customFields2, templateId, tags2);

        // Search with OR semantics
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience3")), false);
        assertEquals(2, searchResultsOr.size());

        // Search with AND semantics
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience2")), true);
        assertEquals(1, searchResultsAnd.size());
        assertEquals(releaseId1, searchResultsAnd.get(0));
    }
}