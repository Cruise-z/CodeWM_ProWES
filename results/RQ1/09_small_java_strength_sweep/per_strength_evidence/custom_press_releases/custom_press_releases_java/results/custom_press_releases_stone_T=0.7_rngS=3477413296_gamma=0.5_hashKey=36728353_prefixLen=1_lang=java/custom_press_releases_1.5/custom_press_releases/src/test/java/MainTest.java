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
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Finance");

        String releaseId = Main.apiCreateRelease("Tech News", "Latest updates in technology.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Location: {{location}}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Finance");

        String releaseId = Main.apiCreateRelease("Tech News", "Latest updates in technology.", "contact@example.com", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Tech News, Body: Latest updates in technology., Contact: contact@example.com, Location: New York", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        String releaseId = Main.apiCreateRelease("Tech News", "Initial version.", "contact@example.com", new HashMap<>(), templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testVersioningBehavior() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        String releaseId = Main.apiCreateRelease("Tech News", "Initial version.", "contact@example.com", new HashMap<>(), templateId, tags);
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "body", "Updated version.");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        Set<String> tags1 = new HashSet<>();
        tags1.add("Tech");
        tags1.add("Finance");

        Set<String> tags2 = new HashSet<>();
        tags2.add("Tech");

        Set<String> tags3 = new HashSet<>();
        tags3.add("Health");

        Main.apiCreateRelease("Tech Finance News", "Tech and finance updates.", "contact@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Tech News", "Tech updates.", "contact@example.com", new HashMap<>(), templateId, tags2);
        Main.apiCreateRelease("Health News", "Health updates.", "contact@example.com", new HashMap<>(), templateId, tags3);

        List<String> results = Main.apiSearchByAudience(tags2, true);
        assertTrue(results.contains(releaseId2));
        assertEquals(1, results.size());

        Set<String> searchTags = new HashSet<>();
        searchTags.add("Tech");
        searchTags.add("Finance");

        results = Main.apiSearchByAudience(searchTags, false);
        assertTrue(results.size() >= 2);

        results = Main.apiSearchByAudience(searchTags, true);
        assertTrue(results.size() == 1);
    }

    private void assertNotNull(String id) {
        assertTrue(id != null && !id.isEmpty());
    }
}