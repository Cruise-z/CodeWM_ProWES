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
    private static final String DEFAULT_CONTACT = "contact@example.com";
    private static final String DEFAULT_TEMPLATE_NAME = "Default Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "{{headline}} - {{body}} - Contact: {{contact}} - {{customField}}";

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Verify rendered plain-text
        String expectedRenderedText = DEFAULT_HEADLINE + " - " + DEFAULT_BODY + " - Contact: " + DEFAULT_CONTACT + " - Custom Value";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholder remains unchanged
        String templateWithUnknownPlaceholder = "{{unknownPlaceholder}} - " + DEFAULT_TEMPLATE_TEXT;
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateIdWithUnknownPlaceholder, tags);
        String expectedRenderedTextWithUnknownPlaceholder = "{{unknownPlaceholder}} - " + expectedRenderedText;
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals(expectedRenderedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Verify initial state and version
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "customField", "Updated Custom Value");

        // Verify new state and version
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Attempt to publish in DRAFT state
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertTrue(exception.getMessage().contains("Illegal state transition"));

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update in PUBLISHED state
        Exception publishedUpdateException = assertThrows(UnsupportedOperationException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
        assertTrue(publishedUpdateException.getMessage().contains("Release is already published."));

        // Attempt to publish again
        Exception republishException = assertThrows(UnsupportedOperationException.class, () -> Main.apiPublish(releaseId));
        assertTrue(republishException.getMessage().contains("Release is already published."));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create first release
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId1 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields1, templateId, tags1);

        // Create second release
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        String releaseId2 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields2, templateId, tags2);

        // Search with OR (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("tag2"));
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));
        assertEquals(2, resultOr.size());

        // Search with AND (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("tag2", "tag3"));
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(resultAnd.contains(releaseId2));
        assertFalse(resultAnd.contains(releaseId1));
        assertEquals(1, resultAnd.size());

        // Search with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>(List.of("nonExistingTag"));
        List<String> resultNonExisting = Main.apiSearchByAudience(searchTagsNonExisting, false);
        assertTrue(resultNonExisting.isEmpty());

        // Search with multiple non-existing tags
        Set<String> searchTagsMultipleNonExisting = new HashSet<>(List.of("nonExistingTag1", "nonExistingTag2"));
        List<String> resultMultipleNonExisting = Main.apiSearchByAudience(searchTagsMultipleNonExisting, false);
        assertTrue(resultMultipleNonExisting.isEmpty());

        // Search with mixed existing and non-existing tags (OR)
        Set<String> searchTagsMixedOr = new HashSet<>(List.of("tag2", "nonExistingTag"));
        List<String> resultMixedOr = Main.apiSearchByAudience(searchTagsMixedOr, false);
        assertTrue(resultMixedOr.contains(releaseId1));
        assertTrue(resultMixedOr.contains(releaseId2));
        assertEquals(2, resultMixedOr.size());

        // Search with mixed existing and non-existing tags (AND)
        Set<String> searchTagsMixedAnd = new HashSet<>(List.of("tag2", "nonExistingTag"));
        List<String> resultMixedAnd = Main.apiSearchByAudience(searchTagsMixedAnd, true);
        assertTrue(resultMixedAnd.isEmpty());
    }
}