import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${name}, this is your press release.");
        
        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        String releaseId = Main.apiCreateRelease("Welcome", "Welcome to our new service!", "alice@example.com", customFields, templateId, Set.of("general"));

        // Render release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your press release.", renderedText);

        // Update field and re-render
        Main.apiUpdateField(releaseId, "body", "Welcome to our enhanced service!");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your enhanced service.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${name}, this is your press release.");
        
        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");
        String releaseId = Main.apiCreateRelease("Launch Event", "We are excited about the launch event!", "bob@example.com", customFields, templateId, Set.of("event", "launch"));

        // Initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update field
        Main.apiUpdateField(releaseId, "body", "We are thrilled about the upcoming launch event!");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Try to update field in REVIEW
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Another update"));
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size()); // No new version created

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update field in PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Yet another update"));

        // Try invalid transitions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Already in PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already in PUBLISHED
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${name}, this is your press release.");
        
        // Create release 1
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Charlie");
        String releaseId1 = Main.apiCreateRelease("Event Reminder", "Reminder for the launch event!", "charlie@example.com", customFields1, templateId, Set.of("reminder", "launch"));

        // Create release 2
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "David");
        String releaseId2 = Main.apiCreateRelease("Newsletter", "Our latest newsletter is here!", "david@example.com", customFields2, templateId, Set.of("newsletter", "general"));

        // Create release 3
        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Eve");
        String releaseId3 = Main.apiCreateRelease("Launch Announcement", "Announcement for the launch event!", "eve@example.com", customFields3, templateId, Set.of("announcement", "launch"));

        // Search OR (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("launch", "general"), false);
        assertEquals(3, matchingReleasesOr.size());

        // Search AND (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("launch", "general"), true);
        assertEquals(2, matchingReleasesAnd.size());

        // Check sorted order
        assertEquals(List.of(releaseId2, releaseId3), matchingReleasesAnd);
    }

    @Test
    public void testValidationRules() {
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${name}, this is your press release.");

        // Valid creation
        Map<String, String> validCustomFields = new HashMap<>();
        validCustomFields.put("name", "Frank");
        String validReleaseId = Main.apiCreateRelease("Valid Headline", "Valid body of the release.", "frank@example.com", validCustomFields, templateId, Set.of("valid"));
        assertNotNull(validReleaseId);

        // Invalid headline
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("This is way too long headline that exceeds the limit of hundred characters", "Valid body", "frank@example.com", validCustomFields, templateId, Set.of("invalid")));

        // Invalid body
        StringBuilder longBody = new StringBuilder("x".repeat(1001));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", longBody.toString(), "frank@example.com", validCustomFields, templateId, Set.of("invalid")));

        // Invalid contact
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid body", "invalid-email", validCustomFields, templateId, Set.of("invalid")));
    }

    private void assertNotNull(String validReleaseId) {
        if (validReleaseId == null) {
            throw new AssertionError("Release ID should not be null");
        }
    }
}