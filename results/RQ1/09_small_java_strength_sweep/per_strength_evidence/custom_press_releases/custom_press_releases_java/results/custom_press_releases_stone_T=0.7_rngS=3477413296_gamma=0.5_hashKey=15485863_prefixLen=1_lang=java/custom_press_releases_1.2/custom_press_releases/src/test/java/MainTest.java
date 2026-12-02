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
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertEquals("template-0", templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "World");

        Set<String> tags = new HashSet<>();
        tags.add("global");
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease("Welcome!", "Join us today!", "info@example.com", customFields, templateId, tags);
        assertEquals("release-0", releaseId);
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertEquals("template-0", templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "World");

        Set<String> tags = new HashSet<>();
        tags.add("global");
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease("Welcome!", "Join us today!", "info@example.com", customFields, templateId, tags);
        assertEquals("release-0", releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome!, Join us today! Contact us at info@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertEquals("template-0", templateId);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Welcome!", "Join us today!", "info@example.com", customFields, templateId, tags);
        assertEquals("release-0", releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertEquals("template-0", templateId);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Welcome!", "Join us today!", "info@example.com", customFields, templateId, tags);
        assertEquals("release-0", releaseId);

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertTrue(versions.contains(1));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertTrue(versions.contains(2));

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
        assertTrue(versions.contains(3));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body} Contact us at ${contact}");
        assertEquals("template-0", templateId);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("global");
        tags1.add("announcement");

        String releaseId1 = Main.apiCreateRelease("Welcome!", "Join us today!", "info@example.com", customFields, templateId, tags1);
        assertEquals("release-0", releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("global");
        tags2.add("local");

        String releaseId2 = Main.apiCreateRelease("Local Event", "Come join our local event!", "info@example.com", customFields, templateId, tags2);
        assertEquals("release-1", releaseId2);

        List<String> results = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, results.size());
        assertTrue(results.contains(releaseId1));

        results = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, results.size());
        assertTrue(results.contains(releaseId1));
        assertTrue(results.contains(releaseId2));
    }
}