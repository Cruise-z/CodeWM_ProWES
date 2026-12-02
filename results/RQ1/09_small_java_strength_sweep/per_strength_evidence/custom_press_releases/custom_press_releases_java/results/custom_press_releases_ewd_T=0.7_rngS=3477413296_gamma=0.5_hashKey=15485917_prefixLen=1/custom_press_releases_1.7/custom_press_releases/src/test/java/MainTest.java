import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());
    }

    @Test
    public void testCreateRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = Set.of("test", "example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = Set.of("test", "example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Alice!");
    }

    @Test
    public void testUpdateField() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = Set.of("test", "example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "name", "Bob");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Bob!");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 3);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = Set.of("test", "example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags1 = Set.of("test", "example");
        Set<String> tags2 = Set.of("test");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "contact@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "contact@example.com", customFields, templateId, tags2);

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("test", "example"), true);
        assertEquals(resultsAnd.size(), 1);
        assertTrue(resultsAnd.contains(releaseId1));

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("test"), false);
        assertEquals(resultsOr.size(), 2);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}