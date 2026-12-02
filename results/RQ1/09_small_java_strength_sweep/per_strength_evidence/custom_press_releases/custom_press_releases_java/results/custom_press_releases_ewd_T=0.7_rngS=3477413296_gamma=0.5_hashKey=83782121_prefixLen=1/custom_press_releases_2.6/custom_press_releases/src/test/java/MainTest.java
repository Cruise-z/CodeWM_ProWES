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
        String templateId = Main.apiCreateTemplate("Template1", "Hello, {{name}}! This is a {{action}}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("action", "test");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("draft");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! This is a test.", renderedText);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Template1", "Hello, {{name}}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");

        Set<String> tags = new HashSet<>();
        tags.add("update");
        tags.add("draft");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Bob!", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template1", "Welcome!");
        assertNotNull(templateId);

        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");
        tags.add("draft");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                null,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template1", "Welcome!");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        Set<String> tags1 = new HashSet<>();
        tags1.add("alpha");
        tags1.add("beta");

        String releaseId1 = Main.apiCreateRelease(
                "Alpha Beta Headline",
                "Alpha Beta Body",
                "contact@example.com",
                customFields1,
                templateId,
                tags1
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        Set<String> tags2 = new HashSet<>();
        tags2.add("alpha");
        tags2.add("gamma");

        String releaseId2 = Main.apiCreateRelease(
                "Alpha Gamma Headline",
                "Alpha Gamma Body",
                "contact@example.com",
                customFields2,
                templateId,
                tags2
        );
        assertNotNull(releaseId2);

        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("alpha");
        searchTagsAnd.add("beta");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));

        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("alpha");
        searchTagsOr.add("beta");
        searchTagsOr.add("gamma");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}