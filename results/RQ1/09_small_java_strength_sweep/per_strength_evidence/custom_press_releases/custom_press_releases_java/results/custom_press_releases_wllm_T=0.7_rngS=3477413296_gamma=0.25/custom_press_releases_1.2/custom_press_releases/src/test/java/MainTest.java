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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the state of the release
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField1", "updatedValue1");

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Content");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Content");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), templateId2, tags2);

        // Search for releases with OR (matchAll=false)
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag1")), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertFalse(searchResultsOr.contains(releaseId2));

        // Search for releases with AND (matchAll=true)
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertTrue(searchResultsAnd.contains(releaseId2));

        // Search for releases with non-matching tags
        List<String> searchResultsNonMatch = Main.apiSearchByAudience(new HashSet<>(List.of("tag4")), true);
        assertTrue(searchResultsNonMatch.isEmpty());
    }
}