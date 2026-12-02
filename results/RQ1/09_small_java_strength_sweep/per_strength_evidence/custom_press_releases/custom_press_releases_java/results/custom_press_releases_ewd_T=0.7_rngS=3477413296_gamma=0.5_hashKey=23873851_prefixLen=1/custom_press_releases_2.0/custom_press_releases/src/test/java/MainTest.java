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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraInfo", "Extra Information");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("sample");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render the release as plain text
        String expectedRenderedText = "Test Headline - Test Body - Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{headline} - {unknown} - {contact}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Test Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease(headline, body, contact, customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);

        assertEquals(headline + " - {unknown} - " + contact, renderedTextWithUnknownPlaceholder);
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
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("sample");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial creation + 3 updates

        // Submit and publish release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update after publishing should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Failed Update");
        });
        assertEquals("Release can only be submitted from DRAFT state", exception.getMessage());

        // Attempt to publish in wrong state should fail
        String anotherReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        Main.apiPublish(anotherReleaseId); // Invalid transition
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        assertEquals("Release can only be published from REVIEW state", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("sample");
        Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("test");
        Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("sample");
        Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields3, templateId, tags3);

        // Search with AND semantics (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("test");
        searchTagsAnd.add("sample");
        List<String> andResults = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, andResults.size()); // Only the release with both "test" and "sample" tags

        // Search with OR semantics (matchAll = false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("test");
        List<String> orResults = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, orResults.size()); // Releases with either "test" or "sample" tags

        // Search with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>();
        searchTagsNonExisting.add("nonexistent");
        List<String> nonExistingResults = Main.apiSearchByAudience(searchTagsNonExisting, false);
        assertEquals(0, nonExistingResults.size()); // No releases with "nonexistent" tag
    }
}