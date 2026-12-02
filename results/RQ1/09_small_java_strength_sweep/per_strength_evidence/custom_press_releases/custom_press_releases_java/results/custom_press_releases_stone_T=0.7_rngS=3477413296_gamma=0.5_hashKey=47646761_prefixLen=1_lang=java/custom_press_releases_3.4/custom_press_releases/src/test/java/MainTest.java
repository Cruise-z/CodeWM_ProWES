import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitialization() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\n{contact}\n{custom}");
        assertNotNull(templateId);

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", Map.of("custom", "Custom Value"), templateId, Set.of("tag1", "tag2"));
        assertNotNull(releaseId);

        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    public void testRenderingAndLifecycle() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\n{contact}\n{custom}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", Map.of("custom", "Custom Value"), templateId, Set.of("tag1", "tag2"));

        assertEquals("Initial Headline\nInitial Body\nInitial Contact\nCustom Value", Main.apiRenderPlainText(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
        assertEquals("Updated Headline\nInitial Body\nInitial Contact\nCustom Value", Main.apiRenderPlainText(releaseId));

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Too late"));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\n{contact}\n{custom}");
        String releaseId1 = Main.apiCreateRelease("h1", "b1", "c1", Map.of(), templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("h2", "b2", "c2", Map.of(), templateId, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("h3", "b3", "c3", Map.of(), templateId, Set.of("tag1", "tag4"));

        assertEquals(Set.of(releaseId1, releaseId2, releaseId3), new LinkedHashSet<>(Main.apiSearchByAudience(Set.of("tag1", "tag2"), false)));
        assertEquals(Set.of(releaseId1), new LinkedHashSet<>(Main.apiSearchByAudience(Set.of("tag1", "tag2"), true)));
        assertEquals(Set.of(releaseId1, releaseId3), new LinkedHashSet<>(Main.apiSearchByAudience(Set.of("tag1"), false)));
        assertEquals(Set.of(), new LinkedHashSet<>(Main.apiSearchByAudience(Set.of("non-existent"), false)));
    }
}