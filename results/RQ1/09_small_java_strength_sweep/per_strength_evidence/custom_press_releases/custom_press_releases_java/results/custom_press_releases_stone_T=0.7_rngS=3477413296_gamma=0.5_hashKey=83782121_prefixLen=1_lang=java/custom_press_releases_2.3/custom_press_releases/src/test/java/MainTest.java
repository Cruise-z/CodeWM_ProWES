import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("test", "example"));
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, World!", renderedText);
    }

    @Test
    public void testUpdateFieldsWithVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, Set.of("test"));
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, World!", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("test"));
        assertNotNull(releaseId);

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "World");
        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1", "Test Body 1", "test1@example.com", customFields1, templateId, Set.of("test", "example"));

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Everyone");
        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2", "Test Body 2", "test2@example.com", customFields2, templateId, Set.of("example", "global"));

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Specific");
        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3", "Test Body 3", "test3@example.com", customFields3, templateId, Set.of("specific"));

        List<String> resultsOR = Main.apiSearchByAudience(Set.of("test", "global"), false);
        assertEquals(Set.of(releaseId1, releaseId2), new HashSet<>(resultsOR));

        List<String> resultsAND = Main.apiSearchByAudience(Set.of("test", "global"), true);
        assertTrue(resultsAND.isEmpty());
    }
}