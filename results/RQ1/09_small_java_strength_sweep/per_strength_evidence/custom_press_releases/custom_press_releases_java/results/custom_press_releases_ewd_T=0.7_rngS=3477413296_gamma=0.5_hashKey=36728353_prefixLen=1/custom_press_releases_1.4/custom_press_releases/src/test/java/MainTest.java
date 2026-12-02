import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>(Arrays.asList("news", "event"));
        String releaseId = Main.apiCreateRelease("Meeting Reminder", "Reminder about the meeting.", "support@example.com", customFields, templateId, tags);
        assertEquals("release-1", releaseId);
    }

    @Test
    public void testRenderPlainText() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}\nLocation: {location}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>(Arrays.asList("news", "event"));
        String releaseId = Main.apiCreateRelease("Meeting Reminder", "Reminder about the meeting.", "support@example.com", customFields, templateId, tags);
        assertEquals("release-1", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Meeting Reminder\nBody: Reminder about the meeting.\nContact: support@example.com\nLocation: New York";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>(Arrays.asList("news", "event"));
        String releaseId = Main.apiCreateRelease("Meeting Reminder", "Reminder about the meeting.", "support@example.com", customFields, templateId, tags);
        assertEquals("release-1", releaseId);

        // Update field
        Main.apiUpdateField(releaseId, "headline", "Updated Meeting Reminder");

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Arrays.asList(1, 2), versionNumbers);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>(Arrays.asList("news", "event"));
        String releaseId = Main.apiCreateRelease("Meeting Reminder", "Reminder about the meeting.", "support@example.com", customFields, templateId, tags);
        assertEquals("release-1", releaseId);

        // Check initial state
        String state = Main.apiGetState(releaseId);
        assertEquals("DRAFT", state);

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to transition from PUBLISHED back to REVIEW
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("template-1", templateId);

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("location", "New York");
        Set<String> tags1 = new HashSet<>(Arrays.asList("news", "event"));
        String releaseId1 = Main.apiCreateRelease("Meeting Reminder", "Reminder about the meeting.", "support@example.com", customFields1, templateId, tags1);
        assertEquals("release-1", releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("location", "Chicago");
        Set<String> tags2 = new HashSet<>(Arrays.asList("sports", "event"));
        String releaseId2 = Main.apiCreateRelease("Game Announcement", "Announcement about the game.", "info@example.com", customFields2, templateId, tags2);
        assertEquals("release-2", releaseId2);

        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("news")), false);
        assertEquals(Arrays.asList("release-1"), resultsOr);

        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("event", "news")), true);
        assertEquals(Arrays.asList("release-1"), resultsAnd);
    }
}