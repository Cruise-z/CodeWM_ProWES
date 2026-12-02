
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

        // Verify render output for DRAFT state (should include placeholders)
        String renderedPlainText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedPlainText, "Hello Updated Headline, this is Example Body, contact us at test@example.com with specific info.");

        // Transition the release to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Verify render output for REVIEW state (should include placeholders)
        renderedPlainText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedPlainText, "Hello Updated Headline, this is Example Body, contact us at test@example.com with specific info.");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify render output for PUBLISHED state (should include placeholders)
        renderedPlainText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedPlainText, "Hello Updated Headline, this is Example Body, contact us at test@example.com with specific info.");
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and a release based on the template
        String templateId = Main.apiCreateTemplate("Example Template", "Hello [headline]");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "test@example.com", customFields, templateId, tags);

        // Verify transitioning from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Verify transitioning from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify attempting to transit PUBLISHED to REVIEW fails
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Verify attempting to transit REVIEW to DRAFT fails
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Example Template", "Hello [headline]");
        releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "test@example.com", customFields, templateId, tags);
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        // Verify attempting to transit DRAFT to PUBLISHED fails
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Example Template", "Hello [headline]");
        releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "test@example.com", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchWithTags() {
        // Create some templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Example Template", "Hello [headline]");
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(Arrays.asList("internal", "review"));
        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "Example Body 1", "test1@example.com", customFields1, templateId1, tags1);

        String templateId2 = Main.apiCreateTemplate("Example Template", "Hello [headline]");
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(Arrays.asList("external", "review"));
        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "Example Body 2", "test2@example.com", customFields2, templateId2, tags2);

        String templateId3 = Main.apiCreateTemplate("Example Template", "Hello [headline]");
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(Arrays.asList("internal", "final"));
        String releaseId3 = Main.apiCreateRelease("Example Headline 3", "Example Body 3", "test3@example.com", customFields3, templateId3, tags3);

        // Verify OR tag matching (default, matchAll=false)
        List<String> orMatches = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("internal")), false);
        assertTrue(orMatches.contains(releaseId1));
        assertTrue(orMatches.contains(releaseId3));
        assertEquals(2, orMatches.size());

        // Verify AND tag matching (matchAll=true)
        List<String> andMatches = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("internal", "review")), true);
        assertTrue(andMatches.contains(releaseId1));
        assertEquals(1, andMatches.size());
    }
}