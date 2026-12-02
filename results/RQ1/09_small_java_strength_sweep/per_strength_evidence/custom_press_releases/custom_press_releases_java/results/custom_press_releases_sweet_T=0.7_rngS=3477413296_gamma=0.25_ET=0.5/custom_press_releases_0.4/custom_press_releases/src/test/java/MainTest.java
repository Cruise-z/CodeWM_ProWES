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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body - Contact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Submit and publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "contact@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        tags2.add("event");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "contact@example.com", customFields, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId2));
    }

    @Test
    public void testInvalidStateTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Submit
        Main.apiSubmit(releaseId);

        // Try to update in REVIEW state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        // Publish
        Main.apiPublish(releaseId);

        // Try to submit in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Try to publish again in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }
}