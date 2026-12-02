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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {{name}}! This is a {{headline}}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {{name}}! This is a {{headline}}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body.");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial snapshot + 2 updates

        assertEquals(1, versionNumbers.get(0).intValue());
        assertEquals(2, versionNumbers.get(1).intValue());
        assertEquals(3, versionNumbers.get(2).intValue());
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {{name}}! This is a {{headline}}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {{name}}! This is a {{headline}}.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is a test body.",
                "contact@example.com",
                customFields1,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is another test body.",
                "contact@example.com",
                customFields2,
                templateId,
                Set.of("audience2", "audience3")
        );
        assertNotNull(releaseId2);

        Set<String> searchTags1 = Set.of("audience1");
        List<String> results1 = Main.apiSearchByAudience(searchTags1, false);
        assertTrue(results1.contains(releaseId1));
        assertFalse(results1.contains(releaseId2));

        Set<String> searchTags2 = Set.of("audience2");
        List<String> results2 = Main.apiSearchByAudience(searchTags2, false);
        assertTrue(results2.contains(releaseId1));
        assertTrue(results2.contains(releaseId2));

        Set<String> searchTags3 = Set.of("audience1", "audience2");
        List<String> results3 = Main.apiSearchByAudience(searchTags3, true);
        assertTrue(results3.contains(releaseId1));
        assertFalse(results3.contains(releaseId2));

        Set<String> searchTags4 = Set.of("audience2", "audience3");
        List<String> results4 = Main.apiSearchByAudience(searchTags4, true);
        assertFalse(results4.contains(releaseId1));
        assertTrue(results4.contains(releaseId2));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {{name}}! This is a {{headline}}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! This is a Test Headline.", renderedText);
    }
}