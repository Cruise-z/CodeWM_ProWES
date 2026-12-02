import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "Extra information here.");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("important");

        String releaseId = Main.apiCreateRelease(
            "Test Headline",
            "This is the body of the release.",
            "contact@example.com",
            customFields,
            templateId,
            tags
        );

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nThis is the body of the release.\nContact: contact@example.com", renderedText);

        // Verify unknown placeholders remain unchanged
        renderedText = Main.apiRenderPlainText(releaseId);
        assertNotEquals("Test Headline\nThis is the body of the release.\nContact: {unknownContact}", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease(
            "Initial Headline",
            "Initial body of the release.",
            "contact@example.com",
            customFields,
            templateId,
            tags
        );

        // Update fields and verify snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "body", "Updated body of the release.");
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update a released press release", exception.getMessage());

        // Verify invalid transitions throw
        Exception stateTransitionException = assertThrows(IllegalStateException.class, () -> {
            Main.transitionState(releaseId, Main.State.DRAFT, Main.State.REVIEW);
        });
        assertEquals("Invalid state transition", stateTransitionException.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("announcement");
        tags1.add("important");

        String releaseId1 = Main.apiCreateRelease(
            "Headline 1",
            "Body 1 of the release.",
            "contact1@example.com",
            customFields1,
            templateId,
            tags1
        );

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("update");

        String releaseId2 = Main.apiCreateRelease(
            "Headline 2",
            "Body 2 of the release.",
            "contact2@example.com",
            customFields2,
            templateId,
            tags2
        );

        // Test OR search (matchAny)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));

        // Test AND search (matchAll)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId1, matchingReleasesAnd.get(0));
    }
}