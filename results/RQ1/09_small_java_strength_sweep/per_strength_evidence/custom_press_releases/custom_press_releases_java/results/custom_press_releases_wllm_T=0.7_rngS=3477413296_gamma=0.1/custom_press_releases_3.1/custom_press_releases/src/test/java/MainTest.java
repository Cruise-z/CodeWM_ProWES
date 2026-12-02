
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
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
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "Jane Doe");

        Set<String> tags = new HashSet<>();
        tags.add("announcements");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Important Update", "Details of the update.", "jane.doe@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Important Update\nDetails of the update.\nContact: jane.doe@example.com", renderedText);
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("announcements");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body.", "alice@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        // Verify initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body.");
        Main.apiUpdateField(releaseId, "contact", "bob@example.com");

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("announcements");
        tags1.add("news");

        String releaseId1 = Main.apiCreateRelease("First Release", "First Details.", "alice@example.com", customFields1, templateId, tags1);
        assertNotNullOrEmpty(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("announcements");
        tags2.add("events");

        String releaseId2 = Main.apiCreateRelease("Second Release", "Second Details.", "bob@example.com", customFields2, templateId, tags2);
        assertNotNullOrEmpty(releaseId2);

        // Search with matchAll=false (OR)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(List.of("announcements", "events")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertEquals(2, orResults.size());

        // Search with matchAll=true (AND)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(List.of("announcements", "news")), true);
        assertTrue(andResults.contains(releaseId1));
        assertEquals(1, andResults.size());
    }

    private void assertNotNullOrEmpty(String value) {
        assertNotNull(value);
        assertFalse(value.isEmpty(), "Value should not be empty");
    }

    private void assertNotNull(String value) {
        if (value == null) {
            throw new AssertionError("Expected non-null value");
        }
    }

    private void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected true, but was false");
        }
    }
}