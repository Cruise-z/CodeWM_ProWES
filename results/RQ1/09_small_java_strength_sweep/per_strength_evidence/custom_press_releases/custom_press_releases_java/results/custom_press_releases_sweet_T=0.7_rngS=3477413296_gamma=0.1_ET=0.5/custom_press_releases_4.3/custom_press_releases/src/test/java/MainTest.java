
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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} Contact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "Wonderland");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("announcements");

        String releaseId = Main.apiCreateRelease("Happy News", "Wonderful event announcement", "alice@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} Contact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "Wonderland");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("announcements");

        String releaseId = Main.apiCreateRelease("Happy News", "Wonderful event announcement", "alice@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiRenderPlainText(releaseId), "Updated Headline: Wonderful event announcement Contact: alice@example.com");

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} Contact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "Wonderland");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("announcements");

        String releaseId = Main.apiCreateRelease("Happy News", "Wonderful event announcement", "alice@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 1);
        assertEquals(versionNumbers.get(0), 1);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 2);
        assertEquals(versionNumbers.get(1), 2);
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} Contact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("location", "Wonderland");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("announcements");

        String releaseId1 = Main.apiCreateRelease("Happy News", "Wonderful event announcement", "alice@example.com", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("location", "Utopia");

        Set<String> tags2 = new HashSet<>();
        tags2.add("announcements");
        tags2.add("events");

        String releaseId2 = Main.apiCreateRelease("Amazing Event", "Another wonderful event", "bob@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("news");
        searchTagsOr.add("events");

        List<String> matchesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(matchesOr.size(), 2);
        assertTrue(matchesOr.contains(releaseId1));
        assertTrue(matchesOr.contains(releaseId2));

        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("announcements");
        searchTagsAnd.add("events");

        List<String> matchesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(matchesAnd.size(), 1);
        assertTrue(matchesAnd.contains(releaseId2));
    }
}