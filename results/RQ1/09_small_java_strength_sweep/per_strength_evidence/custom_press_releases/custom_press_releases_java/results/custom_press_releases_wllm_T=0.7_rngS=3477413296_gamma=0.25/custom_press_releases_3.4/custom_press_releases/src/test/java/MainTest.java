
import static org.junit.jupiter.api.Assertions.*;
import java.util.Collections;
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
        // Initialize store before each test to ensure a clean state
        Main.resetInMemoryStore();
    }

    @Test
    void testLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify cannot update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    void testVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());

        // Verify initial version snapshot
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update headline and verify a new snapshot is created
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and verify a new snapshot is created
        Main.apiSubmit(releaseId);
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Publish and verify a new snapshot is created
        Main.apiPublish(releaseId);
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);
    }

    @Test
    void testTagSearch() {
        // Create some templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template Name 1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        String templateId2 = Main.apiCreateTemplate("Template Name 2", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        String templateId3 = Main.apiCreateTemplate("Template Name 3", "Headline: {headline}\nBody: {body}\nContact: {contact}");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact@example.com", new HashMap<>(), templateId1, Set.of("tech", "news"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact@example.com", new HashMap<>(), templateId2, Set.of("sports"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact@example.com", new HashMap<>(), templateId3, Set.of("tech", "sports"));

        // Test OR search (default)
        List<String> matchedIdsOr = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        assertTrue(matchedIdsOr.containsAll(List.of(releaseId1, releaseId2, releaseId3)));

        // Test AND search
        List<String> matchedIdsAnd = Main.apiSearchByAudience(Set.of("tech", "sports"), true);
        assertEquals(List.of(releaseId3), matchedIdsAnd);
    }

    @Test
    void testRendering() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, new HashSet<>());

        // Verify initial rendering
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: contact@example.com", renderedText);

        // Update fields and verify updated rendering
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Updated Body\nContact: updated_contact@example.com", renderedText);

        // Add a custom field and verify updated rendering
        Main.apiUpdateField(releaseId, "custom_field", "custom_value");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Updated Body\nContact: updated_contact@example.com", renderedText); // No effect for non-placeholder fields
    }
}