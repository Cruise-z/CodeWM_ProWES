
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testFullLifecycleWithRenderingAndTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{HEADLINE}} - Contact us at {{CONTACT}} - Details: {{BODY}}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("FIELD1", "Value1");
        Set<String> tags = new HashSet<>();
        tags.add("Technology");
        tags.add("Software");

        String releaseId = Main.apiCreateRelease("Amazing Press Release Headline", "Detailed description of the release.", "contact@example.com", customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated detailed description.");
        Main.apiUpdateField(releaseId, "contact", "updated.contact@example.com");

        // Verify updated version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 3);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify render output
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Updated Headline - Contact us at updated.contact@example.com - Details: Updated detailed description.");

        // Verify search by tags with matchAll=false
        List<String> searchResultsFalse = Main.apiSearchByAudience(tags, false);
        assertEquals(searchResultsFalse.size(), 1);
        assertTrue(searchResultsFalse.contains(releaseId));

        // Verify search by tags with matchAll=true
        List<String> searchResultsTrue = Main.apiSearchByAudience(tags, true);
        assertEquals(searchResultsTrue.size(), 1);
        assertTrue(searchResultsTrue.contains(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{HEADLINE}} - Contact us at {{CONTACT}} - Details: {{BODY}}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("Technology");

        String releaseId = Main.apiCreateRelease("Amazing Press Release Headline", "Detailed description of the release.", "contact@example.com", customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Cannot publish directly from DRAFT to PUBLISHED
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Cannot transition back to DRAFT from REVIEW
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));

        // Publish from REVIEW
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Cannot update once PUBLISHED
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testInvalidInputValidation() {
        // Template creation checks
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateTemplate("", "Some template text"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateTemplate("Example", ""));

        // Release creation checks
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("Technology");

        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Detailed description of the release.", "contact@example.com", customFields, "T1", tags));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Amazing Press Release Headline", "", "contact@example.com", customFields, "T1", tags));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Amazing Press Release Headline", "Detailed description of the release.", "", customFields, "T1", tags));

        // Update field checks
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{HEADLINE}} - Contact us at {{CONTACT}} - Details: {{BODY}}");
        String releaseId = Main.apiCreateRelease("Amazing Press Release Headline", "Detailed description of the release.", "contact@example.com", customFields, templateId, tags);

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", ""));
    }
}