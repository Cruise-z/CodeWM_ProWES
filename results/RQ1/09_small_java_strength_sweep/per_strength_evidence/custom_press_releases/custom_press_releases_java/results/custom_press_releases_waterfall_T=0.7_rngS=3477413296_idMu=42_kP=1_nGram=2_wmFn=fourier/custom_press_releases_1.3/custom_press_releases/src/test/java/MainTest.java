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
    public void testCreateAndRenderTemplate() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a ${adjective} release.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("adjective", "great");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the plain text of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! This is a great release.", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");

        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update in state PUBLISHED", exception.getMessage());

        // Attempt to publish from DRAFT state should fail
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", new HashMap<>(), templateId, new HashSet<>());
        Main.apiPublish(anotherReleaseId); // This should fail because it's not in REVIEW state
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        assertEquals("Cannot publish from state DRAFT", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, World!");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", new HashMap<>(), templateId, tags3);

        // Search with matchAll = false (OR semantics)
        List<String> searchResultOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag3")), false);
        assertTrue(searchResultOr.contains(releaseId1));
        assertTrue(searchResultOr.contains(releaseId2));
        assertTrue(searchResultOr.contains(releaseId3));

        // Search with matchAll = true (AND semantics)
        List<String> searchResultAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertTrue(searchResultAnd.contains(releaseId1));
        assertFalse(searchResultAnd.contains(releaseId2));
        assertFalse(searchResultAnd.contains(releaseId3));
    }
}