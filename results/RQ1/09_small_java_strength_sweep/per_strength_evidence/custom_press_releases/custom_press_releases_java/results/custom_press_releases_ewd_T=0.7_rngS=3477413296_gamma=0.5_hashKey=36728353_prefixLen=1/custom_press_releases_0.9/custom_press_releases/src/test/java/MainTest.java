import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>(Arrays.asList("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline, Body: Initial Body, Contact: Initial Contact", renderedText);

        // Update a field in the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");

        // Render again after update
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline, Body: Initial Body, Contact: Initial Contact", updatedRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Arrays.asList("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");

        // Submit the release
        Main.apiSubmit(releaseId);

        // Publish the release
        Main.apiPublish(releaseId);

        // Verify the state of the release
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Arrays.asList(1, 2), versionNumbers);

        // Attempt to update in PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Should Fail"));

        // Attempt to publish again in PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Attempt to submit again in PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");

        // Create first release with tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(Arrays.asList("tag1", "tag2"));
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId, tags1);

        // Create second release with different tags
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(Arrays.asList("tag2", "tag3"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId, tags2);

        // Search with OR semantics (matchAll = false)
        List<String> searchResultOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag3")), false);
        assertEquals(Arrays.asList(releaseId1, releaseId2), searchResultOr);

        // Search with AND semantics (matchAll = true)
        List<String> searchResultAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag3")), true);
        assertEquals(Arrays.asList(), searchResultAnd);

        // Search with partial overlap
        List<String> searchResultPartialOverlap = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag2")), false);
        assertEquals(Arrays.asList(releaseId1, releaseId2), searchResultPartialOverlap);

        // Search with full match
        List<String> searchResultFullMatch = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertEquals(Arrays.asList(releaseId1), searchResultFullMatch);
    }
}