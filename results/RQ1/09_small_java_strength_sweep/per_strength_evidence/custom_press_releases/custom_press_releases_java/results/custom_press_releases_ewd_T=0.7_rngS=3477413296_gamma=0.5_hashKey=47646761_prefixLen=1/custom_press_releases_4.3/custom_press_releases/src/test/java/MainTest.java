
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    void setup() {
        Main.resetInMemoryStore();
        System.out.println("Reset in memory store for each test.");
    }

    @Test
    void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "This is a ${headline}");
        assertNotNull(templateId, "Template should be created successfully.");
    }

    @Test
    void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "This is a ${headline}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience"));
        assertNotNull(releaseId, "Release should be created successfully.");
    }

    @Test
    void testFieldUpdateAndSnapshotting() {
        String templateId = Main.apiCreateTemplate("Test Template", "This is a ${headline}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience"));

        List<Integer> initialVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, initialVersions.size(), "Initial version count should be one.");

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> updatedVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, updatedVersions.size(), "Version count after update should be two.");
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "This is a ${headline}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience"));

        assertEquals("DRAFT", Main.apiGetState(releaseId), "Initial state should be DRAFT.");

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId), "State should be REVIEW after submitting.");

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId), "Trying to publish from REVIEW should throw an exception.");
    }

    @Test
    void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "This is a ${headline}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a Test Headline", renderedText, "Rendered text should correctly substitute placeholders.");
    }

    @Test
    void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "This is a ${headline}");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1", Map.of(), templateId, Set.of("audience1", "audience2"));
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2", Map.of(), templateId, Set.of("audience2"));

        List<String> matchingIdsAnd = Main.apiSearchByAudience(Set.of("audience1", "audience2"), true);
        assertEquals(List.of(releaseId1), matchingIdsAnd, "Matching by AND should return only the release with both tags.");

        List<String> matchingIdsOr = Main.apiSearchByAudience(Set.of("audience2"), false);
        assertEquals(List.of(releaseId1, releaseId2), matchingIdsOr, "Matching by OR should return releases matching either tag.");
    }
}