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
        tags.add("welcome");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is a warm greeting from Tech Inc.", renderedText);

        // Verify placeholders that do not exist are left unchanged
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
        tags.add("welcome");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Welcome");
        Main.apiUpdateField(releaseId, "body", "We are excited to announce our upcoming features!");
        Main.apiUpdateField(releaseId, "custom_field", "custom_value");

        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Verify invalid transitions
        String anotherReleaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, new HashSet<>());
        Main.apiPublish(anotherReleaseId); // Trying to publish directly from DRAFT should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        String templateName = "Test Template";
        String templateText = "Hello {{name}}, this is a {{greeting}} from {{company}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline1 = "First Announcement";
        String body1 = "First body text.";
        String contact1 = "contact1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        customFields1.put("greeting", "first");
        customFields1.put("company", "Alice Corp.");
        Set<String> tags1 = new HashSet<>();
        tags1.add("announcements");
        tags1.add("welcome");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Second Announcement";
        String body2 = "Second body text.";
        String contact2 = "contact2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        customFields2.put("greeting", "second");
        customFields2.put("company", "Bob Inc.");
        Set<String> tags2 = new HashSet<>();
        tags2.add("announcements");
        tags2.add("goodbye");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        String headline3 = "Third Announcement";
        String body3 = "Third body text.";
        String contact3 = "contact3@example.com";
        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Charlie");
        customFields3.put("greeting", "third");
        customFields3.put("company", "Charlie Ltd.");
        Set<String> tags3 = new HashSet<>();
        tags3.add("welcome");
        tags3.add("goodbye");
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("announcements");
        searchTagsOr.add("welcome");
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), matchingReleaseIdsOr);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("welcome");
        searchTagsAnd.add("goodbye");
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId3), matchingReleaseIdsAnd);
    }
}