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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "customValue1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);

        // Update a field and re-render
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Test Body\nContact: Test Contact", renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateId2 = Main.apiCreateTemplate("Template with Unknown Placeholder", "Unknown: ${unknown}");
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields, templateId2, new HashSet<>());
        String renderedText2 = Main.apiRenderPlainText(releaseId2);
        assertEquals("Unknown: ${unknown}", renderedText2);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "customValue1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Invalid lifecycle transitions should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "customValue1");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields, templateId, tags3);

        // Search with matchAll=false (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with matchAll=true (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId2));

        // Search with no matches
        List<String> resultsNone = Main.apiSearchByAudience(new HashSet<>(List.of("tag4")), false);
        assertEquals(0, resultsNone.size());

        // Search with multiple tags
        List<String> resultsMultipleTags = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), false);
        assertEquals(2, resultsMultipleTags.size());
        assertTrue(resultsMultipleTags.contains(releaseId1));
        assertTrue(resultsMultipleTags.contains(releaseId2));

        // Search with all tags present
        resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));
    }
}