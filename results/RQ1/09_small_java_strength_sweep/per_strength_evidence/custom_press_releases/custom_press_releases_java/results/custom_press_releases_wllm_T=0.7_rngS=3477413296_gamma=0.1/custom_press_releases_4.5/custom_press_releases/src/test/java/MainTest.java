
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
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact us at {{contact}} - {{customField}}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Additional Info");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(Main.Draft.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact us at {{contact}} - {{customField}}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Additional Info");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline - Test Body - Contact us at test@example.com - Additional Info", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact us at {{contact}} - {{customField}}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Additional Info");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(Main.Draft.name(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(Main.Review.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.Published.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact us at {{contact}} - {{customField}}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Additional Info");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - Contact us at {{contact}} - {{customField}}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Additional Info");
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("example");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("test");
        tags2.add("beta");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test@example.com", customFields, templateId, tags2);
        assertNotNull(releaseId2);

        Set<String> queryTagsOr = new HashSet<>();
        queryTagsOr.add("test");
        queryTagsOr.add("beta");
        List<String> matchesOr = Main.apiSearchByAudience(queryTagsOr, false);
        assertTrue(matchesOr.contains(releaseId1));
        assertTrue(matchesOr.contains(releaseId2));

        Set<String> queryTagsAnd = new HashSet<>();
        queryTagsAnd.add("test");
        queryTagsAnd.add("beta");
        List<String> matchesAnd = Main.apiSearchByAudience(queryTagsAnd, true);
        assertFalse(matchesAnd.contains(releaseId1));
        assertTrue(matchesAnd.contains(releaseId2));
    }
}