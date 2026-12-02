
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("example");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "john.doe@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: john.doe@example.com", renderedText);

        // Update the headline and re-render
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Initial Body\nContact: john.doe@example.com", renderedText);

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));
    }

    @Test
    void testLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}");
        assertNotNull(templateId);
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "john.doe@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(releaseId);

        // Verify initial state
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Submit and verify state transition
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish and verify state transition
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify invalid transitions
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot publish from PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));  // Cannot submit from PUBLISHED
    }

    @Test
    void testAudienceTagSearch() {
        // Create some templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: {headline}");
        assertNotNull(templateId1);
        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: {headline}");
        assertNotNull(templateId2);

        // Release with tags "tech", "news"
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");
        String releaseId1 = Main.apiCreateRelease("Tech News", "Content for tech news", "tech.news@example.com", new HashMap<>(), templateId1, tags1);
        assertNotNull(releaseId1);

        // Release with tags "sports", "news"
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Sports Update", "Content for sports update", "sports.update@example.com", new HashMap<>(), templateId2, tags2);
        assertNotNull(releaseId2);

        // Release with tags "tech", "sports"
        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");
        tags3.add("sports");
        String releaseId3 = Main.apiCreateRelease("Tech and Sports", "Content for tech and sports", "tech.sports@example.com", new HashMap<>(), templateId1, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics (default)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(List.of("tech", "sports")), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), orResults);

        // Search with AND semantics (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(List.of("tech", "sports")), true);
        assertEquals(List.of(releaseId3), andResults);
    }
}