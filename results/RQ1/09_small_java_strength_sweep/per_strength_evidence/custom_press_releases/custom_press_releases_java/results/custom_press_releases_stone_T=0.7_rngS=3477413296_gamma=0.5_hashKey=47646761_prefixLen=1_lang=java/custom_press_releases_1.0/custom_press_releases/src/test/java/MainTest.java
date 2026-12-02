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
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("general");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the state of the release
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("general");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testRenderingPlainText() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("general");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        // Create a template and multiple releases
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("general");
        tags1.add("news");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "contact1@example.com", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("general");
        tags2.add("event");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "contact2@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with AND condition
        List<String> releasesWithAndCondition = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, releasesWithAndCondition.size());
        assertEquals(releaseId1, releasesWithAndCondition.get(0));

        // Search with OR condition
        List<String> releasesWithOrCondition = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, releasesWithOrCondition.size());
        assertTrue(releasesWithOrCondition.contains(releaseId1));
        assertTrue(releasesWithOrCondition.contains(releaseId2));
    }
}