import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @AfterEach
    public void tearDown() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBasicFlowWithRenderingAndSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "%HEADLINE% - %BODY% - %CONTACT% - %CUSTOM_FIELD%");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("CUSTOM_FIELD", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Test Headline", "Test Body", "Test Contact",
                customFields, templateId, Set.of("tag1", "tag2")
        );
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline - Test Body - Test Contact - Custom Value", renderedText);

        // Search by audience with AND semantics
        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(List.of(releaseId), searchResultsAnd);

        // Search by audience with OR semantics
        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tag1", "nonexistentTag"), false);
        assertEquals(List.of(releaseId), searchResultsOr);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "%HEADLINE% - %BODY% - %CONTACT% - %CUSTOM_FIELD%");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("CUSTOM_FIELD", "Initial Custom Value");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline", "Initial Body", "Initial Contact",
                customFields, templateId, Set.of("tag1")
        );
        assertNotNull(releaseId);

        // Verify initial state and version
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 1);
        assertEquals(versions.get(0), 1);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "CUSTOM_FIELD", "Updated Custom Value");

        // Verify new versions
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 2);
        assertTrue(versions.contains(1));
        assertTrue(versions.contains(2));

        // Attempt to update in an invalid state
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Exception ex = assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should not update"));
        assertEquals(ex.getMessage(), "Updates are not allowed in the PUBLISHED state.");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        ex = assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals(ex.getMessage(), "Cannot publish from the current state: PUBLISHED");

        ex = assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertEquals(ex.getMessage(), "Cannot submit from the current state: PUBLISHED");

        // Verify final versions
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 3);
        assertTrue(versions.contains(1));
        assertTrue(versions.contains(2));
        assertTrue(versions.contains(3));
    }

    @Test
    public void testValidationRules() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "%HEADLINE% - %BODY% - %CONTACT%");
        assertNotNull(templateId);

        // Validate fields
        Map<String, String> validCustomFields = new HashMap<>();
        Main.apiCreateRelease(
                "Valid Headline", "Valid Body", "Valid Contact",
                validCustomFields, templateId, Set.of()
        );

        // Validate invalid fields
        Map<String, String> emptyCustomFields = new HashMap<>();

        Exception ex = assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(
                null, "Valid Body", "Valid Contact",
                emptyCustomFields, templateId, Set.of()
        ));
        assertEquals(ex.getMessage(), "Headline cannot be null or blank.");

        ex = assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(
                "Valid Headline", null, "Valid Contact",
                emptyCustomFields, templateId, Set.of()
        ));
        assertEquals(ex.getMessage(), "Body cannot be null or blank.");

        ex = assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(
                "Valid Headline", "Valid Body", null,
                emptyCustomFields, templateId, Set.of()
        ));
        assertEquals(ex.getMessage(), "Contact cannot be null or blank.");
    }
}