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
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Validate template creation
        assertNotNull(templateId);
        assertTrue(templateId.startsWith("template-"));

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraField", "Extra Value");
        Set<String> tags = new HashSet<>();
        tags.add("TestTag");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId);
        assertTrue(releaseId.startsWith("release-"));
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        // Create a template and a release
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "extraField", "Updated Extra Value");

        // Validate field updates
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertTrue(renderedText.contains("Updated Headline"));
        assertTrue(renderedText.contains("Updated Body"));
        assertTrue(renderedText.contains("Updated Contact"));
        assertTrue(renderedText.contains("Updated Extra Value"));

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());

        // Check state transitions
        String state = Main.apiGetState(releaseId);
        assertEquals(Main.State.DRAFT.toString(), state);

        Main.apiSubmit(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals(Main.State.REVIEW.toString(), state);

        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), state);

        // Attempt to update after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Failed Update");
        });
        assertEquals("Cannot update a published release", exception.getMessage());

        // Attempt to publish from draft directly
        Main.apiResetInMemoryStore();
        releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Release is not in REVIEW state", exception.getMessage());
    }

    @Test
    public void testSearchByAudience() {
        // Create templates and releases with different tags
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();

        // Release 1 with tags A, B
        Set<String> tags1 = new HashSet<>(List.of("TagA", "TagB"));
        String releaseId1 = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags1);

        // Release 2 with tags B, C
        Set<String> tags2 = new HashSet<>(List.of("TagB", "TagC"));
        String releaseId2 = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags2);

        // Search with OR logic (matchAll = false)
        List<String> resultOr = Main.apiSearchByAudience(new HashSet<>(List.of("TagA")), false);
        assertEquals(1, resultOr.size());
        assertTrue(resultOr.contains(releaseId1));

        // Search with OR logic (matchAll = false) for multiple tags
        List<String> resultOrMultiple = Main.apiSearchByAudience(new HashSet<>(List.of("TagB")), false);
        assertEquals(2, resultOrMultiple.size());
        assertTrue(resultOrMultiple.contains(releaseId1));
        assertTrue(resultOrMultiple.contains(releaseId2));

        // Search with AND logic (matchAll = true)
        List<String> resultAnd = Main.apiSearchByAudience(new HashSet<>(List.of("TagA", "TagB")), true);
        assertEquals(1, resultAnd.size());
        assertTrue(resultAnd.contains(releaseId1));

        // Search with AND logic (matchAll = true) for non-existing combination
        List<String> resultAndNonExisting = Main.apiSearchByAudience(new HashSet<>(List.of("TagA", "TagC")), true);
        assertEquals(0, resultAndNonExisting.size());
    }
}