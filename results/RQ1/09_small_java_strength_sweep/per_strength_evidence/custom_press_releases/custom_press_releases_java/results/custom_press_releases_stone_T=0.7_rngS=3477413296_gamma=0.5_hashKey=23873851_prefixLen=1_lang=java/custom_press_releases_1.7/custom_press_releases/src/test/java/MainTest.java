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
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "customValue1");
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Test Headline, Body: Test Body, Contact: Test Contact";
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Unknown: {{unknown}}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Test Template with Unknown", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease(headline, body, contact, customFields, templateIdWithUnknown, tags);
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        String expectedTextWithUnknown = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Unknown: {{unknown}}";
        assertEquals(expectedTextWithUnknown, renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Initial state
        String initialState = Main.apiGetState(releaseId);
        assertEquals(State.DRAFT.name(), initialState);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Submit for review
        Main.apiSubmit(releaseId);
        String afterSubmitState = Main.apiGetState(releaseId);
        assertEquals(State.REVIEW.name(), afterSubmitState);

        // Publish
        Main.apiPublish(releaseId);
        String afterPublishState = Main.apiGetState(releaseId);
        assertEquals(State.PUBLISHED.name(), afterPublishState);

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Attempt to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        // Attempt to publish an already published release
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Attempt to publish a draft directly
        String anotherReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        Set<String> tags3 = new HashSet<>(List.of("tag4"));

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields, templateId, tags3);

        // Search with OR semantics
        List<String> searchOrResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertTrue(searchOrResults.contains(releaseId1));
        assertTrue(searchOrResults.contains(releaseId2));
        assertFalse(searchOrResults.contains(releaseId3));

        // Search with AND semantics
        List<String> searchAndResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        assertTrue(searchAndResults.contains(releaseId2));
        assertFalse(searchAndResults.contains(releaseId1));
        assertFalse(searchAndResults.contains(releaseId3));
    }
}