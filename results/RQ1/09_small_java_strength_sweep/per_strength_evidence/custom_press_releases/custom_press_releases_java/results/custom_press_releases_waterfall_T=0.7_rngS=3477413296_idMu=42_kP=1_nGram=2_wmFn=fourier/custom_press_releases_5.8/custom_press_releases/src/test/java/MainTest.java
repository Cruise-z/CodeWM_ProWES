import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields for release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags for release
        Set<String> tags = new HashSet<>();
        tags.add("Test");
        tags.add("Example");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields, templateId, tags);

        // Verify release creation
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields for release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        // Define tags for release
        Set<String> tags = new HashSet<>();
        tags.add("Test");
        tags.add("Example");

        // Create a release
        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the test release.", "contact@example.com", customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "CustomValue");

        // Submit the release
        Main.apiSubmit(releaseId);

        // Publish the release
        Main.apiPublish(releaseId);

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial snapshot + 3 updates

        // Verify lifecycle state
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update published release (should throw)
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
    }

    @Test
    public void testAudienceTagSearch() {
        // Create template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a test template.");

        // Define custom fields for first release
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        // Define tags for first release
        Set<String> tags1 = new HashSet<>();
        tags1.add("Test");
        tags1.add("Example");

        // Create first release
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is the body of the test release 1.", "contact1@example.com", customFields1, templateId, tags1);

        // Define custom fields for second release
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        // Define tags for second release
        Set<String> tags2 = new HashSet<>();
        tags2.add("Test");
        tags2.add("Sample");

        // Create second release
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is the body of the test release 2.", "contact2@example.com", customFields2, templateId, tags2);

        // Search by tags (AND semantics)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId1, matchingReleasesAnd.get(0));

        // Search by tags (OR semantics)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
    }
}