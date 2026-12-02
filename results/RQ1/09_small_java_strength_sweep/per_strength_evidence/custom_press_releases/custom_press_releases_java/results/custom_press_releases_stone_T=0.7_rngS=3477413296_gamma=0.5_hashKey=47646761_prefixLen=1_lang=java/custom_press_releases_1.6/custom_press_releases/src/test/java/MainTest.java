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

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        assertNotNull(templateId);
        assertNotNull(releaseId);

        assertEquals("Test Headline", Main.apiRenderPlainText(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Initially in DRAFT state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testVersionHistory() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Initial version
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(Integer.valueOf(1), versions.get(0));

        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(Integer.valueOf(2), versions.get(1));

        // Update body
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
        assertEquals(Integer.valueOf(3), versions.get(2));
    }

    @Test
    public void testSearchByAudience() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "{headline}\n{body}\nContact: {contact}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "{headline}\n{body}\nContact: {contact}");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("audience1");
        tags3.add("audience2");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields3, templateId2, tags3);

        // Search with OR condition
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("audience1");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, resultsOr.size());

        // Search with AND condition
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("audience1");
        searchTagsAnd.add("audience2");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId3, resultsAnd.get(0));
    }
}