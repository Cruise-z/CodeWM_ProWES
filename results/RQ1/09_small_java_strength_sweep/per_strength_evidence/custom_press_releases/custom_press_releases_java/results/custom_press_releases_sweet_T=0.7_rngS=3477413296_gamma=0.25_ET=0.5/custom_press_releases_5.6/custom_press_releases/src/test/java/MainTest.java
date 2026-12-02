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
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom: {{custom_field}}");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");

        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);

        // Render the plaintext of the release
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify placeholders are correctly substituted
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: Example Contact\nCustom: Custom Value", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}\n{{unknown_placeholder}}";
        Main.apiUpdateField(releaseId, "body", templateWithUnknownPlaceholder);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\n{{unknown_placeholder}}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify versions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Verify invalid transitions
        Main.resetInMemoryStore();
        releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        // Create some releases with different tags
        Map<String, String> customFieldsRelease1 = new HashMap<>();
        Set<String> tagsRelease1 = new HashSet<>();
        tagsRelease1.add("tech");
        tagsRelease1.add("news");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFieldsRelease1, templateId1, tagsRelease1);

        Map<String, String> customFieldsRelease2 = new HashMap<>();
        Set<String> tagsRelease2 = new HashSet<>();
        tagsRelease2.add("tech");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFieldsRelease2, templateId2, tagsRelease2);

        Map<String, String> customFieldsRelease3 = new HashMap<>();
        Set<String> tagsRelease3 = new HashSet<>();
        tagsRelease3.add("news");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFieldsRelease3, templateId1, tagsRelease3);

        // Verify OR (matchAll=false) search
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tech");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), matchingReleasesOr);

        // Verify AND (matchAll=true) search
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tech");
        searchTagsAnd.add("news");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId1), matchingReleasesAnd);
    }
}