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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Verify the release was created correctly
        assertNotNull(releaseId);
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body. Contact us at contact@example.com.", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(2, versionNumbers.get(1).intValue());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId, tags2);

        // Search for releases with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience3")), false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search for releases with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience2")), true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId1, resultsAnd.get(0));
    }
}