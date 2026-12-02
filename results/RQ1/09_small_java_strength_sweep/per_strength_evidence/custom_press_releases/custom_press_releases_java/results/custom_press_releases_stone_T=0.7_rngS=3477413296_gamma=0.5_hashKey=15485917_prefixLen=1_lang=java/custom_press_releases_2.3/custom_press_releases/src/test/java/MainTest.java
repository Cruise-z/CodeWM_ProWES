import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body Contact us at test@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });
        assertEquals("Cannot update fields for a PUBLISHED release", exception.getMessage());

        // Verify invalid transitions
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a release that is in REVIEW state", exception.getMessage());

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Cannot submit a release that is already in REVIEW or PUBLISHED state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields, "templateId1", tags1);
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields, "templateId2", tags2);
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields, "templateId3", tags3);

        // Search with OR (matchAll=false)
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag1")), false);
        assertEquals(2, searchResultsOr.size());
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));

        // Search with AND (matchAll=true)
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertEquals(1, searchResultsAnd.size());
        assertTrue(searchResultsAnd.contains(releaseId1));

        // Search with non-existent tag
        List<String> searchResultsNonExistent = Main.apiSearchByAudience(new HashSet<>(List.of("tag5")), false);
        assertEquals(0, searchResultsNonExistent.size());
    }
}