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
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Hello World");
        customFields.put("body", "This is a test.");
        customFields.put("contact", "contact@example.com");
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(
                "Hello World",
                "This is a test.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Hello World\nBody: This is a test.\nContact: contact@example.com", renderedText);

        // Check unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease(
                "Hello World",
                "This is a test.",
                "contact@example.com",
                customFields,
                unknownTemplateId,
                tags
        );
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Headline: Hello World\nBody: This is a test.\nContact: contact@example.com\nUnknown: ${unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Hello World");
        customFields.put("body", "This is a test.");
        customFields.put("contact", "contact@example.com");
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(
                "Hello World",
                "This is a test.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Ensure invalid transitions throw
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("headline", "Headline 1");
        customFields1.put("body", "Body 1");
        customFields1.put("contact", "Contact 1");
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                customFields1,
                templateId1,
                tags1
        );

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("headline", "Headline 2");
        customFields2.put("body", "Body 2");
        customFields2.put("contact", "Contact 2");
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                customFields2,
                templateId2,
                tags2
        );

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("headline", "Headline 3");
        customFields3.put("body", "Body 3");
        customFields3.put("contact", "Contact 3");
        Set<String> tags3 = new HashSet<>(List.of("tag1", "tag3"));
        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "Contact 3",
                customFields3,
                templateId1,
                tags3
        );

        // Search with AND semantics
        Set<String> andTags = new HashSet<>(List.of("tag1", "tag3"));
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(List.of(releaseId3), andResults);

        // Search with OR semantics
        Set<String> orTags = new HashSet<>(List.of("tag1", "tag3"));
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(List.of(releaseId1, releaseId3, releaseId2), orResults);
    }
}