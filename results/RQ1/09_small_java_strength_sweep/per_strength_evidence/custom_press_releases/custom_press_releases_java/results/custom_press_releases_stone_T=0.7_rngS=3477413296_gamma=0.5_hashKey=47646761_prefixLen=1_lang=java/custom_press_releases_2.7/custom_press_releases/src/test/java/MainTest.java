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
        assertEquals("Test Headline", Main.apiRenderPlainText(releaseId));
    }

    @Test
    public void testFieldUpdateAndVersioning() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", Map.of(), "T001", Set.of("audience1"));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline", Main.apiGetVersionNumbers(releaseId).size());

        try {
            Main.apiPublish(releaseId);
            fail("Should throw IllegalStateException when publishing a RELEASE in DRAFT state.");
        } catch (IllegalStateException e) {
            assertEquals("Cannot transition from DRAFT to PUBLISHED", e.getMessage());
        }

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        try {
            Main.apiUpdateField(releaseId, "headline", "Try Update Again");
            fail("Should throw IllegalStateException when updating a RELEASE in PUBLISHED state.");
        } catch (IllegalStateException e) {
            assertEquals("Cannot update release in PUBLISHED state", e.getMessage());
        }
    }

    @Test
    public void testSearchByAudience() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Main.apiCreateRelease("Headline 1", "Body 1", "test1@example.com", Map.of(), "T001", Set.of("audience1", "audience2"));
        Main.apiCreateRelease("Headline 2", "Body 2", "test2@example.com", Map.of(), "T001", Set.of("audience2", "audience3"));
        Main.apiCreateRelease("Headline 3", "Body 3", "test3@example.com", Map.of(), "T001", Set.of("audience4"));

        List<String> resultAnd = Main.apiSearchByAudience(Set.of("audience2"), true);
        assertEquals(List.of("R001", "R002"), resultAnd);

        List<String> resultOr = Main.apiSearchByAudience(Set.of("audience2", "audience4"), false);
        assertEquals(List.of("R001", "R002", "R003"), resultOr);
    }

    @Test
    public void testRenderingWithPlaceholders() {
        Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustom: {customField}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", Map.of("customField", "Custom Value"), "T001", Set.of());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: test@example.com\nCustom: Custom Value", renderedText);
    }
}