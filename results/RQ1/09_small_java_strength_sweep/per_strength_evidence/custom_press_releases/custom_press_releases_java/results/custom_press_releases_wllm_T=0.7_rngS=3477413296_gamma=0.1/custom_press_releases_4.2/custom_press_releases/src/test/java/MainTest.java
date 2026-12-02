
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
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
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{HEADLINE}} - Contact us at {{CONTACT}} - Details: {{BODY}}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("FIELD1", "Value1");
        Set<String> tags = new HashSet<>();
        tags.add("Technology");
        tags.add("Software");

        String releaseId = Main.apiCreateRelease("Amazing Press Release Headline", "Detailed press release about software development.", "contact@example.com", customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated detailed release about software development.");
        Main.apiUpdateField(releaseId, "contact", "updated.contact@example.com");
        Main.apiUpdateField(releaseId, "FIELD1", "Updated Value1");

        // Verify updated version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify render text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Updated Headline - Contact us at updated.contact@example.com - Details: Updated detailed release about software development.", renderedText);

        // Verify search by tags with matchAll=false
        List<String> matchingReleasesOR = Main.apiSearchByAudience(tags, false);
        assertTrue(matchingReleasesOR.contains(releaseId));

        // Verify search by tags with matchAll=true
        List<String> matchingReleasesAND = Main.apiSearchByAudience(tags, true);
        assertTrue(matchingReleasesAND.contains(releaseId));

        // Verify search by non-existing tags with matchAll=false
        Set<String> nonExistingTags = new HashSet<>();
        nonExistingTags.add("NonExistentTag1");
        nonExistingTags.add("NonExistentTag2");
        List<String> nonMatchingReleasesOR = Main.apiSearchByAudience(nonExistingTags, false);
        assertTrue(nonMatchingReleasesOR.isEmpty());

        // Verify search by non-existing tags with matchAll=true
        List<String> nonMatchingReleasesAND = Main.apiSearchByAudience(nonExistingTags, true);
        assertTrue(nonMatchingReleasesAND.isEmpty());
    }

    @Test
    public void testInvalidStateTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{HEADLINE}} - Contact us at {{CONTACT}} - Details: {{BODY}}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("ExampleTag");

        String releaseId = Main.apiCreateRelease("Amazing Press Release Headline", "Detailed press release about software development.", "contact@example.com", customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Publish directly to PUBLISHED should fail when in DRAFT state
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));

        // Publish directly to REVIEW should succeed
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish from REVIEW to PUBLISHED should succeed
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Cannot publish again from PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));

        // Cannot submit from PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));

        // Cannot manually go back to DRAFT from ANY state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "state", Main.State.DRAFT.toString()));
    }

    @Test
    public void testValidationOnFieldUpdates() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{HEADLINE}} - Contact us at {{CONTACT}} - Details: {{BODY}}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("ExampleTag");

        String releaseId = Main.apiCreateRelease("Amazing Press Release Headline", "Detailed press release about software development.", "contact@example.com", customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Verify valid update
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId)); // still in DRAFT after update

        // Verify invalid update - empty headline
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));

        // Verify invalid update - empty body
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", ""));

        // Verify invalid update - empty contact
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", ""));
    }
}