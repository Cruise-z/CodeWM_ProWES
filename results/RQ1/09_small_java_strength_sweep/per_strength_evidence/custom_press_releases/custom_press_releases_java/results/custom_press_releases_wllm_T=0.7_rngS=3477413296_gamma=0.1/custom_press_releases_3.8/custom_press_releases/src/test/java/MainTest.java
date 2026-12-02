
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
        String templateId = Main.apiCreateTemplate("Example Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "+1234567890",
                customFields,
                templateId,
                new HashSet<>(List.of("audience1", "audience2"))
        );
        assertNotNullNorEmpty(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Example Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "+1234567890",
                customFields,
                templateId,
                new HashSet<>(List.of("audience1", "audience2"))
        );
        assertNotNullNorEmpty(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 1);
        assertEquals(versionNumbers.get(0), Integer.valueOf(1));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 2);
        assertEquals(versionNumbers.get(1), Integer.valueOf(2));

        Main.apiUpdateField(releaseId, "customField", "Updated Custom Value");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 3);
        assertEquals(versionNumbers.get(2), Integer.valueOf(3));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "+1234567890",
                customFields,
                templateId,
                new HashSet<>(List.of("audience1", "audience2"))
        );
        assertNotNullNorEmpty(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Example Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "+1234567890",
                customFields,
                templateId,
                new HashSet<>(List.of("audience1", "audience2"))
        );
        assertNotNullNorEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Example Headline - Example Body - Contact: +1234567890 - CustomField: Custom Value");
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("customField", "Custom Value 1");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "+1234567890",
                customFields1,
                templateId,
                new HashSet<>(List.of("audience1", "audience2"))
        );
        assertNotNullNorEmpty(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("customField", "Custom Value 2");

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "+0987654321",
                customFields2,
                templateId,
                new HashSet<>(List.of("audience2", "audience3"))
        );
        assertNotNullNorEmpty(releaseId2);

        Set<String> searchTagsOr = new HashSet<>(List.of("audience1"));
        List<String> orResults = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(orResults.size() >= 1 && orResults.contains(releaseId1));

        Set<String> searchTagsAnd = new HashSet<>(List.of("audience2", "audience3"));
        List<String> andResults = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(andResults.size() == 1 && andResults.contains(releaseId2));
    }

    private void assertNotNullNorEmpty(String value) {
        assertNotNullNorEmpty(value, "Value cannot be null or empty");
    }

    private void assertNotNullNorEmpty(String value, String message) {
        if (value == null || value.isEmpty()) {
            throw new AssertionError(message);
        }
    }
}