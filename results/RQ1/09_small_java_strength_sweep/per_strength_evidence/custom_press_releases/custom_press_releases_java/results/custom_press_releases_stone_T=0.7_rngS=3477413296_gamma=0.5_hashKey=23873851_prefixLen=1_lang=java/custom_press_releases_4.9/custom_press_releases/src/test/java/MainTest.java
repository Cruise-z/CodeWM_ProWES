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
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease_RenderPlainText() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - Contact us at ${contact}";
        
        Map<String, String> customFields = new HashMap<>();
        String headline = "Important Announcement";
        String body = "This is a body of an announcement";
        String contact = "contact@example.com";
        
        Set<String> audienceTags = new HashSet<>(List.of("announcements", "important"));
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Act
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, audienceTags);
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Assert
        assertNotNull(releaseId, "Release ID must not be null after creation");
        assertEquals(headline + " - " + body + " - Contact us at " + contact, renderedText, "Rendered text does not match expected text");

        // Update and re-render
        Main.apiUpdateField(releaseId, "body", body + ". Please check it soon!");
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        String updatedBody = body + ". Please check it soon!";
        assertEquals(headline + " - " + updatedBody + " - Contact us at " + contact, updatedRenderedText, "Updated rendered text does not match expected text");

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertNotNull(versionNumbers, "Version numbers must not be null after creation");
        assertEquals(2, versionNumbers.size(), "There should be two versions in history: 1 and 2.");
    }

    @Test
    public void testReleaseLifecycle() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - Contact us at ${contact}";
        
        Map<String, String> customFields = new HashMap<>();
        String headline = "Important Announcement";
        String body = "This is a body of an announcement";
        String contact = "contact@example.com";
        
        Set<String> audienceTags = new HashSet<>(List.of("announcements", "important"));
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Act & Assert
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, audienceTags);
        String state = Main.apiGetState(releaseId);
        assertNotNull(releaseId, "Release ID must not be null after creation");
        assertEquals(State.DRAFT.name(), state, "Initial release state is expected to be Draft.");

        // Try to publish from draft state
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId), "Cannot publish from draft directly.");

        // Change state from draft to review
        Main.apiSubmit(releaseId);
        state = Main.apiGetState(releaseId);
        assertNotNull(state, "Release ID must not be null after creation");
        assertEquals(State.REVIEW.name(), state, "Release is expected to transition into Review state upon submit.");

        // Change state from review to published
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertNotNull(state, "Release ID must not be null after creation");
        assertEquals(State.PUBLISHED.name(), state, "Release is expected to transition into Published state upon publish.");

        // Try to modify in published
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", body + ". Please check it soon!"),
                       "Cannot modify published content.");
    }

    @Test
    public void testSearchByAudienceTags() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - Contact us at ${contact}";
        
        Map<String, String> customFields = new HashMap<>();

        String headline1 = "Important Announcement";
        String body1 = "This is a body of an announcement";
        String contact1 = "contact@example.com";
        
        String headline2 = "Event Reminder";
        String body2 = "This is a reminder for the event.";
        String contact2 = "event@example.com";

        Set<String> audienceTags1 = new HashSet<>(List.of("announcements", "important"));
        Set<String> audienceTags2 = new HashSet<>(List.of("reminders", "event", "important"));

        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields, templateId, audienceTags1);
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields, templateId, audienceTags2);

        // Act & Assert
        List<String> matchedReleases = Main.apiSearchByAudience(new HashSet<>(List.of("announcements", "important")), false);
        assertNotNull(matchedReleases, "Search result should never return null.");
        assertEquals(2, matchedReleases.size(),
                "Both releases must match when matching with 'false', indicating OR logic.");
        
        List<String> matchedReleasesAND = Main.apiSearchByAudience(new HashSet<>(List.of("announcements", "important")), true);
        assertNotNull(matchedReleasesAND, "Search result should never return null.");
        assertEquals(2, matchedReleasesAND.size(),
                "Both releases must match when matching with 'true' because both have announcements and important.");

        List<String> matchedReleasesPartial = Main.apiSearchByAudience(new HashSet<>(List.of("reminders", "important")), true);
        assertNotNull(matchedReleasesPartial, "Search result should never return null.");
        assertEquals(1, matchedReleasesPartial.size(),
                "One release must match when matching with 'true'. Only the event reminder has both.");
    }
}