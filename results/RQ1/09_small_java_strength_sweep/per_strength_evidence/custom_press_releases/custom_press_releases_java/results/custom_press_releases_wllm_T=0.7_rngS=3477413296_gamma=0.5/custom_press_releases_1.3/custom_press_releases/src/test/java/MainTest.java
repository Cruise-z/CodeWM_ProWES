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
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Hello World");
        customFields.put("body", "This is a test body.");
        customFields.put("contact", "contact@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Hello World", "This is a test body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Hello World\nBody: This is a test body.\nContact: contact@example.com", renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        assertNotNull(unknownTemplateId);

        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease("Hello World", "This is a test body.", "contact@example.com", customFields, unknownTemplateId, tags);
        assertNotNull(releaseWithUnknownPlaceholderId);

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        assertEquals("Headline: Hello World\nBody: This is a test body.\nContact: contact@example.com\nUnknown: ${unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Initial Headline");
        customFields.put("body", "Initial Body");
        customFields.put("contact", "initial_contact@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial_contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Validate initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        // Validate versions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Attempt to publish an already published release (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Attempt to submit a non-draft release (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId2);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("headline", "Headline 1");
        customFields1.put("body", "Body 1");
        customFields1.put("contact", "contact1@example.com");

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("headline", "Headline 2");
        customFields2.put("body", "Body 2");
        customFields2.put("contact", "contact2@example.com");

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("headline", "Headline 3");
        customFields3.put("body", "Body 3");
        customFields3.put("contact", "contact3@example.com");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");
        tags3.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields3, templateId1, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), matchingReleasesOr);

        // Search with AND semantics (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertEquals(List.of(releaseId3), matchingReleasesAnd);
    }
}