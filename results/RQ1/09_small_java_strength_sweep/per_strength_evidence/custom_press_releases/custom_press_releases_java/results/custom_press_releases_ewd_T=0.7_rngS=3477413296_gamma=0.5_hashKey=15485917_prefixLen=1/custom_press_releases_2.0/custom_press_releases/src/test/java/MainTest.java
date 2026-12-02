import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                Set.of("tag1", "tag2")
        );
        assertNotNull(releaseId);

        // Verify state
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndSnapshot() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                Set.of("tag1", "tag2")
        );
        assertNotNull(releaseId);

        // Update fields and trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial version + 2 updates
        assertEquals(List.of(0, 1, 2), versionNumbers);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                Set.of("tag1", "tag2")
        );
        assertNotNull(releaseId);

        // Transition states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further transitions are possible from PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testTagSearch() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                customFields,
                templateId,
                Set.of("tag1", "tag2")
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                customFields,
                templateId,
                Set.of("tag2", "tag3")
        );
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact3@example.com",
                customFields,
                templateId,
                Set.of("tag4")
        );
        assertNotNull(releaseId3);

        // Search with AND semantics (matchAll = true)
        List<String> andResults = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId1));

        // Search with OR semantics (matchAll = false)
        List<String> orResults = Main.apiSearchByAudience(Set.of("tag1", "tag4"), false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId3));
    }
}