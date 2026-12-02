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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "customValue1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);

        // Check that unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, unknownTemplateId, tags);
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nUnknown: ${unknown}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publish should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to publish again should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Attempt to publish from draft should fail
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Text");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Text");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId2, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("tagA");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields3, templateId1, tags3);

        // Search for releases with tags using OR semantics
        List<String> orResults = Main.apiSearchByAudience(tags2, false);
        assertEquals(3, orResults.size()); // All releases have at least one of the tags in tags2

        // Search for releases with tags using AND semantics
        List<String> andResults = Main.apiSearchByAudience(tags2, true);
        assertEquals(1, andResults.size()); // Only releaseId2 has both tags in tags2
        assertEquals(releaseId2, andResults.get(0));

        // Search for releases with a non-existent tag
        Set<String> nonExistentTags = new HashSet<>();
        nonExistentTags.add("tagD");
        List<String> nonExistentResults = Main.apiSearchByAudience(nonExistentTags, true);
        assertTrue(nonExistentResults.isEmpty());

        // Search for releases with multiple tags using AND semantics
        Set<String> multipleTags = new HashSet<>();
        multipleTags.add("tagA");
        multipleTags.add("tagB");
        List<String> multipleAndResults = Main.apiSearchByAudience(multipleTags, true);
        assertEquals(1, multipleAndResults.size()); // Only releaseId1 has both tagsA and tagB
        assertEquals(releaseId1, multipleAndResults.get(0));
    }
}