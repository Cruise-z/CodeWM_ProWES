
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
        customFields.put("customField", "Custom Value");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline - Test Body - Contact us at test@example.com - Custom Value", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "{{headline}} - {{body}} - Contact us at {{contact}}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 4);
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Search Template", "{{headline}} - {{body}} - Contact us at {{contact}}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields, templateId, tags2);
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields, templateId, tags3);
        assertNotNull(releaseId3);

        List<String> orSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertEquals(orSearchResult.size(), 2);

        List<String> andSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        assertEquals(andSearchResult.size(), 1);
        assertEquals(andSearchResult.get(0), releaseId2);

        List<String> nonMatchResult = Main.apiSearchByAudience(new HashSet<>(List.of("nonexistent")), false);
        assertEquals(nonMatchResult.size(), 0);
    }
}