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
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Hello World", "This is a test.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Hello World\nBody: This is a test.\nContact: contact@example.com", renderedText);

        // Verify placeholder substitution, unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}");
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Hello World", "This is a test.", "contact@example.com", customFields, templateWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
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
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Hello World", "This is a test.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update headline/body/contact to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial + 3 updates

        // Submit (DRAFT->REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish (REVIEW->PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify invalid transitions throw
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));

        // Verify updates are rejected in PUBLISHED
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("headline", "Hello World 1");
        customFields1.put("body", "This is a test 1.");
        customFields1.put("contact", "contact1@example.com");
        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("example");

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("headline", "Hello World 2");
        customFields2.put("body", "This is a test 2.");
        customFields2.put("contact", "contact2@example.com");
        Set<String> tags2 = new HashSet<>();
        tags2.add("example");
        tags2.add("sample");

        String releaseId1 = Main.apiCreateRelease("Hello World 1", "This is a test 1.", "contact1@example.com", customFields1, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Hello World 2", "This is a test 2.", "contact2@example.com", customFields2, templateId2, tags2);

        // Verify OR (matchAll=false) returns any with overlapping tags
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("test", "sample")), false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));

        // Verify AND (matchAll=true) returns only those containing all requested tags
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("test", "example")), true);
        assertTrue(matchingReleasesAnd.contains(releaseId1));
        assertFalse(matchingReleasesAnd.contains(releaseId2));

        // Ensure deterministic ordering
        assertEquals(List.of(releaseId1), matchingReleasesAnd);
    }
}