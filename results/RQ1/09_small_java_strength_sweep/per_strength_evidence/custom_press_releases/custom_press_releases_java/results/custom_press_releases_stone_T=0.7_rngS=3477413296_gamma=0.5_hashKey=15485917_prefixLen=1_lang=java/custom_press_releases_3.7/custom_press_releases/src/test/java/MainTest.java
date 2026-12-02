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
        String templateId = Main.apiCreateTemplate("Test Template", "%HEADLINE% - %BODY% - %CONTACT% - %CUSTOM_FIELD%");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("CUSTOM_FIELD", "Custom Value");

        String headline = "Sample Headline";
        String body = "Sample Body";
        String contact = "Sample Contact";
        Set<String> tags = new HashSet<>(Arrays.asList("tag1", "tag2"));

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String expectedText = "Sample Headline - Sample Body - Sample Contact - Custom Value";
        String actualText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedText, actualText);

        // Search by audience with AND semantics
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertTrue(searchResultsAnd.contains(releaseId));
        assertEquals(1, searchResultsAnd.size());

        // Search by audience with OR semantics
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "nonexistent")), false);
        assertTrue(searchResultsOr.contains(releaseId));
        assertEquals(1, searchResultsOr.size());

        // Search with non-matching tags
        List<String> searchResultsNonMatching = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("nonexistent")), true);
        assertTrue(searchResultsNonMatching.isEmpty());
    }

    @Test
    public void testVersioningAndLifecycle() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Versioning Test Template", "%HEADLINE%");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();

        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Set<String> tags = new HashSet<>(Arrays.asList("testTag"));

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial version
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(1, versions.get(0));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check versions after updates
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size()); // Including snapshot before and after each update
        assertTrue(versions.contains(1)); // Initial version
        assertTrue(versions.contains(2));
        assertTrue(versions.contains(3));

        // Check initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });

        // Verify invalid transitions
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
    }

    @Test
    public void testValidationRules() {
        Map<String, String> customFields = new HashMap<>();

        // Validate valid input
        assertDoesNotThrow(() -> {
            Main.apiCreateRelease(
                "Valid Headline", 
                "Valid Body", 
                "Valid Contact", 
                customFields, 
                Main.apiCreateTemplate("Valid Template", ""), 
                new HashSet<>(Arrays.asList("tag"))
            );
        });

        // Validate invalid inputs
        assertThrowsExactly(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease(
                null, 
                "Invalid Input", 
                "Invalid Input", 
                customFields, 
                Main.apiCreateTemplate("Valid Template", ""), 
                new HashSet<>(Arrays.asList("tag"))
            );
        });

        assertThrowsExactly(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease(
                "", 
                "Invalid Input", 
                "Invalid Input", 
                customFields, 
                Main.apiCreateTemplate("Valid Template", ""), 
                new HashSet<>(Arrays.asList("tag"))
            );
        });

        assertThrowsExactly(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease(
                "Invalid Input", 
                null, 
                "Invalid Input", 
                customFields, 
                Main.apiCreateTemplate("Valid Template", ""), 
                new HashSet<>(Arrays.asList("tag"))
            );
        });

        assertThrowsExactly(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease(
                "Invalid Input", 
                "", 
                "Invalid Input", 
                customFields, 
                Main.apiCreateTemplate("Valid Template", ""), 
                new HashSet<>(Arrays.asList("tag"))
            );
        });

        assertThrowsExactly(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease(
                "Invalid Input", 
                "Invalid Input", 
                null, 
                customFields, 
                Main.apiCreateTemplate("Valid Template", ""), 
                new HashSet<>(Arrays.asList("tag"))
            );
        });

        assertThrowsExactly(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease(
                "Invalid Input", 
                "Invalid Input", 
                "", 
                customFields, 
                Main.apiCreateTemplate("Valid Template", ""), 
                new HashSet<>(Arrays.asList("tag"))
            );
        });
    }
}