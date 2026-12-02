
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
        customFields.put("author", "Jane Doe");

        Set<String> tags = new HashSet<>();
        tags.add("internal");
        tags.add("announcements");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} Contact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "Jane Doe");

        Set<String> tags = new HashSet<>();
        tags.add("internal");
        tags.add("announcements");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiRenderPlainText(releaseId), "Updated Headline: Example Body Contact: example@example.com");

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} Contact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "Jane Doe");

        Set<String> tags = new HashSet<>();
        tags.add("internal");
        tags.add("announcements");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 1);
        assertEquals(versionNumbers.get(0), Integer.valueOf(1));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 2);
        assertEquals(versionNumbers.get(1), Integer.valueOf(2));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}: {body} Contact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("author", "Jane Doe");

        Set<String> tags1 = new HashSet<>();
        tags1.add("internal");
        tags1.add("announcements");

        String releaseId1 = Main.apiCreateRelease("Example Headline1", "Example Body1", "example1@example.com", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("author", "John Smith");

        Set<String> tags2 = new HashSet<>();
        tags2.add("external");
        tags2.add("announcements");

        String releaseId2 = Main.apiCreateRelease("Example Headline2", "Example Body2", "example2@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        List<String> matchesOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(matchesOr.contains(releaseId1));
        assertTrue(matchesOr.contains(releaseId2));
        assertEquals(matchesOr.size(), 2);

        List<String> matchesAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(matchesAnd.contains(releaseId1));
        assertFalse(matchesAnd.contains(releaseId2));
        assertEquals(matchesAnd.size(), 1);
    }
}