
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testFullAPIWorkflow() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom: {custom_field}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "+1234567890", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify initial state
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Render plain text for the draft release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: +1234567890\nCustom: Custom Value", renderedText);

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "custom_field", "Updated Custom Value");

        // Verify updated version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify publication
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Attempt"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Verify render with versioned update
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Updated Body\nContact: +1234567890\nCustom: Updated Custom Value", renderedText);
    }

    @Test
    public void testTagsSearch() {
        // Create some/releases with different tags
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("team_audience");
        tags1.add("internal_audience");
        String releaseId1 = Main.apiCreateRelease("Team Release", "Internal info", "+1234567890", customFields, "T1", tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("team_audience");
        tags2.add("external_audience");
        String releaseId2 = Main.apiCreateRelease("External Release", "Public info", "+0987654321", customFields, "T1", tags2);
        assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("internal_audience");
        String releaseId3 = Main.apiCreateRelease("Hidden Release", "Sensitive info", "+1111111111", customFields, "T1", tags3);
        assertNotNull(releaseId3);

        // Verify AND search
        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("team_audience", "external_audience"), true);
        assertEquals(List.of(releaseId2), matchesAnd);

        // Verify OR search
        List<String> matchesOr = Main.apiSearchByAudience(Set.of("team_audience", "internal_audience"), false);
        assertTrue(matchesOr.contains(releaseId1));
        assertTrue(matchesOr.contains(releaseId2));
        assertTrue(matchesOr.contains(releaseId3));
        assertEquals(3, matchesOr.size());
    }
}