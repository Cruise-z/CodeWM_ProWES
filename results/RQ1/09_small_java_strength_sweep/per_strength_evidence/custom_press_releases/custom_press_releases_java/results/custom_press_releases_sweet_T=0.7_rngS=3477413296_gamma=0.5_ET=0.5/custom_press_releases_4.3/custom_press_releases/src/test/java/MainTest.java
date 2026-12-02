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
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}. Contact us at ${contact}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "john.doe@example.com", customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is Test Headline. Contact us at john.doe@example.com.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${unknown}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "john.doe@example.com", customFields, templateIdWithUnknown, tags);
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Hello ${unknown}", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial body of the test release.", "john.doe@example.com", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body of the test release.");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Ensure updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Release can only be modified in DRAFT or REVIEW state", exception.getMessage());

        // Ensure invalid transitions throw
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another body of the test release.", "john.doe@example.com", customFields, templateId, tags);
        Main.apiPublish(releaseId2); // This should throw as the state is not REVIEW
        assertEquals(Main.apiGetState(releaseId2), "DRAFT");
        Main.apiSubmit(releaseId2);
        assertEquals(Main.apiGetState(releaseId2), "REVIEW");
        Main.apiPublish(releaseId2);
        assertEquals(Main.apiGetState(releaseId2), "PUBLISHED");
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is ${headline}.");
        
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "First test release.", "john.doe@example.com", customFields, templateId, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Second test release.", "john.doe@example.com", customFields, templateId, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("event");
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Third test release.", "john.doe@example.com", customFields, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("news");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(List.of(releaseId1, releaseId2), matchingReleasesOr);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("news");
        searchTags2.add("update");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(List.of(releaseId1), matchingReleasesAnd);
    }
}