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

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        String expectedText = "Hello Test Headline, Test Body Contact us at test@example.com";
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testUpdateField() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        String expectedText = "Hello Updated Headline, Updated Body Contact us at test@example.com";
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });

        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        });
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");

        Map<String, String> customFields1 = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        tags2.add("tag2");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test@example.com", customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");

        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "test@example.com", customFields3, templateId, tags3);

        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1")), false);
        assertTrue(orResults.containsAll(Arrays.asList(releaseId1, releaseId2)));
        assertFalse(orResults.contains(releaseId3));

        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertTrue(andResults.contains(releaseId2));
        assertFalse(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId3));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test@example.com", customFields, templateId, tags);

        Main.apiUpdateField(releaseId, "headline", "Test Headline 2");
        Main.apiUpdateField(releaseId, "body", "Test Body 2");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 3);
        assertEquals(versions.get(0), Integer.valueOf(1));
        assertEquals(versions.get(1), Integer.valueOf(2));
        assertEquals(versions.get(2), Integer.valueOf(3));
    }
}