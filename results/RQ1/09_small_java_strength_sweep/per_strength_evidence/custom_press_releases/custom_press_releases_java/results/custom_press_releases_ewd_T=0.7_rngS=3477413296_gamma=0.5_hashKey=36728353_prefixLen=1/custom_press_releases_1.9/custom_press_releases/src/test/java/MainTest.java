import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
    public void testCreateTemplateAndRenderPlainText() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1", "tag2"));

        // Render the plain text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact", renderedText);

        // Update a field and render again
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nTest Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1", "tag2"));

        // Check initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update a field in DRAFT state
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Submit the release to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Update should fail in REVIEW state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Publish the release to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Publish should fail in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("customField1", "Value1");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", customFields1, templateId, Set.of("tag1", "tag2"));

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("customField2", "Value2");

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", customFields2, templateId, Set.of("tag2", "tag3"));

        // Search with OR semantics
        List<String> releasesOr = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertTrue(releasesOr.containsAll(List.of(releaseId1, releaseId2)));

        // Search with AND semantics
        List<String> releasesAnd = Main.apiSearchByAudience(Set.of("tag2"), true);
        assertTrue(releasesAnd.containsAll(List.of(releaseId1, releaseId2)));

        List<String> releasesAnd2 = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertTrue(releasesAnd2.isEmpty());

        List<String> releasesAnd3 = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertTrue(releasesAnd3.containsAll(List.of(releaseId2)));
    }
}