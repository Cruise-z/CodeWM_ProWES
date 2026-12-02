import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is a {description}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("description", "test");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        String releaseId = Main.apiCreateRelease("Welcome", "Welcome to our service!", "support@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        String releaseId = Main.apiCreateRelease("Welcome", "Welcome to our service!", "support@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates

        // Check state transitions
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Try updating in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Charlie");
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("sports");
        String releaseId1 = Main.apiCreateRelease("News Release", "Latest news.", "news@example.com", customFields, Main.apiCreateTemplate("News Template", "{name}"), tags1);

        customFields.put("name", "David");
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("weather");
        String releaseId2 = Main.apiCreateRelease("Sports Release", "Latest sports.", "sports@example.com", customFields, Main.apiCreateTemplate("Sports Template", "{name}"), tags2);

        customFields.put("name", "Eve");
        Set<String> tags3 = new HashSet<>();
        tags3.add("weather");
        String releaseId3 = Main.apiCreateRelease("Weather Release", "Latest weather.", "weather@example.com", customFields, Main.apiCreateTemplate("Weather Template", "{name}"), tags3);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("sports", "news")), true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId1));

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("sports", "news")), false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
    }
}