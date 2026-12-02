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

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1"));
        assertNotNull(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1"));
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 1);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 2);

        Main.apiUpdateField(releaseId, "customField", "Custom Value");
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 3);
    }

    @Test
    public void testSubmitAndPublish() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1"));
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "World");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId, Set.of("tag1", "tag2"));

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Everyone");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId, Set.of("tag2", "tag3"));

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Friends");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields3, templateId, Set.of("tag1", "tag3"));

        Set<String> searchTagsOr = new HashSet<>(Set.of("tag2"));
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(resultsOr.size(), 2);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        Set<String> searchTagsAnd = new HashSet<>(Set.of("tag1", "tag3"));
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(resultsAnd.size(), 1);
        assertEquals(resultsAnd.get(0), releaseId3);
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1"));
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello, World!");
    }
}