import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRenderPlainText() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {{{$name}}}!");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, new HashSet<>(Arrays.asList("tag1")));

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice!", renderedText);

        // Unknown placeholders should remain unchanged
        String templateIdWithUnknown = Main.apiCreateTemplate("Test Template Unknown", "Hello, {{{$unknown}}}!");
        String releaseIdWithUnknown = Main.apiCreateRelease("Test Headline Unknown", "This is a test body unknown.", "contact@example.com", new HashMap<>(), templateIdWithUnknown, new HashSet<>(Arrays.asList("tag2")));
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Hello, ${$unknown}!", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Lifecycle Template", "Lifecycle Test");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@contact.com", customFields, templateId, new HashSet<>(Arrays.asList("lifecycle")));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@contact.com");

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial, Updated, Updated again
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
    }

    @Test
    public void testAudienceTagSearch() {
        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, Main.apiCreateTemplate("Template 1", "Text 1"), new HashSet<>(Arrays.asList("tag1", "tag2")));

        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, Main.apiCreateTemplate("Template 2", "Text 2"), new HashSet<>(Arrays.asList("tag2")));

        Map<String, String> customFields3 = new HashMap<>();
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields3, Main.apiCreateTemplate("Template 3", "Text 3"), new HashSet<>(Arrays.asList("tag3")));

        // Search with matchAll = false (OR)
        List<String> searchResultOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag2")), false);
        assertEquals(2, searchResultOr.size());
        assertTrue(searchResultOr.contains(releaseId1));
        assertTrue(searchResultOr.contains(releaseId2));

        // Search with matchAll = true (AND)
        List<String> searchResultAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertEquals(1, searchResultAnd.size());
        assertTrue(searchResultAnd.contains(releaseId1));
    }
}