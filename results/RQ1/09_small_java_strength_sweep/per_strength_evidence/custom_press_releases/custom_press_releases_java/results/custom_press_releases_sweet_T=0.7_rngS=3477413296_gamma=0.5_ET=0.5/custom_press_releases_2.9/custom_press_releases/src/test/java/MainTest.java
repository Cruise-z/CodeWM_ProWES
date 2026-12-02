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
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("greeting");
        String releaseId = Main.apiCreateRelease("Greetings", "Welcome to our service.", "alice@example.com", customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice!", renderedText);

        // Verify placeholder substitution, unknown placeholders remain unchanged
        customFields.put("unknown", "Unknown Value");
        Main.apiUpdateField(releaseId, "unknown", "Unknown Value");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice!", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("greeting");
        String releaseId = Main.apiCreateRelease("Greetings", "Welcome to our service.", "alice@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Greetings");
        Main.apiUpdateField(releaseId, "body", "Updated Welcome to our service.");

        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify update rejection in PUBLISHED state
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Release can only be submitted when it is in DRAFT state.", exception.getMessage());

        // Verify version snapshots remain consistent
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Hello, {name}!");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Hi, {name}!");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        Set<String> tags1 = new HashSet<>();
        tags1.add("greeting");
        tags1.add("welcome");
        String releaseId1 = Main.apiCreateRelease("Greetings", "Welcome to our service.", "alice@example.com", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = new HashSet<>();
        tags2.add("greeting");
        String releaseId2 = Main.apiCreateRelease("Greetings", "Hi there.", "bob@example.com", customFields2, templateId2, tags2);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("welcome");
        searchTags1.add("greeting");
        List<String> matchingIdsOr = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(List.of(releaseId1, releaseId2), matchingIdsOr);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("welcome");
        searchTags2.add("greeting");
        List<String> matchingIdsAnd = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(List.of(releaseId1), matchingIdsAnd);
    }
}