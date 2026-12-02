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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Additional Information");

        Set<String> tags = new HashSet<>(Arrays.asList("audienceA", "audienceB"));
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Render the plain text
        String expectedText = "Test Headline\nTest Body\nContact: test@example.com\nExtra: Additional Information";
        assertEquals(expectedText, Main.apiRenderPlainText(releaseId));

        // Search by tags
        List<String> searchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA")), false);
        assertTrue(searchResults.contains(releaseId));

        searchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertTrue(searchResults.contains(releaseId));
    }

    @Test
    public void testVersioningAndLifecycle() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = Collections.emptyMap();
        Set<String> tags = Collections.emptySet();
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Verify initial version
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(1, versions.get(0).intValue());

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify new version
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(1, versions.get(0).intValue());
        assertEquals(2, versions.get(1).intValue());

        // Transition through lifecycle states
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), State.REVIEW.toString());

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), State.PUBLISHED.toString());

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });

        // Verify invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish("nonexistentId");
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);  // Already published
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);  // Cannot move back from PUBLISHED
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Still Fail");  // Updates rejected
        });
    }

    @Test
    public void testValidationRules() {
        // Validate fields
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease("", "Test Body", "test@example.com", Collections.emptyMap(), "TP1", Collections.emptySet());
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease("Test Headline", "", "test@example.com", Collections.emptyMap(), "TP1", Collections.emptySet());
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease("Test Headline", "Test Body", "", Collections.emptyMap(), "TP1", Collections.emptySet());
        });

        // Validate update fields
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = Collections.emptyMap();
        Set<String> tags = Collections.emptySet();
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "contact", "");
        });
    }
}