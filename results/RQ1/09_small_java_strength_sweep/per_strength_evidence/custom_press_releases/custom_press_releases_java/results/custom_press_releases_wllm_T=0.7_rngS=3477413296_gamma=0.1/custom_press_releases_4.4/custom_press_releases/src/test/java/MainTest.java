
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testFullLifecycleWithRenderingAndTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Hello ${headline}, this is a message from ${contact}: ${body}.");

        // Create a release based on the template
        String headline = "Urgent Update";
        String body = "Our service will experience downtime this weekend.";
        String contact = "support@example.com";

        Map<String, String> customFields = new HashMap<>();
        customFields.put("foo", "bar");

        Set<String> tags = new HashSet<>();
        tags.add("downtime");
        tags.add("maintenance");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Render plain text for the draft version
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedDraftText = "Hello Urgent Update, this is a message from support@example.com: Our service will experience downtime this weekend.";
        assertEquals(renderedText, expectedDraftText);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Urgent Update");
        Main.apiUpdateField(releaseId, "body", "Our service will experience downtime this weekend, starting Saturday.");
        Main.apiUpdateField(releaseId, "contact", "info@example.com");

        // Verify updated version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers, Arrays.asList(1, 2, 3));

        // Submit the release for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updated rendered text after publishing
        String renderedPublishedText = Main.apiRenderPlainText(releaseId);
        String expectedPublishedText = "Hello Updated Urgent Update, this is a message from info@example.com: Our service will experience downtime this weekend, starting Saturday.";
        assertEquals(renderedPublishedText, expectedPublishedText);

        // Verify search by audience tags with matchAll=false
        List<String> orSearchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("downtime")), false);
        assertTrue(orSearchResults.contains(releaseId));

        // Verify search by audience tags with matchAll=true
        List<String> andSearchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("downtime", "maintenance")), true);
        assertTrue(andSearchResults.contains(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Example Template", "Hello!");
        String releaseId = Main.apiCreateRelease("Headline", "Body", "Contact", new HashMap<>(), templateId, new HashSet<>());

        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify illegal transitions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Cannot submit already reviewed release
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot publish already published release
    }

    @Test
    public void testValidation() {
        // Verify creation failure due to invalid input
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(null, "Body", "Contact", new HashMap<>(), "T1", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Headline", null, "Contact", new HashMap<>(), "T1", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Headline", "Body", null, new HashMap<>(), "T1", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Headline", "Body", "invalid-email", new HashMap<>(), "T1", new HashSet<>()));

        // Verify update failure due to invalid input
        String templateId = Main.apiCreateTemplate("Example Template", "Hello!");
        String releaseId = Main.apiCreateRelease("Headline", "Body", "Contact", new HashMap<>(), templateId, new HashSet<>());
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", null));
    }
}