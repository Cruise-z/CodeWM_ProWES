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
                "Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("audience1"));
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, World!", renderedText);
    }

    @Test
    public void testUpdateFieldsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("audience1"));
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("audience1"));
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
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1", "Body 1", "alice@example.com", customFields1, templateId, Set.of("audience1", "audience2"));

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2", "Body 2", "bob@example.com", customFields2, templateId, Set.of("audience2", "audience3"));

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("audience1"), false);
        assertEquals(1, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("audience2", "audience3"), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId2));

        List<String> resultsEmpty = Main.apiSearchByAudience(Set.of("nonexistent"), false);
        assertTrue(resultsEmpty.isEmpty());
    }
}