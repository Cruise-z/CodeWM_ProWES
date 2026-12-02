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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${HEADLINE}. ${BODY}. Contact us at: ${CONTACT}. Custom: ${CUSTOM}");

        // Validate fields
        Map<String, String> customFields = new HashMap<>();
        customFields.put("CUSTOM", "Special Info");

        // Create a release
        String releaseId = Main.apiCreateRelease(
                "Welcome to the Event",
                "Please join us for the grand unveiling.",
                "info@example.com",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("audienceA", "audienceB"))
        );

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(
                "Hello Welcome to the Event. Please join us for the grand unveiling. Contact us at: info@example.com. Custom: Special Info",
                renderedText
        );

        // Search by tags
        List<String> matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA")), false);
        assertTrue(matchingReleaseIds.contains(releaseId));

        matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertTrue(matchingReleaseIds.contains(releaseId));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${HEADLINE}. ${BODY}. Contact us at: ${CONTACT}.");

        // Validate fields
        Map<String, String> customFields = new HashMap<>();

        // Create a release
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial body content",
                "initial@example.com",
                customFields,
                templateId,
                new HashSet<>(Arrays.asList("audienceA"))
        );

        // Check initial state and versioning
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 1);
        assertEquals((int) versions.get(0), 0);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body content");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "CUSTOM_FIELD", "Updated Info");

        // Check version after update
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 2);
        assertEquals((int) versions.get(1), 1);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify that updates are rejected in the PUBLISHED state
        assertThrowsExactly(IllegalStateException.class, () ->
                Main.apiUpdateField(releaseId, "headline", "Should not update")
        );
    }

    @Test
    public void testValidationRules() {
        Map<String, String> validCustomFields = new HashMap<>();

        // Validate successful creation
        String templateId = Main.apiCreateTemplate("Test Template", "Template Text");

        // Validate empty headline
        assertThrowsExactly(IllegalArgumentException.class, () ->
                Main.apiCreateRelease("", "Some body", "some@exmaple.com", validCustomFields, templateId, new HashSet<>())
        );

        // Validate empty body
        assertThrowsExactly(IllegalArgumentException.class, () ->
                Main.apiCreateRelease("Some headline", "", "some@example.com", validCustomFields, templateId, new HashSet<>())
        );

        // Validate empty contact
        assertThrowsExactly(IllegalArgumentException.class, () ->
                Main.apiCreateRelease("Some headline", "Some body", "", validCustomFields, templateId, new HashSet<>())
        );
    }
}