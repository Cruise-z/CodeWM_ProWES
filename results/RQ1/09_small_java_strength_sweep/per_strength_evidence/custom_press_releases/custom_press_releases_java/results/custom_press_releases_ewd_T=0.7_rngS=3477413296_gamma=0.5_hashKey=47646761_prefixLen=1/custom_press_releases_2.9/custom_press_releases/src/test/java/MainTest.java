
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testInitialization() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();
        assertEquals(0, Main.apiGetVersionNumbers(Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}"), Set.of("TagA"))).size());
    }

    @Test
    void testRendering() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("TagA"));
        assertEquals("Test Headline\nTest Body\nContact: Test Contact", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleTransitionsAndVersioning() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", Map.of(), templateId, Set.of("TagA", "TagB"));

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Initial Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId + "invalid"));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testSearchByAudience() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact: {contact}");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", Map.of(), templateId, Set.of("TagA", "TagB"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", Map.of(), templateId, Set.of("TagA", "TagC"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", Map.of(), templateId, Set.of("TagB", "TagC"));

        assertEquals(List.of(releaseId1), Main.apiSearchByAudience(Set.of("TagA", "TagB"), true));
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("TagA", "TagC"), true));
        assertEquals(List.of(releaseId3), Main.apiSearchByAudience(Set.of("TagB", "TagC"), true));

        assertEquals(List.of(releaseId1, releaseId2), Main.apiSearchByAudience(Set.of("TagA", "TagB"), false));
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("TagA", "TagC"), false));
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), Main.apiSearchByAudience(Set.of("TagA", "TagB", "TagC"), false));
    }
}