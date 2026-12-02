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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraInfo", "Extra Information");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body. Contact us at test@example.com.", renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${unknownPlaceholder}, ${headline}, ${body}.";
        String unknownPlaceholderTemplateId = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        String unknownPlaceholderReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, unknownPlaceholderTemplateId, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(unknownPlaceholderReleaseId);
        assertEquals("Hello ${unknownPlaceholder}, Test Headline, Test Body.", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "Hello ${headline}, ${body}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Update the headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.store.releases.get(releaseId).headline);

        // Update the body
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals("Updated Body", Main.store.releases.get(releaseId).body);

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Ensure invalid transitions throw
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("tech", "news"));
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields, templateId1, tags1);

        Set<String> tags2 = new HashSet<>(List.of("sports", "news"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields, templateId2, tags2);

        Set<String> tags3 = new HashSet<>(List.of("entertainment", "movies"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields, templateId2, tags3);

        // Search with OR semantics (matchAll=false)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(List.of("news", "sports")), false);
        assertTrue(orResults.containsAll(List.of(releaseId1, releaseId2)));

        // Search with AND semantics (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(List.of("news", "sports")), true);
        assertEquals(List.of(releaseId2), andResults);

        // Ensure deterministic ordering
        List<String> orderedResults = Main.apiSearchByAudience(new HashSet<>(List.of("news")), false);
        assertEquals(List.of(releaseId1, releaseId2), orderedResults);
    }
}