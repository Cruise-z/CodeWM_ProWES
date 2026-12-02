import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body Contact us at contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiGetVersionNumbers(releaseId), List.of(1, 2));

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals(Main.apiGetVersionNumbers(releaseId), List.of(1, 2, 3));

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        });
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("field1", "value1");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "contact@example.com", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field2", "value2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "contact@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(resultsAnd, List.of(releaseId1));

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertEquals(resultsOr, List.of(releaseId1, releaseId2));
    }
}