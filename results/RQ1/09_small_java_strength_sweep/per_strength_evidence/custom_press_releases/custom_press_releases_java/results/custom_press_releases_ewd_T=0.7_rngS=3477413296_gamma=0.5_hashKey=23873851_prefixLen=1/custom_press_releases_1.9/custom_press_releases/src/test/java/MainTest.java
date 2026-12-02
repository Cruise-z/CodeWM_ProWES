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
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Test Headline, Body: Test Body, Contact: Test Contact";
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Unknown placeholder: ${unknown}";
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(headline, body, contact, customFields, templateWithUnknownPlaceholderId, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        String expectedTextWithUnknownPlaceholder = "Unknown placeholder: ${unknown}";
        assertEquals(expectedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial + 3 updates

        // Submit release
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals(State.REVIEW.name(), stateAfterSubmit);

        // Publish release
        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals(State.PUBLISHED.name(), stateAfterPublish);

        // Attempt to update in PUBLISHED state
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update field in state: PUBLISHED", exception.getMessage());

        // Attempt to publish from DRAFT state
        String anotherReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        Main.apiSubmit(anotherReleaseId); // Change state to REVIEW
        Main.apiPublish(anotherReleaseId); // Change state to PUBLISHED
        Exception submitException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiSubmit(anotherReleaseId);
        });
        assertEquals("Cannot submit from state: PUBLISHED", submitException.getMessage());

        Exception publishException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot publish from state: PUBLISHED", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}, Body: ${body}, Contact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        String headline3 = "Headline 3";
        String body3 = "Body 3";
        String contact3 = "Contact 3";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("tag4", "tag5"));
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("tag2"));
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));
        assertFalse(searchResultsOr.contains(releaseId3));

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("tag2", "tag3"));
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId3));

        // Ensure deterministic ordering
        List<String> orderedResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertEquals(releaseId1, orderedResults.get(0));
        assertEquals(releaseId2, orderedResults.get(1));
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}