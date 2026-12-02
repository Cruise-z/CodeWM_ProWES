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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("test", "example")
        );
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("test", "example")
        );

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("test", "example")
        );

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "World");
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Universe");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is a test body 1.",
                "contact@example.com",
                customFields1,
                templateId,
                Set.of("test", "example")
        );

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is a test body 2.",
                "contact@example.com",
                customFields2,
                templateId,
                Set.of("example", "another")
        );

        List<String> resultsOR = Main.apiSearchByAudience(Set.of("test", "another"), false);
        assertEquals(2, resultsOR.size());

        List<String> resultsAND = Main.apiSearchByAudience(Set.of("test", "example"), true);
        assertEquals(1, resultsAND.size());
        assertEquals(releaseId1, resultsAND.get(0));
    }

    @Test
    public void testPlainTextRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("test", "example")
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, World!", renderedText);
    }
}