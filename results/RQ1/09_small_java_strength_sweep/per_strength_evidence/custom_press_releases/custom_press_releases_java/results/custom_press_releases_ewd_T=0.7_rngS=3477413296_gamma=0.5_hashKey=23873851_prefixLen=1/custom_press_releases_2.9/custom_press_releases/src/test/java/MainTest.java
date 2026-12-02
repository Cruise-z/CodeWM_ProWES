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
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain-text and verify placeholder substitution
        String expectedRenderedText = "Headline: Test Headline, Body: Test Body, Contact: Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "${unknown} ${headline} ${body} ${contact}";
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Test Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(headline, body, contact, customFields, templateWithUnknownPlaceholderId, tags);
        String expectedRenderedTextWithUnknownPlaceholder = "${unknown} Test Headline Test Body Test Contact";
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        assertEquals(expectedRenderedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        String updatedHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", updatedHeadline);
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Attempt to publish from DRAFT state directly (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Submit (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals("REVIEW", stateAfterSubmit);

        // Publish (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", stateAfterPublish);

        // Attempt to update after publishing (should fail)
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create releases with different sets of tags
        String templateName1 = "Test Template 1";
        String templateText1 = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateName2 = "Test Template 2";
        String templateText2 = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";

        String templateId1 = Main.apiCreateTemplate(templateName1, templateText1);
        String templateId2 = Main.apiCreateTemplate(templateName2, templateText2);

        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("test1", "example1"));

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("test1", "example2"));

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        // Perform OR (matchAll=false) search
        Set<String> searchTagsOr = new HashSet<>(List.of("test1"));
        List<String> matchedReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchedReleasesOr.size());

        // Perform AND (matchAll=true) search
        Set<String> searchTagsAnd = new HashSet<>(List.of("test1", "example1"));
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchedReleasesAnd.size());

        // Ensure deterministic ordering
        Set<String> searchTagsOrder = new HashSet<>(List.of("test1"));
        List<String> matchedReleasesOrder = Main.apiSearchByAudience(searchTagsOrder, false);
        assertEquals(releaseId1, matchedReleasesOrder.get(0));
        assertEquals(releaseId2, matchedReleasesOrder.get(1));
    }
}