import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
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
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                Set.of("audienceA", "audienceB"));
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body. Contact us at test@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}: ${body} - ${contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "initialValue");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                Set.of("audienceA"));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });

        // Verify that invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}: ${body}");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                Map.of(),
                templateId,
                Set.of("audienceA", "audienceB"));

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                Map.of(),
                templateId,
                Set.of("audienceB", "audienceC"));

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact3@example.com",
                Map.of(),
                templateId,
                Set.of("audienceD"));

        // Search with OR semantics
        List<String> orSearchResult = Main.apiSearchByAudience(Set.of("audienceA", "audienceB"), false);
        assertEquals(2, orSearchResult.size());
        assertTrue(orSearchResult.contains(releaseId1));
        assertTrue(orSearchResult.contains(releaseId2));

        // Search with AND semantics
        List<String> andSearchResult = Main.apiSearchByAudience(Set.of("audienceA", "audienceB"), true);
        assertEquals(1, andSearchResult.size());
        assertTrue(andSearchResult.contains(releaseId1));

        // Search with non-matching tags
        List<String> nonMatchSearchResult = Main.apiSearchByAudience(Set.of("audienceX"), false);
        assertEquals(0, nonMatchSearchResult.size());

        // Search with all matching tags
        List<String> allMatchSearchResult = Main.apiSearchByAudience(Set.of("audienceA"), true);
        assertEquals(1, allMatchSearchResult.size());
        assertTrue(allMatchSearchResult.contains(releaseId1));
    }
}