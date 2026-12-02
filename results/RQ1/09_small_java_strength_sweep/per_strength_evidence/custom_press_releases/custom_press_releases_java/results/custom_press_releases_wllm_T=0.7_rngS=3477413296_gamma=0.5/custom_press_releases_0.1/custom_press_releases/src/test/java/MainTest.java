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
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom: {customField}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom: Custom Value", renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nUnknown: {unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, unknownTemplateId, tags);
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Headline: Test Headline\nUnknown: {unknown}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Attempt to submit from non-DRAFT state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish from non-REVIEW state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template A", "Content A");
        String templateId2 = Main.apiCreateTemplate("Template B", "Content B");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");
        String releaseId1 = Main.apiCreateRelease("Headline A", "Body A", "Contact A", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceB");
        tags2.add("audienceC");
        String releaseId2 = Main.apiCreateRelease("Headline B", "Body B", "Contact B", customFields2, templateId2, tags2);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("audienceB");
        searchTagsAnd.add("audienceC");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId2), resultsAnd);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("audienceA");
        searchTagsOr.add("audienceC");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), resultsOr);
    }
}