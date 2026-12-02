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
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, unknownTemplateId, Set.of("audience1"));
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Test Headline\n{unknownPlaceholder}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("audience1"));

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "{headline}\n{body}\nContact: {contact}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "{headline}\n{body}\nContact: {contact}");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId1, Set.of("tagA", "tagB"));

        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId2, Set.of("tagB", "tagC"));

        // Search with OR semantics (matchAll=false)
        List<String> orResults = Main.apiSearchByAudience(Set.of("tagA", "tagC"), false);
        assertEquals(List.of(releaseId1, releaseId2), orResults);

        // Search with AND semantics (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(Set.of("tagA", "tagB"), true);
        assertEquals(List.of(releaseId1), andResults);

        // Search with no matches
        List<String> noMatchResults = Main.apiSearchByAudience(Set.of("tagX"), false);
        assertTrue(noMatchResults.isEmpty());
    }
}