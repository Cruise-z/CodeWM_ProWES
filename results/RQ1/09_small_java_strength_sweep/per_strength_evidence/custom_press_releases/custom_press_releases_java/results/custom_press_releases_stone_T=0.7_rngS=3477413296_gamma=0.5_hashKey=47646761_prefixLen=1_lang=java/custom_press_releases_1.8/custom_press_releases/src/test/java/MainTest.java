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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        assertNotNull(templateId);
        assertEquals("T1", templateId);
    }

    @Test
    public void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience1", "audience2"));
        assertNotNull(releaseId);
        assertEquals("R1", releaseId);
    }

    @Test
    public void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience1", "audience2"));
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nTest Contact", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience1", "audience2"));

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience1", "audience2"));

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(Integer.valueOf(1), versions.get(0));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(Integer.valueOf(2), versions.get(1));

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
        assertEquals(Integer.valueOf(3), versions.get(2));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", Map.of(), templateId, Set.of("audience1", "audience2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", Map.of(), templateId, Set.of("audience2", "audience3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", Map.of(), templateId, Set.of("audience4"));

        List<String> matchesOr = Main.apiSearchByAudience(Set.of("audience2"), false);
        assertEquals(2, matchesOr.size());
        assertTrue(matchesOr.contains(releaseId1));
        assertTrue(matchesOr.contains(releaseId2));

        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("audience2", "audience3"), true);
        assertEquals(1, matchesAnd.size());
        assertEquals(releaseId2, matchesAnd.get(0));
    }

    @Test
    public void testFieldUpdates() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", Map.of(), templateId, Set.of("audience1"));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nUpdated Contact", renderedText);

        Main.apiUpdateField(releaseId, "customField", "Custom Value");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nUpdated Contact", renderedText);

        assertEquals("Custom Value", Main.apiRenderPlainText(releaseId).replace("Updated Headline\nUpdated Body\nUpdated Contact", "").trim());
    }

    @Test
    public void testValidation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");

        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Test Body", "Test Contact", Map.of(), templateId, Set.of()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Test Headline", "", "Test Contact", Map.of(), templateId, Set.of()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Test Headline", "Test Body", "", Map.of(), templateId, Set.of()));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of());

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", ""));
    }
}