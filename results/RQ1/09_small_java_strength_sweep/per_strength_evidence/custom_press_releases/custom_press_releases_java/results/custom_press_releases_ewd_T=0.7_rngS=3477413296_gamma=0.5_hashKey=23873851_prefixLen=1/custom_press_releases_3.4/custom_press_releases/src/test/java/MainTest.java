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
    private static final String DEFAULT_CONTACT = "default@example.com";
    private static final String DEFAULT_TEMPLATE_NAME = "Default Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "{headline} - {body} - Contact {contact}";

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("audience1", "audience2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Render plain-text and verify placeholder substitution
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = DEFAULT_HEADLINE + " - " + DEFAULT_BODY + " - Contact " + DEFAULT_CONTACT;
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{unknown} - {headline} - {body}";
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateWithUnknownPlaceholderId, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        String expectedTextWithUnknownPlaceholder = "{unknown} - " + DEFAULT_HEADLINE + " - " + DEFAULT_BODY;
        assertEquals(expectedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("audience1", "audience2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial, after headline update, after body update

        // Attempt to publish from draft directly (should fail)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertTrue(exception.getMessage().contains("Illegal state transition."));

        // Submit (DRAFT->REVIEW) then Publish (REVIEW->PUBLISHED)
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), stateAfterPublish);

        // Attempt to update after publishing (should fail)
        Exception publishedUpdateException = assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "updated@example.com"));
        assertTrue(publishedUpdateException.getMessage().contains("Cannot update a published release."));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create releases with different sets of tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("audience1", "audience2"));
        String releaseId1 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("audience2", "audience3"));
        String releaseId2 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashSet<>();
        Set<String> tags3 = new HashSet<>(List.of("audience4", "audience5"));
        String releaseId3 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields3, templateId, tags3);

        // Perform OR (matchAll=false) search
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience4")), false);
        assertEquals(2, searchResultsOr.size()); // releaseId1 and releaseId3 should match
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId3));

        // Perform AND (matchAll=true) search
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("audience2")), true);
        assertEquals(2, searchResultsAnd.size()); // releaseId1 and releaseId2 should match
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertTrue(searchResultsAnd.contains(releaseId2));
    }
}