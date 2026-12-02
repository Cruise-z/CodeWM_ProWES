import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is your ${headline}. Contact us at ${contact} for more info.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        String releaseId = Main.apiCreateRelease(
                "Important Update",
                "Here is the body of the release.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your Important Update. Contact us at contact@example.com for more info.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${unknown}, this is your ${headline}.";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template With Unknown", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease(
                "Important Update",
                "Here is the body of the release.",
                "contact@example.com",
                new HashMap<>(),
                templateIdWithUnknown,
                new HashSet<>()
        );
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Hello ${unknown}, this is your Important Update.", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("news");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Body of the release.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Attempt to submit a non-draft release
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish a non-review release
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}.");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact@example.com",
                customFields1,
                templateId,
                tags1
        );

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact@example.com",
                customFields2,
                templateId,
                tags2
        );

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("event");
        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact@example.com",
                customFields3,
                templateId,
                tags3
        );

        // Search with OR semantics (matchAll = false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("news");
        searchTagsOr.add("event");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
        assertTrue(resultsOr.contains(releaseId3));

        // Search with AND semantics (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("news");
        searchTagsAnd.add("update");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));

        // Search with no matches
        Set<String> searchTagsNoMatch = new HashSet<>();
        searchTagsNoMatch.add("nonexistent");
        List<String> resultsNoMatch = Main.apiSearchByAudience(searchTagsNoMatch, true);
        assertEquals(0, resultsNoMatch.size());
    }
}