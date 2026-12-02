import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);
        assertTrue(templateId.startsWith("T"));
    }

    @Test
    public void testReleaseCreationAndRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertTrue(releaseId.startsWith("R"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: test@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit should transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Cannot submit from PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Cannot publish from DRAFT
        Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields1 = new HashMap<>();
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        tags2.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test1@example.com", customFields1, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test2@example.com", customFields2, templateId, tags2);

        // Search with matchAll = false (OR)
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with matchAll = true (AND)
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), true);
        assertFalse(resultsAnd.contains(releaseId1));
        assertTrue(resultsAnd.contains(releaseId2));
    }

    @Test
    public void testFieldUpdatesAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Initial version should be 1
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(Integer.valueOf(1), versions.get(0));

        // Update headline should create version 2
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(Integer.valueOf(2), versions.get(1));

        // Update body should create version 3
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
        assertEquals(Integer.valueOf(3), versions.get(2));

        // Cannot update fields in PUBLISHED state
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "updated@example.com"));
    }
}