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
    public void testTemplateAndReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Finance");

        String releaseId = Main.apiCreateRelease("Tech Update", "New technology updates released.", "support@example.com", customFields, templateId, tags);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(1));
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        String releaseId = Main.apiCreateRelease("Tech Update", "Initial release.", "support@example.com", customFields, templateId, tags);

        Main.apiUpdateField(releaseId, "headline", "Updated Tech Update");
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(2));

        Main.apiUpdateField(releaseId, "custom.location", "Los Angeles");
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(3));

        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
            Main.apiUpdateField(releaseId, "headline", "Final Update");
        });
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        String releaseId = Main.apiCreateRelease("Tech Update", "Initial release.", "support@example.com", customFields, templateId, tags);

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("Tech");
        tags1.add("Finance");
        Set<String> tags2 = new HashSet<>();
        tags2.add("Health");
        Set<String> tags3 = new HashSet<>();
        tags3.add("Tech");

        String releaseId1 = Main.apiCreateRelease("Tech Update", "Initial release.", "support@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Health Update", "Health improvements.", "health@example.com", customFields, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Another Tech Update", "More tech news.", "tech@example.com", customFields, templateId, tags3);

        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("Tech")), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId3));
        assertFalse(resultsOr.contains(releaseId2));

        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("Tech", "Finance")), true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId2));
        assertFalse(resultsAnd.contains(releaseId3));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nLocation: ${location}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        String releaseId = Main.apiCreateRelease("Tech Update", "Initial release.", "support@example.com", customFields, templateId, tags);

        String rendered = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Tech Update\nBody: Initial release.\nContact: support@example.com\nLocation: New York", rendered);
    }
}