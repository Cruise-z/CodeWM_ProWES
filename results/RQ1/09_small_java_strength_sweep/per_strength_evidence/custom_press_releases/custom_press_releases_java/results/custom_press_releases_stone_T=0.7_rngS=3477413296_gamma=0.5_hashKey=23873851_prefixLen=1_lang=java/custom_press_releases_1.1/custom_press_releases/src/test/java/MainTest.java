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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\n{customField}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("audience1", "audience2"));

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nCustom Value", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{headline}\n{unknownPlaceholder}";
        String templateId2 = Main.apiCreateTemplate("Test Template 2", templateWithUnknownPlaceholder);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2", new HashMap<>(), templateId2, Set.of("audience1"));
        String renderedText2 = Main.apiRenderPlainText(releaseId2);
        assertEquals("Test Headline 2\n{unknownPlaceholder}", renderedText2);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release using the template
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, Set.of("audience1"));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update a published release
        Exception exception = assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Attempted Update"));
        assertEquals("Cannot update a published release.", exception.getMessage());

        // Attempt to publish an already published release
        Exception publishException = assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("Can only publish a reviewed release.", publishException.getMessage());

        // Attempt to submit a published release
        Exception submitException = assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertEquals("Can only submit a draft release.", submitException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Test Template 1", "{headline}");
        String templateId2 = Main.apiCreateTemplate("Test Template 2", "{headline}");

        // Create releases with different tags
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), templateId1, Set.of("audience1", "audience2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), templateId2, Set.of("audience2", "audience3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", new HashMap<>(), templateId1, Set.of("audience1"));

        // Search with AND semantics (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("audience1", "audience2"));
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId1), resultsAnd);

        // Search with OR semantics (matchAll = false)
        Set<String> searchTagsOr = new HashSet<>(List.of("audience2", "audience3"));
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), resultsOr);

        // Search with non-matching tags
        Set<String> searchTagsNonMatch = new HashSet<>(List.of("audience4"));
        List<String> resultsNonMatch = Main.apiSearchByAudience(searchTagsNonMatch, false);
        assertTrue(resultsNonMatch.isEmpty());

        // Search with multiple matches
        Set<String> searchTagsMultiple = new HashSet<>(List.of("audience1"));
        List<String> resultsMultiple = Main.apiSearchByAudience(searchTagsMultiple, false);
        assertEquals(List.of(releaseId1, releaseId3), resultsMultiple);
    }
}