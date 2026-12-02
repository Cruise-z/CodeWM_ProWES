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
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Extra: {{extra}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Extra Information");
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain-text
        String expectedOutput = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Extra: Extra Information";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}, Body: {{body}}, Unknown: {{unknown}}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Test Template With Unknown", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease(headline, body, contact, customFields, templateIdWithUnknown, tags);
        String expectedOutputWithUnknown = "Headline: Test Headline, Body: Test Body, Unknown: {{unknown}}";
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals(expectedOutputWithUnknown, renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create release
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial snapshot + 3 updates

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempted Update");
        });
        assertEquals("Cannot update fields after publication.", exception.getMessage());

        // Attempt to publish from wrong state
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish from REVIEW state.", exception.getMessage());

        // Attempt to submit from wrong state
        Main.apiSubmit(releaseId);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit from DRAFT state.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        Map<String, String> emptyCustomFields = new HashMap<>();

        Set<String> tagsRelease1 = new HashSet<>(List.of("test", "example"));
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", emptyCustomFields, templateId, tagsRelease1);

        Set<String> tagsRelease2 = new HashSet<>(List.of("test", "unique"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", emptyCustomFields, templateId, tagsRelease2);

        Set<String> tagsRelease3 = new HashSet<>(List.of("different", "example"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", emptyCustomFields, templateId, tagsRelease3);

        // Search with OR (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("test", "unique"));
        List<String> matchedReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, matchedReleasesOr.size()); // All releases contain at least one of the tags

        // Search with AND (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("test", "example"));
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchedReleasesAnd.size()); // Only releaseId1 contains all of the tags
        assertTrue(matchedReleasesAnd.contains(releaseId1));
    }
}