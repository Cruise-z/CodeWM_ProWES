import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! Contact us at ${contact} for more info.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("contact", "alice@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("technology");
        tags.add("innovation");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! Contact us at alice@example.com for more info.", renderedText);

        // Verify placeholder substitution and unknown placeholders remain unchanged
        String unchangedPlaceholdersTemplate = "Hello, ${unknown}! Contact us at ${contact} for more info.";
        String unchangedTemplateId = Main.apiCreateTemplate("Unchanged Placeholders", unchangedPlaceholdersTemplate);
        String unchangedReleaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, unchangedTemplateId, tags);
        String unchangedRenderedText = Main.apiRenderPlainText(unchangedReleaseId);
        assertEquals("Hello, ${unknown}! Contact us at alice@example.com for more info.", unchangedRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        Set<String> tags = new HashSet<>();
        tags.add("technology");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is a test body.", "contact@example.com", customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        // Submit release (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial snapshot + 2 updates

        // Verify updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in published state.", exception.getMessage());

        // Verify invalid transitions throw exceptions
        Exception invalidSubmitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Cannot submit a published release.", invalidSubmitException.getMessage());

        Exception invalidPublishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish from REVIEW state.", invalidPublishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        Set<String> tags1 = new HashSet<>();
        tags1.add("technology");
        tags1.add("innovation");

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = new HashSet<>();
        tags2.add("innovation");

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Charlie");
        Set<String> tags3 = new HashSet<>();
        tags3.add("finance");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is a test body 1.", "contact1@example.com", customFields1, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is a test body 2.", "contact2@example.com", customFields2, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "This is a test body 3.", "contact3@example.com", customFields3, templateId, tags3);

        // OR (matchAll=false) search
        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("innovation");

        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(2, matchingReleasesOr.size()); // Should match releaseId1 and releaseId2

        // AND (matchAll=true) search
        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("technology");
        searchTags2.add("innovation");

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(1, matchingReleasesAnd.size()); // Should match only releaseId1

        // Empty tags search should return all releases
        List<String> allReleases = Main.apiSearchByAudience(new HashSet<>(), false);
        assertEquals(3, allReleases.size()); // Should match all releaseId1, releaseId2, and releaseId3

        // Search with no matching tags should return no results
        Set<String> nonMatchingTags = new HashSet<>();
        nonMatchingTags.add("healthcare");

        List<String> nonMatchingReleases = Main.apiSearchByAudience(nonMatchingTags, false);
        assertEquals(0, nonMatchingReleases.size()); // Should match no releases
    }
}