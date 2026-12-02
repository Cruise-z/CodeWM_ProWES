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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact} - Location: ${location}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body - Contact: contact@example.com - Location: New York", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(2, versionNumbers.get(1).intValue());
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("event");
        tags2.add("update");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields, templateId, tags2);
        assertNotNull(releaseId2);

        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("update");

        List<String> results1 = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(2, results1.size());
        assertTrue(results1.contains(releaseId1));
        assertTrue(results1.contains(releaseId2));

        List<String> results2 = Main.apiSearchByAudience(searchTags1, true);
        assertEquals(2, results2.size());
        assertTrue(results2.contains(releaseId1));
        assertTrue(results2.contains(releaseId2));

        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("news");
        searchTags2.add("event");

        List<String> results3 = Main.apiSearchByAudience(searchTags2, false);
        assertEquals(2, results3.size());
        assertTrue(results3.contains(releaseId1));
        assertTrue(results3.contains(releaseId2));

        List<String> results4 = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(0, results4.size());
    }
}