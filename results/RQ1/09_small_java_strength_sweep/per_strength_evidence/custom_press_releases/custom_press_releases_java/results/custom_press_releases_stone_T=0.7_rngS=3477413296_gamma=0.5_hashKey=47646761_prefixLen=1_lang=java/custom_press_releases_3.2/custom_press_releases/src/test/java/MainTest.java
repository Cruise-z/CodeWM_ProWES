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

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        
        Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", Map.of(), "T001", Set.of("audience1", "audience2"));
        Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", Map.of(), "T001", Set.of("audience2"));
        Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", Map.of(), "T001", Set.of("audience3"));
        
        assertEquals(List.of("R001", "R002"), Main.apiSearchByAudience(Set.of("audience2"), false));
        assertEquals(List.of("R001"), Main.apiSearchByAudience(Set.of("audience1", "audience2"), true));
        assertEquals(List.of(), Main.apiSearchByAudience(Set.of("nonexistent"), false));
    }

    @Test
    public void testPlaceholderSubstitution() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", Map.of("extra", "Extra Info"), "T001", Set.of());
        assertEquals("Test Headline\nTest Body\nContact: test@example.com\nExtra: Extra Info", Main.apiRenderPlainText("R001"));
    }
}