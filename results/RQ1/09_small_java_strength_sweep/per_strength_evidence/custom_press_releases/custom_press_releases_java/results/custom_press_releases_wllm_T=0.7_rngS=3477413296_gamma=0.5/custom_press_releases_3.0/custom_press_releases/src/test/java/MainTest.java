import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Initialize the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is your {body}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "Some additional information.");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("audience1"));
        
        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, this is your Test Body.", renderedText);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is your {body}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "Some additional information.");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("audience1"));
        
        // Update the headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        
        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        
        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        // Attempt to update in PUBLISHED state (should throw exception)
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        
        // Attempt to submit from PUBLISHED state (should throw exception)
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    void testAudienceTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content for template 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content for template 2");
        
        Map<String, String> customFields = new HashMap<>();
        
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "test@example.com", customFields, templateId1, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "test@example.com", customFields, templateId2, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "test@example.com", customFields, templateId1, Set.of("tag3", "tag4"));

        // Search with OR (matchAll=false)
        List<String> resultsOR = Main.apiSearchByAudience(Set.of("tag2", "tag3"), false);
        assertEquals(Set.of(releaseId1, releaseId2, releaseId3), new HashSet<>(resultsOR));

        // Search with AND (matchAll=true)
        List<String> resultsAND = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(Set.of(releaseId2), new HashSet<>(resultsAND));
    }
}