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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${description}.");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("description", "test");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test.", renderedText);

        // Check that unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "unknown@example.com", customFields, unknownTemplateId, new HashSet<>());
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Hello ${unknown}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "Template Text");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");

        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "customValue");

        // Check versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to submit a published release
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish a draft directly
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "contact@example.com", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");

        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("news");

        Set<String> tags3 = new HashSet<>();
        tags3.add("entertainment");

        String templateId = Main.apiCreateTemplate("Search Template", "Search Template Text");

        String releaseId1 = Main.apiCreateRelease("Tech News", "Tech News Body", "contact@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Sports News", "Sports News Body", "contact@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Entertainment News", "Entertainment News Body", "contact@example.com", new HashMap<>(), templateId, tags3);

        // Search with AND semantics (matchAll=true)
        Set<String> andTags = new HashSet<>();
        andTags.add("news");
        andTags.add("tech");
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(List.of(releaseId1), andResults);

        // Search with OR semantics (matchAll=false)
        Set<String> orTags = new HashSet<>();
        orTags.add("news");
        orTags.add("entertainment");
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));
        assertEquals(3, orResults.size());

        // Search with non-existent tags
        Set<String> nonExistentTags = new HashSet<>();
        nonExistentTags.add("fiction");
        List<String> nonExistentResults = Main.apiSearchByAudience(nonExistentTags, true);
        assertTrue(nonExistentResults.isEmpty());
    }
}