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
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom: Custom Value";
        assertEquals(expectedText, renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template With Unknown", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateIdWithUnknown, tags);
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        String expectedTextWithUnknown = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nUnknown: {unknown}";
        assertEquals(expectedTextWithUnknown, renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial + 3 updates

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to publish from draft directly
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateIdA = Main.apiCreateTemplate("Template A", "Template A Text");
        String templateIdB = Main.apiCreateTemplate("Template B", "Template B Text");

        Map<String, String> customFieldsA = new HashMap<>();
        Set<String> tagsA = new HashSet<>();
        tagsA.add("audienceA");
        tagsA.add("audienceB");
        String releaseIdA = Main.apiCreateRelease("Headline A", "Body A", "Contact A", customFieldsA, templateIdA, tagsA);

        Map<String, String> customFieldsB = new HashMap<>();
        Set<String> tagsB = new HashSet<>();
        tagsB.add("audienceB");
        tagsB.add("audienceC");
        String releaseIdB = Main.apiCreateRelease("Headline B", "Body B", "Contact B", customFieldsB, templateIdB, tagsB);

        Map<String, String> customFieldsC = new HashMap<>();
        Set<String> tagsC = new HashSet<>();
        tagsC.add("audienceA");
        tagsC.add("audienceC");
        String releaseIdC = Main.apiCreateRelease("Headline C", "Body C", "Contact C", customFieldsC, templateIdA, tagsC);

        // Search with matchAll = false (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("audienceA");
        searchTagsOr.add("audienceC");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchingReleasesOr.contains(releaseIdA));
        assertTrue(matchingReleasesOr.contains(releaseIdB));
        assertTrue(matchingReleasesOr.contains(releaseIdC));
        assertEquals(3, matchingReleasesOr.size());

        // Search with matchAll = true (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("audienceA");
        searchTagsAnd.add("audienceC");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchingReleasesAnd.contains(releaseIdC));
        assertEquals(1, matchingReleasesAnd.size());
    }
}