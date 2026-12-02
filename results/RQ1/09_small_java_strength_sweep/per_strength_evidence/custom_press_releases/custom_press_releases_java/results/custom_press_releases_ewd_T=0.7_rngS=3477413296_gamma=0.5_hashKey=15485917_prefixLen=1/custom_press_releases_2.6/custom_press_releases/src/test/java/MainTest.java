import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreationAndReleaseCreation() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}} - {{body}} - {{contact}} - {{customField}}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("tag1", "tag2"))
        );
        assertNotNull(releaseId);

        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testVersioningAndLifecycle() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Versioning Test Template", "{{headline}} - {{body}} - {{contact}}");
        Map<String, String> customFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("tag1"))
        );
        assertNotNull(releaseId);

        // Update fields and check version numbers
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial version + 3 updates
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));

        // Transition through states and check state
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update after publishing should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        assertEquals("Cannot update fields in a PUBLISHED release.", exception.getMessage());

        // Verify that version numbers did not increase after failed update attempt
        List<Integer> finalVersionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, finalVersionNumbers.size());
    }

    @Test
    public void testTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                customFields,
                Main.apiCreateTemplate("Test Template", ""),
                new HashSet<>(Arrays.asList("tag1", "tag2"))
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                customFields,
                Main.apiCreateTemplate("Test Template", ""),
                new HashSet<>(Arrays.asList("tag1"))
        );
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "Contact 3",
                customFields,
                Main.apiCreateTemplate("Test Template", ""),
                new HashSet<>(Arrays.asList("tag2", "tag3"))
        );
        assertNotNull(releaseId3);

        // Search with AND semantics (matchAll = true)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId1));

        // Search with OR semantics (matchAll = false)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag3")), false);
        assertEquals(3, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));
    }
}