import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact us: ${contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("tag1", "tag2"));
        assertEquals("Hello Test Headline, Test Body - Contact us: Test Contact", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "", "", Map.of(), templateId, Set.of());
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
    }

    @Test
    void testAudienceTagSearch() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "");

        String releaseId1 = Main.apiCreateRelease("", "", "", Map.of(), templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("", "", "", Map.of(), templateId, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("", "", "", Map.of(), templateId, Set.of("tag4"));

        assertEquals(Set.of(releaseId1, releaseId2), new HashSet<>(Main.apiSearchByAudience(Set.of("tag2"), false)));
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(Set.of("tag2", "tag3"), true));
        assertEquals(List.of(), Main.apiSearchByAudience(Set.of("nonexistent"), true));
    }
}