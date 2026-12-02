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
        // Initialize store before each test to ensure a clean environment
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("exampleField", "exampleValue");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("tag1", "tag2"));
        
        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, this is Test Body.", renderedText);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("exampleField", "exampleValue");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "test@example.com", customFields, templateId, Set.of("tag1", "tag2"));
        
        // Validate initial state
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));
        
        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version count
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));
        
        // Publish
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Ensure no updates are possible after publish
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline After Publish"));
        
        // Ensure invalid lifecycle transition throws exception
        Main.apiCreateRelease("Another Headline", "Another Body", "test@example.com", customFields, templateId, Set.of("tag1", "tag2"));
        String newReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "test@example.com", customFields, templateId, Set.of("tag1", "tag2"));
        Main.apiPublish(newReleaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(newReleaseId));  // Trying to publish already published release
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}.");
        
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "test@example.com", customFields, templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "test@example.com", customFields, templateId, Set.of("tag1"));
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "test@example.com", customFields, templateId, Set.of("tag3"));

        // Search with OR semantic (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1")), false);
        assertEquals(2, matchingReleasesOr.size());

        // Search with AND semantic (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), true);
        assertEquals(1, matchingReleasesAnd.size());

        // Ensure deterministic ordering by checking ids
        assertEquals(releaseId1, matchingReleasesAnd.get(0));
    }
}