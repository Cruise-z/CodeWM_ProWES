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
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("tag1", "tag2"));
        
        // Render the plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, this is your Test Body.", renderedText);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is your {body}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Test Headline", "Initial Body", "test@example.com", customFields, templateId, Set.of("tag1", "tag2"));
        
        // Update the body and verify version snapshotting
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and verify lifecycle transition
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish and verify lifecycle transition
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");
        
        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", "Another Update"));
        
        // Verify invalid transition throws exception
        String newReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "test@example.com", customFields, templateId, Set.of("tag3"));
        Main.apiPublish(newReleaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(newReleaseId));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content for template 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content for template 2");
        
        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "test@example.com", customFields, templateId1, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "test@example.com", customFields, templateId2, Set.of("tag2", "tag3"));

        // Search with OR semantics (match any of the tags)
        List<String> resultsOR = Main.apiSearchByAudience(new HashSet<>(List.of("tag1")), false);
        assertEquals(Set.of(releaseId1), new HashSet<>(resultsOR));

        // Search with OR semantics (match any of the tags)
        List<String> resultsOR2 = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertEquals(Set.of(releaseId1, releaseId2), new HashSet<>(resultsOR2));

        // Search with AND semantics (match all of the tags)
        List<String> resultsAND = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertEquals(Set.of(releaseId1), new HashSet<>(resultsAND));

        // Search with AND semantics (match all of the tags)
        List<String> resultsAND2 = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        assertEquals(Set.of(releaseId2), new HashSet<>(resultsAND2));

        // Search with no matches
        List<String> resultsNone = Main.apiSearchByAudience(new HashSet<>(List.of("tag4")), false);
        assertEquals(Set.of(), new HashSet<>(resultsNone));
    }
}