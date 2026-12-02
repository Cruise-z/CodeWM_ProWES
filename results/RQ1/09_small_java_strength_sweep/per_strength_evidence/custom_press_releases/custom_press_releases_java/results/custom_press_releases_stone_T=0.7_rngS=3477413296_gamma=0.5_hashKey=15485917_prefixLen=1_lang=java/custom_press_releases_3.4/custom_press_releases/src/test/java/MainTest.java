import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @AfterEach
    public void tearDown() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBasicFlowWithRenderingAndSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at: ${contact}");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );

        // Validate release creation
        assertNotNull(releaseId);

        // Render plain text
        String plainText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body Contact us at: test@example.com", plainText);

        // Search by audience tags
        List<String> searchResultsOr = Main.apiSearchByAudience(Collections.singleton("audienceA"), false);
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);

        // Validate search results
        assertFalse(searchResultsOr.isEmpty());
        assertFalse(searchResultsAnd.isEmpty());
        assertTrue(searchResultsOr.contains(releaseId));
        assertTrue(searchResultsAnd.contains(releaseId));
    }

    @Test
    public void testVersioningAndLifecyleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at: ${contact}");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );

        // Validate release creation
        assertNotNull(releaseId);

        // Get initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 3);
        assertEquals(versionNumbers.get(0), Integer.valueOf(0));
        assertEquals(versionNumbers.get(1), Integer.valueOf(1));
        assertEquals(versionNumbers.get(2), Integer.valueOf(2));

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });

        // Verify that invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish("nonexistentId");
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish("nonexistentId");
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Still Fail");
        });
    }
}