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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                Map.of("customField", "customValue"),
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);
        assertEquals("R001", releaseId);
    }

    @Test
    public void testFieldUpdateAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                Map.of("customField", "initialValue"),
                templateId,
                Set.of("audience1", "audience2")
        );

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versions);

        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                Map.of(),
                templateId,
                Set.of()
        );

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                Map.of(),
                templateId,
                Set.of()
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                Map.of(),
                templateId,
                Set.of("audience1", "audience2")
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                Map.of(),
                templateId,
                Set.of("audience2", "audience3")
        );

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("audience2"), false);
        assertEquals(List.of(releaseId1, releaseId2), resultsOr);

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("audience2", "audience3"), true);
        assertEquals(List.of(releaseId2), resultsAnd);
    }
}