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
        Set<String> tags = new HashSet<>(List.of("audience1", "audience2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = DEFAULT_HEADLINE + " " + DEFAULT_BODY + " " + DEFAULT_CONTACT;
        assertEquals(expectedText, renderedText);

        // Check unknown placeholders are unchanged
        String templateWithUnknownPlaceholder = DEFAULT_TEMPLATE_TEXT + " ${unknown}";
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateWithUnknownPlaceholderId, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        String expectedTextWithUnknownPlaceholder = DEFAULT_HEADLINE + " " + DEFAULT_BODY + " " + DEFAULT_CONTACT + " ${unknown}";
        assertEquals(expectedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("audience1", "audience2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial creation + 2 updates
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));

        // Submit (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update a published release
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        });
        assertEquals("Cannot update a published release", exception.getMessage());

        // Attempt to publish a draft
        String anotherReleaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);
        Exception submitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        assertEquals("Can only publish a reviewed release", submitException.getMessage());

        // Attempt to publish an already published release
        Exception republishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a reviewed release", republishException.getMessage());

        // Attempt to submit a reviewed release
        Exception resubmitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(anotherReleaseId);
        });
        assertEquals("Can only submit a draft release", resubmitException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("audience1", "audience2"));
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("audience2", "audience3"));
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("audience4"));
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", customFields3, templateId, tags3);

        // Search with AND semantics
        Set<String> andQueryTags = new HashSet<>(List.of("audience2", "audience3"));
        List<String> andResults = Main.apiSearchByAudience(andQueryTags, true);
        assertEquals(1, andResults.size());
        assertEquals(releaseId2, andResults.get(0));

        // Search with OR semantics
        Set<String> orQueryTags = new HashSet<>(List.of("audience1", "audience4"));
        List<String> orResults = Main.apiSearchByAudience(orQueryTags, false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId3));

        // No match
        Set<String> noMatchTags = new HashSet<>(List.of("nonexistent"));
        List<String> noMatchResults = Main.apiSearchByAudience(noMatchTags, false);
        assertEquals(0, noMatchResults.size());

        // Deterministic ordering
        Set<String> orderedQueryTags = new HashSet<>(List.of("audience2"));
        List<String> orderedResults = Main.apiSearchByAudience(orderedQueryTags, false);
        assertEquals(2, orderedResults.size());
        assertEquals(releaseId1, orderedResults.get(0));
        assertEquals(releaseId2, orderedResults.get(1));
    }
}