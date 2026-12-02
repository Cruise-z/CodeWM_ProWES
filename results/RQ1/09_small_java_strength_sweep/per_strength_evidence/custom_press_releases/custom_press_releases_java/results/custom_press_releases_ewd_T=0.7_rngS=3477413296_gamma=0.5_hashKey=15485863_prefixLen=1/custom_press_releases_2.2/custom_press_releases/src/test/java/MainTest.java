import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Initialize the in-memory store before each test
        Main.main(new String[]{});
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-1", templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audienceTag");

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("release-1", releaseId);

        // Render the plain text of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Sample Headline\nBody: Sample Body\nContact: contact@example.com", renderedText);

        // Unknown placeholders should remain unchanged
        templateId = Main.apiCreateTemplate("Template with Unknown Placeholder", "Unknown: ${unknown}");
        releaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", new HashMap<>(), templateId, new HashSet<>());

        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Unknown: ${unknown}", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-1", templateId);

        // Create a release using the template
        Set<String> tags = new HashSet<>();
        tags.add("audienceTag");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", new HashMap<>(), templateId, tags);
        assertEquals("release-1", releaseId);

        // Update headline and body
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Get version numbers and check count
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(List.of(0, 1), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);

        // Attempt to update after submitting should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "updated@example.com"));

        // Publish the release
        Main.apiPublish(releaseId);

        // Attempt to update after publishing should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "updated@example.com"));

        // Attempt to submit from a state other than DRAFT should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish from a state other than REVIEW should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Get current state
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Text 1");
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", new HashMap<>(), templateId1, tags1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Text 2");
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", new HashMap<>(), templateId2, tags2);

        String templateId3 = Main.apiCreateTemplate("Template 3", "Text 3");
        Set<String> tags3 = new HashSet<>(List.of("tag1", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", new HashMap<>(), templateId3, tags3);

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>(List.of("tag1", "tag2"));
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of("release-1"), matchingReleaseIdsAnd);

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>(List.of("tag2", "tag3"));
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of("release-1", "release-2", "release-3"), matchingReleaseIdsOr);
    }
}