import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String DEFAULT_HEADLINE = "Test Headline";
    private static final String DEFAULT_BODY = "Test Body";
    private static final String DEFAULT_CONTACT = "contact@example.com";
    private static final String DEFAULT_TEMPLATE_NAME = "Test Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "{headline} - {body} - Contact: {contact}";

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease_RenderPlainText() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Prepare custom fields
        Map<String, String> customFields = new HashMap<>();

        // Prepare tags
        Set<String> tags = new HashSet<>(List.of("test", "example"));

        // Create release
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Render plain text
        String expectedRenderedText = DEFAULT_HEADLINE + " - " + DEFAULT_BODY + " - Contact: " + DEFAULT_CONTACT;
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify rendered text
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholder remains unchanged
        String templateWithUnknownPlaceholder = "{headline} - {body} - Contact: {contact} - {unknown}";
        templateId = Main.apiCreateTemplate("Test Template 2", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);
        String expectedRenderedTextWithUnknown = DEFAULT_HEADLINE + " - " + DEFAULT_BODY + " - Contact: " + DEFAULT_CONTACT + " - {unknown}";
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedTextWithUnknown, renderedTextWithUnknown);
    }

    @Test
    public void testUpdateField_LifecycleTransition_VersionHistory() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Prepare custom fields
        Map<String, String> customFields = new HashMap<>();

        // Prepare tags
        Set<String> tags = new HashSet<>(List.of("test", "example"));

        // Create release
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Update fields and verify version history
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial creation + 2 updates = 3 snapshots

        // Verify state transitions
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals(Main.State.REVIEW.name(), stateAfterSubmit);

        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), stateAfterPublish);

        // Verify updates are rejected after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempted Update");
        });
        String expectedMessage = "Release can not be modified in its current state: " + Main.State.PUBLISHED;
        assertEquals(expectedMessage, exception.getMessage());

        // Verify state transitions cannot proceed from wrong states
        Exception submitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        String expectedSubmitMessage = "Release can not transition from " + Main.State.PUBLISHED + " to SUBMIT.";
        assertEquals(expectedSubmitMessage, submitException.getMessage());

        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        String expectedPublishMessage = "Release can not transition from " + Main.State.PUBLISHED + " to PUBLISH.";
        assertEquals(expectedPublishMessage, publishException.getMessage());
    }

    @Test
    public void testSearchByAudienceTag() {
        // Prepare tags for the releases
        Set<String> tagsRelease1 = new HashSet<>(List.of("test", "example"));
        Set<String> tagsRelease2 = new HashSet<>(List.of("test", "demo"));
        Set<String> tagsRelease3 = new HashSet<>(List.of("sample"));

        // Prepare custom fields
        Map<String, String> customFields = new HashMap<>();

        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create releases
        String releaseId1 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tagsRelease1);
        String releaseId2 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tagsRelease2);
        String releaseId3 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tagsRelease3);

        // Perform search for OR (at least one matching tag)
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("test")), false);
        List<String> searchResultsOrWithMultipleTags = Main.apiSearchByAudience(new HashSet<>(List.of("test", "demo")), false);

        // Verify search results for OR
        assertTrue(searchResultsOr.containsAll(List.of(releaseId1, releaseId2)), "Search should return both releases with 'test' tag for OR");
        assertEquals(2, searchResultsOr.size(), "Search should return exactly two releases for OR");

        assertTrue(searchResultsOrWithMultipleTags.containsAll(List.of(releaseId1, releaseId2)), "Search should return both releases with 'test' or 'demo' tag for OR");
        assertEquals(2, searchResultsOrWithMultipleTags.size(), "Search should return exactly two releases for OR");

        // Perform search for AND (all tags must match)
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("test")), true);
        List<String> searchResultsAndWithMultipleTags = Main.apiSearchByAudience(new HashSet<>(List.of("test", "example")), true);

        // Verify search results for AND
        assertEquals(releaseId1, searchResultsAnd.get(0), "Search should return only release with 'test' tag for AND");
        assertEquals(1, searchResultsAnd.size(), "Search should return exactly one release for AND");

        assertEquals(releaseId1, searchResultsAndWithMultipleTags.get(0), "Search should return only release with 'test' and 'example' tags for AND");
        assertEquals(1, searchResultsAndWithMultipleTags.size(), "Search should return exactly one release for AND");
    }
}