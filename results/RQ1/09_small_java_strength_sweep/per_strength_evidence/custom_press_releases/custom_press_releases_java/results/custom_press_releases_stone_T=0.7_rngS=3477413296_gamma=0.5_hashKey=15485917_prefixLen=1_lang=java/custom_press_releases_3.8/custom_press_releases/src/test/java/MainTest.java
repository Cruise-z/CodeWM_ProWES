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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at: ${contact}");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );

        // Validate release creation
        assertNotNull(releaseId);

        // Render plain text
        String plainText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body Contact us at: test@example.com", plainText);

        // Search by audience tags
        List<String> searchResultsOr = Main.apiSearchByAudience(Collections.singleton("audienceA"), false);
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);

        // Validate search results
        assertFalse(searchResultsOr.isEmpty());
        assertFalse(searchResultsAnd.isEmpty());
        assertTrue(searchResultsOr.contains(releaseId));
        assertTrue(searchResultsAnd.contains(releaseId));
    }

    @Test
    public void testVersioningAndLifecyleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at: ${contact}");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );

        // Validate release creation
        assertNotNull(releaseId);

        // Get initial versions
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        // Update fields and check version increment
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionsAfterUpdate = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionsAfterUpdate.size()); // 3 versions: initial + 2 updates

        // Validate fields update
        String plainTextAfterUpdate = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Updated Headline, Updated Body Contact us at: test@example.com", plainTextAfterUpdate);

        // Lifecycle transition: SUBMIT
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Lifecycle transition: PUBLISH
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Check update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });

        // Check invalid transitions
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
    }

    @Test
    public void testTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>(Arrays.asList("audienceA", "audienceB"));
        Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields, Main.apiCreateTemplate("Template1", ""), tags1);

        Set<String> tags2 = new HashSet<>(Arrays.asList("audienceB"));
        Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields, Main.apiCreateTemplate("Template2", ""), tags2);

        Set<String> tags3 = new HashSet<>(Arrays.asList("audienceA", "audienceC"));
        Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields, Main.apiCreateTemplate("Template3", ""), tags3);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertEquals(1, andResults.size()); // Only release1 matches both tags

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);
        assertEquals(2, orResults.size()); // Releases1 and 2 have either of the tags

        // Search with non-existing tags
        List<String> nonExistentResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceD")), false);
        assertTrue(nonExistentResults.isEmpty()); // No releases should match

        // Search with empty tags
        List<String> emptyResults = Main.apiSearchByAudience(new HashSet<>(), false);
        assertFalse(emptyResults.isEmpty()); // All releases should match
        assertEquals(3, emptyResults.size()); // There are 3 releases total
    }
}