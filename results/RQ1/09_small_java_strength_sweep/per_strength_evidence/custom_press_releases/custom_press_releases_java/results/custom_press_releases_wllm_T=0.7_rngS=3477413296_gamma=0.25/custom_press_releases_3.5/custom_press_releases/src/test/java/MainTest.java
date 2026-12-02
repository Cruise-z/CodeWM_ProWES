
import static org.junit.jupiter.api.Assertions.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.List;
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
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", Collections.emptyMap(), templateId, new HashSet<>());

        // Check initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updating in PUBLISHED state is not allowed
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        });
        assertEquals("Cannot update a released publication", exception.getMessage());
    }

    @Test
    void testInvalidLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", Collections.emptyMap(), templateId, new HashSet<>());

        // Check initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Publish directly from DRAFT to PUBLISHED should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Invalid transition from DRAFT to PUBLISHED", exception.getMessage());

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish from REVIEW
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Trying to submit a PUBLISHED state should fail
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Invalid transition from PUBLISHED to REVIEW", exception.getMessage());
    }

    @Test
    void testFieldUpdatesAndSnapshots() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", Collections.emptyMap(), templateId, new HashSet<>());

        // Check initial snapshot
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version snapshots
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));

        // Render plain text after updates
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Updated Body\nContact: contact@example.com", renderedText);
    }

    @Test
    void testTagSearchWithDifferentScopes() {
        // Create some templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template Name 1", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String templateId2 = Main.apiCreateTemplate("Template Name 2", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact@example.com", Collections.emptyMap(), templateId1, Set.of("tech", "java"));
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact@example.com", Collections.emptyMap(), templateId1, Set.of("java"));
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact@example.com", Collections.emptyMap(), templateId2, Set.of("tech"));

        // Search with matchAll=false (OR semantics)
        List<String> orResults = Main.apiSearchByAudience(Set.of("tech", "java"), false);
        assertTrue(orResults.size() >= 3 && orResults.containsAll(Set.of(releaseId1, releaseId2, releaseId3)));

        // Search with matchAll=true (AND semantics)
        List<String> andResults = Main.apiSearchByAudience(Set.of("tech", "java"), true);
        assertTrue(andResults.size() == 1 && andResults.contains(releaseId1));
    }
}