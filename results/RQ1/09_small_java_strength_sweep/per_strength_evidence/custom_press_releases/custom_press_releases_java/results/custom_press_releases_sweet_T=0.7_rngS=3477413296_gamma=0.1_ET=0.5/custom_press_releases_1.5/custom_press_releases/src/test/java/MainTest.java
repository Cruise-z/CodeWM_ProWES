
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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{headline}} about {{body}}. Contact us at {{contact}}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is a Test Headline about Test Body. Contact us at contact@example.com.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Unknown Placeholder Template", "Hello {{unknown}}.");
        String unknownReleaseId = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "unknown@example.com", customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Hello {{unknown}}.", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Doe");
        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");
        tags.add("versioning");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "name", "Jane Smith");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Verify invalid transitions
        Exception submitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit from DRAFT state", submitException.getMessage());

        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish from REVIEW state", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields1, Main.apiCreateTemplate("Template1", "Text1"), tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields2, Main.apiCreateTemplate("Template2", "Text2"), tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");
        tags3.add("tag4");

        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields3, Main.apiCreateTemplate("Template3", "Text3"), tags3);

        // Search with matchAll=false (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");
        searchTagsOr.add("tag3");

        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), matchingReleasesOr);

        // Search with matchAll=true (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag2");
        searchTagsAnd.add("tag3");

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId2), matchingReleasesAnd);
    }
}