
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
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{headline}}, this is a {{body}}. Contact us at {{contact}}.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{headline}}, this is a {{body}}. Contact us at {{contact}}.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{headline}}, this is a {{body}}. Contact us at {{contact}}.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{headline}}, this is a {{body}}. Contact us at {{contact}}.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Example Headline, this is a Example Body. Contact us at example@example.com.", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{headline}}, this is a {{body}}. Contact us at {{contact}}.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");

        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");

        String releaseId1 = Main.apiCreateRelease("Example Headline1", "Example Body1", "example1@example.com", customFields, templateId, tags1);
        assertNotNullNorEmpty(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Example Headline2", "Example Body2", "example2@example.com", customFields, templateId, tags2);
        assertNotNullNorEmpty(releaseId2);

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(matchingReleasesAnd.contains(releaseId1));
        assertEquals(1, matchingReleasesAnd.size());

        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertEquals(2, matchingReleasesOr.size());
    }

    private void assertNotNullNorEmpty(String value) {
        assertNotNullNorNull(value);
        assertNotEmpyt(value);
    }

    private void assertNotNullNorNull(String value) {
        assertNotNull(value);
    }

    private void assertNotEmpyt(String value) {
        assertTrue(!value.isEmpty());
    }
}