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
        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}} - {{body}} - Contact: {{contact}}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Announcement");

        String releaseId = Main.apiCreateRelease(
                "New Product Launch",
                "Our new product is launching soon!",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullOrEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("New Product Launch - Our new product is launching soon! - Contact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}} - {{body}} - Contact: {{contact}}");

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Announcement");

        String releaseId = Main.apiCreateRelease(
                "New Product Launch",
                "Our new product is launching soon!",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioning() {
        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}} - {{body}} - Contact: {{contact}}");

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Announcement");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}} - {{body}} - Contact: {{contact}}");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("Tech");
        tags1.add("Announcement");

        String releaseId1 = Main.apiCreateRelease(
                "Product Launch",
                "Launching our new tech product!",
                "contact@example.com",
                customFields1,
                templateId,
                tags1
        );

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("Event");
        tags2.add("Announcement");

        String releaseId2 = Main.apiCreateRelease(
                "Annual Conference",
                "Join us at the annual conference!",
                "contact@example.com",
                customFields2,
                templateId,
                tags2
        );

        List<String> resultsOR = Main.apiSearchByAudience(Set.of("Tech"), false);
        assertTrue(resultsOR.contains(releaseId1));
        assertTrue(resultsOR.contains(releaseId2));

        List<String> resultsAND = Main.apiSearchByAudience(Set.of("Tech", "Announcement"), true);
        assertEquals(List.of(releaseId1), resultsAND);
    }

    private void assertNotNullOrEmpty(String value) {
        assertNotNull(value);
        assertTrue(!value.isEmpty());
    }

    private void assertNotNull(Object value) {
        if (value == null) {
            throw new AssertionError("Expected object to be not null");
        }
    }
}