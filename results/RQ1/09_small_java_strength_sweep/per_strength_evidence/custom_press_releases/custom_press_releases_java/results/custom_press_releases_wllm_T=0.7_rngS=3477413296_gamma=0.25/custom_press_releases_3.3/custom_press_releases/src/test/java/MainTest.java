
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
        String templateText = "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom Field: {{custom_field}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release using the template
        String headline = "New Product Launch";
        String body = "We are excited to announce our new product!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Special Offer Inside!");
        String templateIdUsed = templateId;
        Set<String> tags = new HashSet<>();
        tags.add("Launch");
        tags.add("Product");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateIdUsed, tags);
        assertNotNull(releaseId);
    }

    @Test
    void testApiUpdateFieldAndLifecycle() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Announcement", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom Field: {{custom_field}}");
        String headline = "New Product Launch";
        String body = "We are excited to announce our new product!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Special Offer Inside!");
        Set<String> tags = new HashSet<>();
        tags.add("Launch");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update the body and check version snapshotting
        Main.apiUpdateField(releaseId, "body", "Updated description with new features.");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), state);
    }

    @Test
    void testApiRenderPlainText() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Announcement", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom Field: {{custom_field}}");
        String headline = "New Product Launch";
        String body = "We are excited to announce our new product!";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Special Offer Inside!");
        Set<String> tags = new HashSet<>();
        tags.add("Launch");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render the plaintext version
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: New Product Launch\nBody: We are excited to announce our new product!\nContact: info@example.com\nCustom Field: Special Offer Inside!";
        assertEquals(expectedText, renderedText);
    }

    @Test
    void testApiSearchByAudience() {
        // Create multiple releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template1", "Content for Template1");
        String templateId2 = Main.apiCreateTemplate("Template2", "Content for Template2");
        String templateId3 = Main.apiCreateTemplate("Template3", "Content for Template3");

        String headline1 = "Headline1";
        String body1 = "Body1";
        String contact1 = "contact1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("Launch");
        tags1.add("Product");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);

        String headline2 = "Headline2";
        String body2 = "Body2";
        String contact2 = "contact2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("Launch");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        String headline3 = "Headline3";
        String body3 = "Body3";
        String contact3 = "contact3";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("Product");
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId3, tags3);

        // Search with OR (false) condition
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("Launch");
        List<String> matchedReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchedReleasesOr.containsAll(List.of(releaseId1, releaseId2, releaseId3)));

        // Search with AND (true) condition
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("Launch");
        searchTagsAnd.add("Product");
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchedReleasesAnd.containsAll(List.of(releaseId1)));
        assertFalse(matchedReleasesAnd.containsAll(List.of(releaseId2, releaseId3)));
    }
}