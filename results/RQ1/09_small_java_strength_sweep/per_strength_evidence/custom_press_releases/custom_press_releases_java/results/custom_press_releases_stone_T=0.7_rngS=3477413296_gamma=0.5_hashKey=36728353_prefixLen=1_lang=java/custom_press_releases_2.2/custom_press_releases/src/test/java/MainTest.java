import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
    public void testCreateTemplateAndRenderPlainText() {
        // Create template
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Important Announcement");
        customFields.put("body", "This is the body of the announcement.");
        customFields.put("contact", "info@example.com");
        Set<String> tags = Set.of("announcement", "update");
        String releaseId = Main.apiCreateRelease(
                customFields.get("headline"),
                customFields.get("body"),
                customFields.get("contact"),
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Important Announcement\nBody: This is the body of the announcement.\nContact: info@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Initial Headline");
        customFields.put("body", "Initial Body");
        customFields.put("contact", "initial@example.com");
        Set<String> tags = Set.of("initial");
        String releaseId = Main.apiCreateRelease(
                customFields.get("headline"),
                customFields.get("body"),
                customFields.get("contact"),
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "Custom Value");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Transition states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates possible
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create releases with different tags
        Set<String> tags1 = Set.of("tagA", "tagB");
        Set<String> tags2 = Set.of("tagB", "tagC");
        Set<String> tags3 = Set.of("tagA", "tagC");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", Map.of(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", Map.of(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", Map.of(), templateId, tags3);

        // Search with matchAll = false (OR semantics)
        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tagA"), false);
        assertTrue(searchResultsOr.containsAll(List.of(releaseId1, releaseId3)));
        assertFalse(searchResultsOr.contains(releaseId2));

        searchResultsOr = Main.apiSearchByAudience(Set.of("tagB", "tagD"), false);
        assertTrue(searchResultsOr.containsAll(List.of(releaseId1, releaseId2)));
        assertFalse(searchResultsOr.contains(releaseId3));

        // Search with matchAll = true (AND semantics)
        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tagA", "tagB"), true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.containsAll(List.of(releaseId2, releaseId3)));

        searchResultsAnd = Main.apiSearchByAudience(Set.of("tagB", "tagC"), true);
        assertTrue(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.containsAll(List.of(releaseId1, releaseId3)));
    }
}