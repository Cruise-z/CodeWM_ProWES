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
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom: ${customField}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "Contact Info", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Sample Headline\nBody: Sample Body\nContact: Contact Info\nCustom: Custom Value", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Submit the release
        Main.apiSubmit(releaseId);

        // Verify versioning after submission
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Attempt to update after submission should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));

        // Publish the release
        Main.apiPublish(releaseId);

        // Attempt to update after publishing should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Verify final state
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template A", "Content A");
        String templateId2 = Main.apiCreateTemplate("Template B", "Content B");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");
        tags3.add("tag4");

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields, templateId1, tags3);

        // Search for releases with OR semantics (matchAll = false)
        List<String> orSearchResults = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(orSearchResults.contains(releaseId1));
        assertTrue(orSearchResults.contains(releaseId2));
        assertFalse(orSearchResults.contains(releaseId3));

        // Search for releases with AND semantics (matchAll = true)
        List<String> andSearchResults = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertTrue(andSearchResults.contains(releaseId1));
        assertFalse(andSearchResults.contains(releaseId2));
        assertFalse(andSearchResults.contains(releaseId3));
    }
}