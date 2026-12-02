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
    public void testBasicFlow() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1", "tag2"));
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body. Contact us at Test Contact.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1", "tag2"));
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit for review
        Main.apiSubmit(releaseId);

        // Publish
        Main.apiPublish(releaseId);

        // Check state
        String state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Attempt to update after publish should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId, Set.of("tag1", "tag2"));
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId, Set.of("tag2", "tag3"));
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields, templateId, Set.of("tag4"));
        assertNotNull(releaseId3);

        // Search with matchAll = false (OR semantics)
        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tag1", "tag4"), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId3));

        // Search with matchAll = true (AND semantics)
        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId3));
    }
}