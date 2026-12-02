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
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Attempt to publish a draft release
        String anotherReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create first release
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        // Create second release
        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Create third release
        String headline3 = "Headline 3";
        String body3 = "Body 3";
        String contact3 = "Contact 3";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("tag3", "tag4"));
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>(List.of("tag1", "tag3"));
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, searchResultsOr.size());

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>(List.of("tag2", "tag3"));
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, searchResultsAnd.size());
        assertTrue(searchResultsAnd.contains(releaseId2));
    }
}