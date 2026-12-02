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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${headline}! This is a ${body} by ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "customValue1");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Test Headline! This is a Test Body by Test Contact.", renderedText);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Update Template", "Update ${headline} with ${body} by ${contact}. ${customField1}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "initialValue");
        Set<String> tags = new HashSet<>();
        tags.add("update");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                tags);
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "customField1", "updatedValue");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Update Updated Headline with Updated Body by Updated Contact. updatedValue", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(5, versionNumbers.size()); // 1 initial + 4 updates
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "Lifecycle ${headline} with ${body} by ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease(
                "Lifecycle Headline",
                "Lifecycle Body",
                "Lifecycle Contact",
                customFields,
                templateId,
                tags);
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
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Search Template", "Search ${headline} with ${body} by ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                customFields1,
                templateId,
                tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                customFields2,
                templateId,
                tags2);
        assertNotNull(releaseId2);

        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));

        List<String> resultsOr = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        Set<String> singleTag = new HashSet<>();
        singleTag.add("tagB");

        List<String> resultsSingleOr = Main.apiSearchByAudience(singleTag, false);
        assertEquals(2, resultsSingleOr.size());
        assertTrue(resultsSingleOr.contains(releaseId1));
        assertTrue(resultsSingleOr.contains(releaseId2));

        List<String> resultsSingleAnd = Main.apiSearchByAudience(singleTag, true);
        assertEquals(2, resultsSingleAnd.size());
        assertTrue(resultsSingleAnd.contains(releaseId1));
        assertTrue(resultsSingleAnd.contains(releaseId2));

        Set<String> nonExistingTag = new HashSet<>();
        nonExistingTag.add("nonExistingTag");

        List<String> resultsNonExisting = Main.apiSearchByAudience(nonExistingTag, true);
        assertEquals(0, resultsNonExisting.size());
    }
}