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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());
    }

    @Test
    public void testReleaseCreationAndRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = Map.of("name", "Alice");
        Set<String> tags = Set.of("test", "example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice!", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknown = Main.apiCreateTemplate("Test Template 2", "Hello ${unknown}!");
        releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateWithUnknown, tags);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello ${unknown}!", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = Map.of("name", "Alice");
        Set<String> tags = Set.of("test", "example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = Map.of("name", "Alice");
        Set<String> tags = Set.of("test", "example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = Map.of("name", "Alice");
        Set<String> tags1 = Set.of("test", "example");
        Set<String> tags2 = Set.of("another", "test");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "contact1@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);
        assertFalse(releaseId1.isEmpty());

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "contact2@example.com", customFields, templateId, tags2);
        assertNotNull(releaseId2);
        assertFalse(releaseId2.isEmpty());

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("test"), false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("test", "another"), true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId2, resultsAnd.get(0));

        List<String> resultsNone = Main.apiSearchByAudience(Set.of("nonexistent"), true);
        assertEquals(0, resultsNone.size());
    }
}