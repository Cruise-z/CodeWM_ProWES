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
        customFields.put("customField1", "Value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String expectedOutput = "Headline: Test Headline, Body: Test Body, Contact: Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Check unknown placeholders are unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Unknown: {{unknown}}";
        String updatedTemplateId = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholder = Main.apiCreateRelease(headline, body, contact, customFields, updatedTemplateId, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholder);
        String expectedOutputWithUnknownPlaceholder = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Unknown: {{unknown}}";
        assertEquals(expectedOutputWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("initialTag");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField1", "Updated Value1");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update published release should throw exception
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update a published release.", exception.getMessage());

        // Attempt to publish from draft should throw exception
        String anotherReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        Main.apiSubmit(anotherReleaseId);
        Main.apiPublish(anotherReleaseId);
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        assertEquals("Can only publish a reviewed release.", publishException.getMessage());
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
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        // Create second release
        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Create third release
        String headline3 = "Headline 3";
        String body3 = "Body 3";
        String contact3 = "Contact 3";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search with OR semantics (matchAll = false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag2");
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));
        assertFalse(searchResultsOr.contains(releaseId3));

        // Search with AND semantics (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId3));
    }
}