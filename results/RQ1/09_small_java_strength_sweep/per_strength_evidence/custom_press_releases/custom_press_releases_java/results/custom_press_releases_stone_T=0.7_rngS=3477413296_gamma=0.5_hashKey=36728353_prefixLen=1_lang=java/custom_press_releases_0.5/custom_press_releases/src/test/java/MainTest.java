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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, {{headline}}: {{body}}. Contact: {{contact}}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "john@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, Test Headline: Test Body. Contact: john@example.com.", renderedText);

        // Verify placeholder substitution
        assertTrue(renderedText.contains("John Doe"));
        assertTrue(renderedText.contains("Test Headline"));
        assertTrue(renderedText.contains("Test Body"));
        assertTrue(renderedText.contains("john@example.com"));

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {{unknown}}!";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Headline", "Body", "Contact", new HashMap<>(), unknownTemplateId, new HashSet<>());
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Hello {{unknown}}!", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{headline}}: {{body}}. Contact: {{contact}}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "john@example.com", customFields, templateId, tags);

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify lifecycle transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publish and verify exception
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Verify invalid transitions throw exceptions
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Cannot submit from non-DRAFT state", exception.getMessage());

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot publish from non-REVIEW state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        Set<String> tags3 = new HashSet<>(List.of("tag4"));

        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Text");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Text");
        String templateId3 = Main.apiCreateTemplate("Template 3", "Template 3 Text");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", new HashMap<>(), templateId3, tags3);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("tag1", "tag2"));
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("tag2", "tag4"));
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
        assertTrue(resultsOr.contains(releaseId3));
    }
}