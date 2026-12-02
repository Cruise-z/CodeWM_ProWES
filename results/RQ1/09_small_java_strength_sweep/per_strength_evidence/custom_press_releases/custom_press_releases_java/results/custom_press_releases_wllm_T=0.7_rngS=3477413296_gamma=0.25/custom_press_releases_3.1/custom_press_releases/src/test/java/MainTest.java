
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testApiCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Announcement";
        String templateText = "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release based on the template
        String headline = "New Product Launch";
        String body = "We are excited to announce our new product!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("date", "2023-12-31");
        Set<String> tags = new HashSet<>();
        tags.add("Launch");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the state is initially DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    void testLifecycleTransitionsAndUpdate() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Announcement", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String headline = "New Product Launch";
        String body = "We are excited to announce our new product!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Product Launch");
        Main.apiUpdateField(releaseId, "body", "Updated announcement!");
        Main.apiUpdateField(releaseId, "customField", "Additional info");

        // Submit the release from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updating in PUBLISHED state throws an exception
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update a release that is not in DRAFT or REVIEW state.", exception.getMessage());

        // Verify invalid transition throws an exception
        Main.resetInMemoryStore();
        String anotherTemplateId = Main.apiCreateTemplate("Update Test", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String anotherReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, anotherTemplateId, tags);
        Main.apiPublish(anotherReleaseId);
        Exception invalidSubmitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(anotherReleaseId);
        });
        assertEquals("Can only submit a release that is in DRAFT state.", invalidSubmitException.getMessage());
    }

    @Test
    void testApiSearchByAudience() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template1", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String templateId2 = Main.apiCreateTemplate("Template2", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String templateId3 = Main.apiCreateTemplate("Template3", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        String headline1 = "First Announcement";
        String body1 = "First body";
        String contact1 = "first@company.com";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("Launch");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);

        String headline2 = "Second Announcement";
        String body2 = "Second body";
        String contact2 = "second@company.com";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("Launch");
        tags2.add("Internal");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        String headline3 = "Third Announcement";
        String body3 = "Third body";
        String contact3 = "third@company.com";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("Internal");
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId3, tags3);

        // Search with OR semantics (default)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("Launch");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(resultsOr.containsAll(List.of(releaseId1, releaseId2)));

        // Search with AND semantics (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("Launch");
        searchTagsAnd.add("Internal");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId2), resultsAnd);

        // No matches
        Set<String> nonExistentTags = new HashSet<>();
        nonExistentTags.add("NonExistentTag");
        List<String> nonExistentResults = Main.apiSearchByAudience(nonExistentTags, false);
        assertTrue(nonExistentResults.isEmpty());
    }

    @Test
    void testApiRenderPlainText() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nDate: {{date}}\nLocation: {{location}}");
        String headline = "Product Launch";
        String body = "Our new product is here!";
        String contact = "sales@company.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("date", "2024-01-01");
        customFields.put("location", "San Francisco");
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Product Launch\nBody: Our new product is here!\nContact: sales@company.com\nDate: 2024-01-01\nLocation: San Francisco";
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholders = "Headline: {{headline}}\n{{unknown_placeholder}}";
        String templateIdWithUnknownPlaceholders = Main.apiCreateTemplate("TemplateWithUnknown", templateWithUnknownPlaceholders);
        String releaseIdWithUnknownPlaceholders = Main.apiCreateRelease(headline, body, contact, customFields, templateIdWithUnknownPlaceholders, tags);
        String renderedTextWithUnknownPlaceholders = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholders);
        String expectedTextWithUnknownPlaceholders = "Headline: Product Launch\n{{unknown_placeholder}}";
        assertEquals(expectedTextWithUnknownPlaceholders, renderedTextWithUnknownPlaceholders);
    }
}