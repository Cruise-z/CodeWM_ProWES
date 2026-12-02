import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testBootstrapAndRendering() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain-text for the release
        String expectedOutput = "Test Headline - Test Body - Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify the rendered text
        assertEquals(expectedOutput, renderedText);

        // Update a field and re-render
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        String updatedExpectedOutput = "Updated Headline - Test Body - Test Contact";
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);

        // Verify the updated rendered text
        assertEquals(updatedExpectedOutput, updatedRenderedText);

        // Verify unknown placeholders are unchanged
        String templateWithUnknownPlaceholder = "{unknown} - {headline} - {body} - {contact}";
        templateId = Main.apiCreateTemplate("Test Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        String renderTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseId);
        String expectedOutputWithUnknownPlaceholder = "{unknown} - Test Headline - Test Body - Test Contact";
        assertEquals(expectedOutputWithUnknownPlaceholder, renderTextWithUnknownPlaceholder);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Initial state should be DRAFT
        String state = Main.apiGetState(releaseId);
        assertEquals(Main.State.DRAFT.toString(), state);

        // Update fields to create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit the release to move to REVIEW state
        Main.apiSubmit(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals(Main.State.REVIEW.toString(), state);

        // Attempt to update field should throw an exception in REVIEW state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));

        // Publish the release to move to PUBLISHED state
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), state);

        // Attempt to publish from DRAFT state directly should throw an exception
        String anotherReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));

        // Attempt to update field should throw an exception in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(anotherReleaseId, "contact", "Updated Contact"));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("test", "example"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("test", "unique"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        String headline3 = "Headline 3";
        String body3 = "Body 3";
        String contact3 = "Contact 3";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("sample"));
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("test"));
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, searchResultsOr.size()); // releaseId1 and releaseId2 should match

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("test", "unique"));
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, searchResultsAnd.size()); // releaseId2 should match

        // Search with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>(List.of("non-existing"));
        List<String> searchResultsNonExisting = Main.apiSearchByAudience(searchTagsNonExisting, false);
        assertEquals(0, searchResultsNonExisting.size()); // No release should match

        // Search with multiple non-existing tags
        Set<String> searchTagsMultipleNonExisting = new HashSet<>(List.of("non-existing", "also-non-existing"));
        List<String> searchResultsMultipleNonExisting = Main.apiSearchByAudience(searchTagsMultipleNonExisting, false);
        assertEquals(0, searchResultsMultipleNonExisting.size()); // No release should match
    }
}