import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{body}}.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("body", "test");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{body}}.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("body", "test");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{body}}.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("body", "test");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{body}}.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("body", "test");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        Main.apiUpdateField(releaseId, "body", "new test");
        Main.apiUpdateField(releaseId, "headline", "New Headline");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{body}}.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("body", "test");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        customFields2.put("body", "test");
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "contact@example.com",
                customFields2,
                templateId,
                tags2
        );

        // Test OR search
        List<String> resultsOr = Main.apiSearchByAudience(tags, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Test AND search
        List<String> resultsAnd = Main.apiSearchByAudience(tags, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));
    }
}