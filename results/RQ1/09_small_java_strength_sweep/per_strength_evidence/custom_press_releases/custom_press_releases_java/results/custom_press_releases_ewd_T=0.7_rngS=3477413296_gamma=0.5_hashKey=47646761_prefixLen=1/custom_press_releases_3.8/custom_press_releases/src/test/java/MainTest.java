
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);
        assertEquals(1, Main.store.templates.size());
    }

    @Test
    void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customKey", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertEquals(1, Main.store.releases.size());
    }

    @Test
    void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customKey", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals("Test Headline\nTest Body\nContact: Test Contact", renderedText);
    }

    @Test
    void testFieldUpdateAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customKey", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        List<Integer> initialVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, initialVersions.size());
        assertEquals(1, initialVersions.get(0).intValue());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> updatedVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, updatedVersions.size());
        assertEquals(2, updatedVersions.get(1).intValue());
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customKey", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    void testLifecycleTransitionsErrors() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customKey", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertEquals("REVIEW", Main.apiGetState(releaseId));
    }

    @Test
    void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Set<String> tags1 = Set.of("tech", "news");
        Set<String> tags2 = Set.of("sports");
        Set<String> tags3 = Set.of("tech");

        String releaseId1 = Main.apiCreateRelease("Tech News", "Latest tech update", "John Doe", Map.of(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Sports Report", "Latest game result", "Jane Smith", Map.of(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Another Tech Article", "More tech details", "Alice Johnson", Map.of(), templateId, tags3);

        List<String> matchingAllTechNews = Main.apiSearchByAudience(Set.of("tech"), true);
        assertEquals(2, matchingAllTechNews.size());
        assertTrue(matchingAllTechNews.contains(releaseId1));
        assertTrue(matchingAllTechNews.contains(releaseId3));

        List<String> matchingAnyTechNews = Main.apiSearchByAudience(Set.of("tech"), false);
        assertEquals(3, matchingAnyTechNews.size());
        assertTrue(matchingAnyTechNews.contains(releaseId1));
        assertTrue(matchingAnyTechNews.contains(releaseId2));
        assertTrue(matchingAnyTechNews.contains(releaseId3));

        List<String> matchingAllTechSportsNews = Main.apiSearchByAudience(Set.of("tech", "sports"), true);
        assertEquals(0, matchingAllTechSportsNews.size());
    }
}