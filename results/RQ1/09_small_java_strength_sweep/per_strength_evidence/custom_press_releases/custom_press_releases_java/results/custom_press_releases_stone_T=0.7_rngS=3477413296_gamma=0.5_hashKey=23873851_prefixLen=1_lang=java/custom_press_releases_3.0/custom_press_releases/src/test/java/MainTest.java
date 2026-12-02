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

        // Verify unknown placeholders are unchanged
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
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempted Update");
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        Map<String, String> emptyCustomFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", emptyCustomFields, templateId, new HashSet<>(List.of("test")));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", emptyCustomFields, templateId, new HashSet<>(List.of("test", "example")));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", emptyCustomFields, templateId, new HashSet<>(List.of("example")));

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("test"));
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertFalse(matchingReleasesOr.contains(releaseId3));

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("test", "example"));
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchingReleasesAnd.contains(releaseId2));
        assertFalse(matchingReleasesAnd.contains(releaseId1));
        assertFalse(matchingReleasesAnd.contains(releaseId3));
    }
}