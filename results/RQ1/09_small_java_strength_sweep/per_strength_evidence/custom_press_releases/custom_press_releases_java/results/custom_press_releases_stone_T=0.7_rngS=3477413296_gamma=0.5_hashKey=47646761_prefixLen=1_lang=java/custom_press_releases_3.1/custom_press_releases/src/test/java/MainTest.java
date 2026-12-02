import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);
        assertEquals("T001", templateId);
    }

    @Test
    public void testReleaseCreation() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", Map.of(), "T001", Set.of("audience1"));
        assertNotNull(releaseId);
        assertEquals("R001", releaseId);
        assertEquals("Test Headline", Main.apiRenderPlainText("R001"));
    }

    @Test
    public void testFieldUpdateAndSnapshotting() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", Map.of(), "T001", Set.of("audience1"));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline", Main.apiRenderPlainText("R001"));

        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline\nInitial Body\nContact: updated@example.com", Main.apiRenderPlainText("R001"));
    }

    @Test
    public void testLifecycleTransitions() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", Map.of(), "T001", Set.of("audience1"));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test@example.com", Map.of(), "T001", Set.of("audience1", "audience2"));
        Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test@example.com", Map.of(), "T001", Set.of("audience2"));
        Main.apiCreateRelease("Test Headline 3", "Test Body 3", "test@example.com", Map.of(), "T001", Set.of("audience3"));

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("audience2"), false);
        assertEquals(List.of("R001", "R002"), resultsOr);

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("audience1", "audience2"), true);
        assertEquals(List.of("R001"), resultsAnd);
    }

    @Test
    public void testPlaceholderSubstitution() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", Map.of("extra", "Extra Info"), "T001", Set.of("audience1"));
        assertEquals("Test Headline\nTest Body\nContact: test@example.com\nExtra: Extra Info", Main.apiRenderPlainText("R001"));
    }
}