import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String DEFAULT_HEADLINE = "Default Headline";
    private static final String DEFAULT_BODY = "Default Body";
    private static final String DEFAULT_CONTACT = "Default Contact";
    private static final String DEFAULT_TEMPLATE_NAME = "Default Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "${headline} ${body} ${contact}";

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Render plain text
        String expectedOutput = DEFAULT_HEADLINE + " " + DEFAULT_BODY + " " + DEFAULT_CONTACT;
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Update a field and render again
        String updatedHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", updatedHeadline);
        String expectedOutputUpdated = updatedHeadline + " " + DEFAULT_BODY + " " + DEFAULT_CONTACT;
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutputUpdated, updatedRenderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "${unknown} ${headline} ${body} ${contact}";
        templateId = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease(updatedHeadline, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);
        String outputWithUnknownPlaceholder = Main.apiRenderPlainText(releaseId);
        String expectedOutputWithUnknownPlaceholder = "${unknown} " + updatedHeadline + " " + DEFAULT_BODY + " " + DEFAULT_CONTACT;
        assertEquals(expectedOutputWithUnknownPlaceholder, outputWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Initial state is DRAFT
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Update fields to create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit to move to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Try to publish from REVIEW state
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Try to update in PUBLISHED state and expect an exception
        Exception e = assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        assertTrue(e.getMessage().contains("Cannot update in state: PUBLISHED"));

        // Try to publish from DRAFT state and expect an exception
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields, templateId, tags);
        Exception e2 = assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
        assertTrue(e2.getMessage().contains("Cannot publish from state: DRAFT"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("tagA", "tagB"));
        String releaseId1 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields1, apiCreateTemplate("Template1", DEFAULT_TEMPLATE_TEXT), tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("tagB", "tagC"));
        String releaseId2 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields2, apiCreateTemplate("Template2", DEFAULT_TEMPLATE_TEXT), tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("tagA", "tagB", "tagC"));
        String releaseId3 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields3, apiCreateTemplate("Template3", DEFAULT_TEMPLATE_TEXT), tags3);

        // Perform OR search (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("tagA"));
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, searchResultsOr.size()); // All releases have tagA or related tags

        // Perform AND search (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("tagA", "tagB"));
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(2, searchResultsAnd.size()); // Only releases with both tagA and tagB

        // Perform AND search with non-existing tag
        Set<String> searchTagsAndNonExisting = new HashSet<>(List.of("tagA", "nonexistentTag"));
        List<String> searchResultsAndNonExisting = Main.apiSearchByAudience(searchTagsAndNonExisting, true);
        assertEquals(0, searchResultsAndNonExisting.size()); // No releases with both tagA and nonexistentTag

        // Perform OR search with non-existing tag
        Set<String> searchTagsOrNonExisting = new HashSet<>(List.of("nonexistentTag"));
        List<String> searchResultsOrNonExisting = Main.apiSearchByAudience(searchTagsOrNonExisting, false);
        assertEquals(0, searchResultsOrNonExisting.size()); // No releases with nonexistentTag or related tags
    }

    private String apiCreateTemplate(String name, String templateText) {
        return Main.apiCreateTemplate(name, templateText);
    }
}