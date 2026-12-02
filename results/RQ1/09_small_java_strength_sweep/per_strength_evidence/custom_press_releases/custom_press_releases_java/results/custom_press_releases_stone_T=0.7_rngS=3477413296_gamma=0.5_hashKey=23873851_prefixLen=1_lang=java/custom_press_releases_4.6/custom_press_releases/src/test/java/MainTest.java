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
        String templateText = "{headline} - {body} - Contact us at {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Important Announcement";
        String body = "This is an announcement body.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> audienceTags = new HashSet<>(List.of("finance", "general"));

        // Act
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, audienceTags);
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Assert
        assertNotNull(releaseId, "Release ID must not be null");
        assertNotNull(renderedText, "Rendered text must not be null");

        String expectedText = headline + " - " + body + " - Contact us at " + contact;
        assertEquals(expectedText, renderedText, "Rendered text does not match expected text");

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertNotNull(versionNumbers, "Version numbers must not be null");
        assertEquals(1, versionNumbers.size(), "There should be exactly one version created");
    }

    @Test
    public void testUpdateFields_CreateSnapshots_LifecycleTransitions() {
        // Arrange
        String templateName = "Test Update Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Initial Headline";
        String body = "Initial body.";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>(Map.of("extraInfo", "Extra Information"));
        Set<String> audienceTags = new HashSet<>(List.of("update-test"));

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, audienceTags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body.");
        Main.apiUpdateField(releaseId, "extraInfo", "Updated Extra Information");

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertNotNull(versionNumbers, "Version numbers must not be null");
        assertEquals(4, versionNumbers.size(), "There should be four versions created (including the original)");

        // Check state transitions
        String state = Main.apiGetState(releaseId);
        assertNotNull(state, "Release state must not be null");
        assertEquals(State.DRAFT.name(), state, "Initial release state is expected to be Draft");

        Main.apiSubmit(releaseId);
        state = Main.apiGetState(releaseId);
        assertNotNull(state, "Release state after submission must not be null");
        assertEquals(State.REVIEW.name(), state, "Release state after submission is expected to be Review");

        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertNotNull(state, "Release state after publishing must not be null");
        assertEquals(State.PUBLISHED.name(), state, "Release state after publishing is expected to be Published");
    }

    @Test
    public void testSearchByAudienceTags_AndOrSemantics() {
        // Arrange
        String templateName = "Test Search Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline1 = "Headline 1";
        String body1 = "This is a sample body for release 1.";
        String contact1 = "contact1@example.com";
        Map<String, String> customFields1 = new HashMap<>(Map.of("extraInfo", "Extra Information 1"));
        Set<String> audienceTags1 = new HashSet<>(List.of("finance", "general"));

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, audienceTags1);

        String headline2 = "Headline 2";
        String body2 = "This is a sample body for release 2.";
        String contact2 = "contact2@example.com";
        Map<String, String> customFields2 = new HashMap<>(Map.of("extraInfo", "Extra Information 2"));
        Set<String> audienceTags2 = new HashSet<>(List.of("technology", "finance"));

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, audienceTags2);

        // Act & Assert
        // Searching for either 'finance' or 'technology' (OR semantics)
        List<String> matchedReleases = Main.apiSearchByAudience(new HashSet<>(List.of("finance")), false);
        assertNotNull(matchedReleases, "Search result must not be null");
        assertTrue(matchedReleases.contains(releaseId1));
        assertTrue(matchedReleases.contains(releaseId2));
        assertEquals(2, matchedReleases.size());

        // Searching for both 'finance' and 'technology' (AND semantics)
        List<String> matchedReleases2 = Main.apiSearchByAudience(new HashSet<>(List.of("finance", "technology")), true);
        assertNotNull(matchedReleases2, "Search result must not be null");
        assertTrue(matchedReleases2.contains(releaseId2));
        assertEquals(1, matchedReleases2.size());

        // Searching for non-existing tag
        List<String> matchedReleases3 = Main.apiSearchByAudience(new HashSet<>(List.of("nonexistent")), false);
        assertNotNull(matchedReleases3, "Search result must not be null");
        assertTrue(matchedReleases3.isEmpty());

        // Searching for multiple non-existing tags
        List<String> matchedReleases4 = Main.apiSearchByAudience(new HashSet<>(List.of("nonexistent1", "nonexistent2")), false);
        assertNotNull(matchedReleases4, "Search result must not be null");
        assertTrue(matchedReleases4.isEmpty());
    }
}