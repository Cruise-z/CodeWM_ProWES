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
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline}\n{body}\nContact: {contact}\n{customField}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Validate template creation
        assertNotNull(templateId, "Template ID should not be null");

        // Create release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "test@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId, "Release ID should not be null");

        // Render plain text
        String expectedRenderedText = "Test Headline\nTest Body\nContact: test@example.com\nCustom Value";
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Validate rendered text
        assertEquals(expectedRenderedText, renderedText, "Rendered text does not match expected output");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline}\n{body}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Validate template creation
        assertNotNull(templateId, "Template ID should not be null");

        // Create release
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("initial");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Validate release creation
        assertNotNull(releaseId, "Release ID should not be null");

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Validate state transitions
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW", "Release state after submission should be REVIEW");
        
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED", "Release state after publishing should be PUBLISHED");

        // Validate that further updates are rejected
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Validate version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size(), "There should be two versions: initial and updated");
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline}\n{body}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Validate template creation
        assertNotNull(templateId, "Template ID should not be null");

        // Create releases with different tags
        String headline1 = "Release 1";
        String body1 = "This is release 1";
        String contact1 = "contact1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("feature", "beta"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Release 2";
        String body2 = "This is release 2";
        String contact2 = "contact2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("beta", "stable"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Validate release creations
        assertNotNull(releaseId1, "Release ID 1 should not be null");
        assertNotNull(releaseId2, "Release ID 2 should not be null");

        // Perform OR search (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("beta", "alpha"));
        List<String> matchedReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchedReleasesOr.contains(releaseId1), "Release 1 should match OR search");
        assertTrue(matchedReleasesOr.contains(releaseId2), "Release 2 should match OR search");
        assertEquals(2, matchedReleasesOr.size(), "There should be two releases matched by OR search");

        // Perform AND search (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("beta", "stable"));
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchedReleasesAnd.contains(releaseId2), "Release 2 should match AND search");
        assertFalse(matchedReleasesAnd.contains(releaseId1), "Release 1 should not match AND search");
        assertEquals(1, matchedReleasesAnd.size(), "There should be one release matched by AND search");
    }
}