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
                "initial_contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);

        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "customField", "customValue");
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());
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

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testRenderPlainText() {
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

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {{name}}! This is a {{headline}}.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is a test body 1.",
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
                "This is a test body 2.",
                "contact@example.com",
                customFields2,
                templateId,
                Set.of("audience2", "audience3")
        );
        assertNotNull(releaseId2);

        Set<String> searchTags = Set.of("audience2");
        List<String> resultsOr = Main.apiSearchByAudience(searchTags, false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        List<String> resultsAnd = Main.apiSearchByAudience(searchTags, true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId2));

        searchTags = Set.of("audience1", "audience3");
        List<String> resultsAndEmpty = Main.apiSearchByAudience(searchTags, true);
        assertTrue(resultsAndEmpty.isEmpty());
    }
}