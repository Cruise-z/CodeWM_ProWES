
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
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
    public void testFullLifecycleWithRenderingAndTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Hello [headline], this is [body], contact us at [contact] with [custom_field].");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "specific info");
        Set<String> tags = new HashSet<>(Arrays.asList("internal", "review"));
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "test@example.com", customFields, templateId, tags);

        // Verify initial state and version snapshot
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(1));

        // Update the release and verify a new version snapshot is created
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(2));

        // Verify render output for DRAFT state (should include unreplaced '[custom_field]')
        String renderedPlainText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedPlainText, "Hello Updated Headline, this is Example Body, contact us at test@example.com with specific info.");

        // Transition to REVIEW and then PUBLISHED states
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify render output for PUBLISHED state (should include unreplaced '[custom_field]')
        renderedPlainText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedPlainText, "Hello Updated Headline, this is Example Body, contact us at test@example.com with specific info.");

        // Verify search by tags with matchAll=false (OR search)
        List<String> matchingIdsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("internal")), false);
        assertTrue(matchingIdsOr.contains(releaseId));

        // Verify search by tags with matchAll=true (AND search)
        List<String> matchingIdsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("internal", "review")), true);
        assertTrue(matchingIdsAnd.contains(releaseId));

        // Verify search with tags not found
        List<String> nonMatchingIds = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("external")), false);
        assertTrue(nonMatchingIds.isEmpty());
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and a release based on the template
        String templateId = Main.apiCreateTemplate("Example Template", "Basic Template.");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "test@example.com", customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Transition to REVIEW state successfully
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Transition to PUBLISHED state successfully
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify attempting to transit states incorrectly fails
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Cannot re-submit if published
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot republish if published
    }

    @Test
    public void testValidationRules() {
        // Verify creation of a valid template and release without exceptions
        String templateId = Main.apiCreateTemplate("Example Template", "Basic Template.");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        Main.apiCreateRelease("Example Headline", "Example Body", "test@example.com", customFields, templateId, tags);

        // Verify creation of an invalid template fails
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateTemplate(null, "Basic Template."));

        // Verify creation of an invalid release due to invalid contact (wrong email)
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Example", "Example", "not_a_valid_email", customFields, templateId, tags));

        // Verify creation of an invalid release due to missing mandatory fields
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Example", "test@example.com", customFields, templateId, tags));
    }
}