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

        // Transition state from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        // Transition state from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempting to update after publishing should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "New Body After Publish"));

        // Illegal state transitions should throw exceptions
        assertThrows(IllegalStateException.class, () -> Main.transitionState(releaseId, State.DRAFT, State.PUBLISHED));
        assertThrows(IllegalStateException.class, () -> Main.transitionState(releaseId, State.REVIEW, State.DRAFT));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "${headline}");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");
        String releaseId1 = Main.apiCreateRelease("Release 1 Headline", "Release 1 Body", "contact1@example.com", null, templateId1, tags1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "${headline}");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");
        String releaseId2 = Main.apiCreateRelease("Release 2 Headline", "Release 2 Body", "contact2@example.com", null, templateId2, tags2);

        String templateId3 = Main.apiCreateTemplate("Template 3", "${headline}");
        Set<String> tags3 = new HashSet<>();
        tags3.add("tagA");
        tags3.add("tagC");
        String releaseId3 = Main.apiCreateRelease("Release 3 Headline", "Release 3 Body", "contact3@example.com", null, templateId3, tags3);

        // Search for releases with either tagA or tagB (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tagA");
        searchTagsOr.add("tagB");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertTrue(matchingReleasesOr.contains(releaseId3));

        // Search for releases with both tagA and tagB (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tagA");
        searchTagsAnd.add("tagB");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId1));

        // Search for releases with non-existing tags
        Set<String> searchTagsNonexistent = new HashSet<>();
        searchTagsNonexistent.add("tagD");
        List<String> matchingReleasesNonexistent = Main.apiSearchByAudience(searchTagsNonexistent, false);
        assertEquals(0, matchingReleasesNonexistent.size());
    }
}