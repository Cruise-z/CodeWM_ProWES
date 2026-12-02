import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testDeterministicInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}, Contact us: ${contact}");
        Map<String, String> customFields = Map.of("greeting", "Hi");
        Set<String> tags = Set.of("audienceA");

        String releaseId = Main.apiCreateRelease(
                "Welcome Event",
                "Join us for the welcome event!",
                "contact@example.com",
                customFields,
                templateId,
                tags);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome Event, Join us for the welcome event!, Contact us: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}, Contact us: ${contact}");
        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of();

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                tags);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should fail"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}, Contact us: ${contact}");

        Map<String, String> customFieldsA = Map.of();
        Map<String, String> customFieldsB = Map.of();
        Map<String, String> customFieldsC = Map.of();
        Set<String> tagsA = Set.of("audienceA", "audienceB");
        Set<String> tagsB = Set.of("audienceB");
        Set<String> tagsC = Set.of("audienceA");

        Main.apiCreateRelease(
                "Event A",
                "Description A",
                "contact@example.com",
                customFieldsA,
                templateId,
                tagsA);

        Main.apiCreateRelease(
                "Event B",
                "Description B",
                "contact@example.com",
                customFieldsB,
                templateId,
                tagsB);

        Main.apiCreateRelease(
                "Event C",
                "Description C",
                "contact@example.com",
                customFieldsC,
                templateId,
                tagsC);

        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("audienceA"), false);
        assertEquals(List.of("release-1", "release-3"), searchResultsOr);

        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("audienceA", "audienceB"), true);
        assertEquals(List.of("release-1"), searchResultsAnd);
    }
}