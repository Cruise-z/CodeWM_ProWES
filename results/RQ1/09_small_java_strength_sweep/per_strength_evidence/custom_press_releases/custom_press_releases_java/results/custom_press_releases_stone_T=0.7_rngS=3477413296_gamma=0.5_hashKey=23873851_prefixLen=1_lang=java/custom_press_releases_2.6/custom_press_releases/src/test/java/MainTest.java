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
    public void testCreateTemplateAndRelease_RenderPlainText() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String expectedOutput = "Test Headline - Test Body - Test Contact";
        String actualOutput = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedOutput, actualOutput, "Rendered plain text does not match expected output");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size(), "There should be 4 versions: initial + 3 updates");

        // Try to publish directly from DRAFT
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId), "Publishing directly from DRAFT should throw an exception");

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId), "State should be REVIEW after submission");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId), "State should be PUBLISHED after publishing");

        // Try to update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"), "Updating after publishing should throw an exception");
    }

    @Test
    public void testAudienceTagSearch() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), templateId, new HashSet<>(List.of("tagA")));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), templateId, new HashSet<>(List.of("tagA", "tagB")));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", new HashMap<>(), templateId, new HashSet<>(List.of("tagB")));

        // Search with AND logic (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("tagA", "tagB"));
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultAnd.size(), "AND search should return only one release with both tags");

        // Search with OR logic (matchAll = false)
        Set<String> searchTagsOr = new HashSet<>(List.of("tagA"));
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultOr.size(), "OR search should return two releases with at least one of the tags");

        // Verify deterministic ordering
        assertEquals(releaseId1, resultOr.get(0), "First OR search result should be releaseId1");
        assertEquals(releaseId2, resultOr.get(1), "Second OR search result should be releaseId2");
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}