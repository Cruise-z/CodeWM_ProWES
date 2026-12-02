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
        String templateName = "Test Template";
        String templateText = "Hello {{name}}, this is a {{greeting}} from {{company}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Welcome";
        String body = "We are excited to announce our new product!";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("greeting", "warm");
        customFields.put("company", "Tech Inc.");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("new_product");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render the plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is a warm greeting from Tech Inc.", renderedText);

        // Verify placeholders that are not found remain unchanged
        String templateTextWithUnknownPlaceholder = "Hello {{name}}, this is a {{greeting}} from {{unknown}}.";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", templateTextWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease(headline, body, contact, customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello John Doe, this is a warm greeting from {{unknown}}.", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello {{name}}, this is a {{greeting}} from {{company}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Welcome";
        String body = "We are excited to announce our new product!";
        String contact = "contact@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("greeting", "warm");
        customFields.put("company", "Tech Inc.");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("new_product");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Welcome");
        Main.apiUpdateField(releaseId, "body", "Updated announcement!");
        Main.apiUpdateField(releaseId, "custom_field", "custom_value");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update a published release (should fail)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update a release that is not in DRAFT or REVIEW state.", exception.getMessage());

        // Attempt to submit a published release (should fail)
        Exception submitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit a release that is in DRAFT state.", submitException.getMessage());

        // Attempt to publish a submitted release (should work)
        String anotherReleaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, new HashSet<>());
        Main.apiSubmit(anotherReleaseId);
        Main.apiPublish(anotherReleaseId);
        assertEquals("PUBLISHED", Main.apiGetState(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create some releases with different tags
        String templateName = "Test Template";
        String templateText = "Hello {{name}}, this is a {{greeting}} from {{company}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Release 1
        String headline1 = "First Announcement";
        String body1 = "First body";
        String contact1 = "contact@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("anniversary");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        // Release 2
        String headline2 = "Second Announcement";
        String body2 = "Second body";
        String contact2 = "contact@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tech");
        tags2.add("launch");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Release 3
        String headline3 = "Third Announcement";
        String body3 = "Third body";
        String contact3 = "contact@example.com";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("anniversary");
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search with OR (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tech");
        List<String> matchingIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchingIdsOr.contains(releaseId1));
        assertTrue(matchingIdsOr.contains(releaseId2));
        assertFalse(matchingIdsOr.contains(releaseId3));

        // Search with AND (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tech");
        searchTagsAnd.add("anniversary");
        List<String> matchingIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchingIdsAnd.contains(releaseId1));
        assertFalse(matchingIdsAnd.contains(releaseId2));
        assertFalse(matchingIdsAnd.contains(releaseId3));

        // Search with non-existent tag
        Set<String> nonExistentTags = new HashSet<>();
        nonExistentTags.add("non_existent_tag");
        List<String> nonExistentResults = Main.apiSearchByAudience(nonExistentTags, false);
        assertTrue(nonExistentResults.isEmpty());
    }
}