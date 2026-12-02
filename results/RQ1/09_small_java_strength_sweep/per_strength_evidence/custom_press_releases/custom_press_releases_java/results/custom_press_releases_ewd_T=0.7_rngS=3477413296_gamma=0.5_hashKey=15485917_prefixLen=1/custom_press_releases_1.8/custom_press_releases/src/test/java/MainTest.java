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
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Welcome",
                "This is a welcome message.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome, This is a welcome message. Contact us at contact@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial body",
                "initial@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "field1", "updatedValue1");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial version + 2 updates

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state (should throw exception)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });
        assertEquals("Cannot update fields in current state: PUBLISHED", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Text");
        assertNotNull(templateId1);
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Text");
        assertNotNull(templateId2);

        // Create releases with different tags
        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                customFields,
                templateId1,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                customFields,
                templateId2,
                Set.of("audience2", "audience3")
        );
        assertNotNull(releaseId2);

        // Search with matchAll = false (OR semantics)
        List<String> searchResultOr = Main.apiSearchByAudience(Set.of("audience2", "audience3"), false);
        assertTrue(searchResultOr.contains(releaseId1));
        assertTrue(searchResultOr.contains(releaseId2));
        assertEquals(2, searchResultOr.size());

        // Search with matchAll = true (AND semantics)
        List<String> searchResultAnd = Main.apiSearchByAudience(Set.of("audience2", "audience3"), true);
        assertFalse(searchResultAnd.contains(releaseId1));
        assertTrue(searchResultAnd.contains(releaseId2));
        assertEquals(1, searchResultAnd.size());
    }
}