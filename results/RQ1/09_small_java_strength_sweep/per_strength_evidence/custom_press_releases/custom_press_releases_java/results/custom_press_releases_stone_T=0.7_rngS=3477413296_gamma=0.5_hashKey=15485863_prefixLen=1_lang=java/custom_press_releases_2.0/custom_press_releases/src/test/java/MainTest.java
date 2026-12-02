import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom Field: ${customField}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", customFields, templateId, tags);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals("Headline: Sample Headline\nBody: Sample Body\nContact: contact@example.com\nCustom Field: Custom Value", renderedText);

        // Update a field and check placeholder substitution
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals("Headline: Updated Headline\nBody: Sample Body\nContact: contact@example.com\nCustom Field: Custom Value", renderedText);

        // Unknown placeholders should remain unchanged
        String unknownPlaceholderTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", "Unknown: ${unknownPlaceholder}");
        String unknownReleaseId = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "unknown@example.com", null, unknownPlaceholderTemplateId, new HashSet<>());
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);

        assertEquals("Unknown: ${unknownPlaceholder}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "${headline} - ${body} - ${contact}");

        // Create a release
        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", null, templateId, tags);

        // Validate versioning after creation
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Transition states
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Cannot submit again from REVIEW state

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should fail")); // Cannot update after publishing

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot republish

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId)); // Cannot submit published release back to review
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with various tags
        String templateId1 = Main.apiCreateTemplate("Tag Search Template 1", "${headline} - ${body} - ${contact}");
        String templateId2 = Main.apiCreateTemplate("Tag Search Template 2", "${headline} - ${body} - ${contact}");
        String templateId3 = Main.apiCreateTemplate("Tag Search Template 3", "${headline} - ${body} - ${contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");
        String releaseId1 = Main.apiCreateRelease("Release 1", "Body 1", "contact1@example.com", null, templateId1, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");
        String releaseId2 = Main.apiCreateRelease("Release 2", "Body 2", "contact2@example.com", null, templateId2, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tagC");
        tags3.add("tagD");
        String releaseId3 = Main.apiCreateRelease("Release 3", "Body 3", "contact3@example.com", null, templateId3, tags3);

        // Search for releases with OR semantics (matchAll = false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));

        // Search for releases with AND semantics (matchAll = true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags2, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId2));

        // Search for non-existing tags
        Set<String> nonExistingTags = new HashSet<>();
        nonExistingTags.add("tagZ");
        List<String> matchingReleasesNonExisting = Main.apiSearchByAudience(nonExistingTags, false);
        assertEquals(0, matchingReleasesNonExisting.size());
    }
}