import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Initialize the in-memory store before each test
        Main.main(new String[]{});
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello, ${name}!");
        
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");
        Set<String> tags = new HashSet<>();
        tags.add("greeting");
        String releaseId = Main.apiCreateRelease("Welcome!", "Welcome to our service.", "support@example.com", customFields, templateId, tags);

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, World!", renderedText, "Rendered text should substitute placeholders correctly");

        // Unknown placeholders should remain unchanged
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Unknown Placeholder Template", "Greetings, ${unknown}!");
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Greetings!", "Greetings to everyone.", "support@example.com", new HashMap<>(), templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Greetings, ${unknown}!", renderedTextWithUnknownPlaceholder, "Unknown placeholders should remain unchanged");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello, ${name}!");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");
        Set<String> tags = new HashSet<>();
        tags.add("greeting");
        String releaseId = Main.apiCreateRelease("Welcome!", "Welcome to our service.", "support@example.com", customFields, templateId, tags);

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size(), "There should be two versions after an update");
        assertEquals(List.of(0, 1), versionNumbers, "Version numbers should be 0 and 1");

        // Attempt to update the release in PUBLISHED state
        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"),
                "Updates should be rejected in PUBLISHED state");

        // Attempt to publish from incorrect states
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Default Template", "Hello, ${name}!");
        releaseId = Main.apiCreateRelease("Welcome!", "Welcome to our service.", "support@example.com", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId),
                "Should not be able to publish directly from DRAFT state");

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId), "State should be PUBLISHED after publishing");
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        Set<String> tags3 = new HashSet<>(List.of("tag3"));

        String releaseId1 = Main.apiCreateTemplate("Default Template", "Hello, ${name}!");
        Main.apiCreateRelease("Release 1", "Description 1", "support@example.com", new HashMap<>(), releaseId1, tags1);
        String releaseId2 = Main.apiCreateTemplate("Default Template", "Hello, ${name}!");
        Main.apiCreateRelease("Release 2", "Description 2", "support@example.com", new HashMap<>(), releaseId2, tags2);
        String releaseId3 = Main.apiCreateTemplate("Default Template", "Hello, ${name}!");
        Main.apiCreateRelease("Release 3", "Description 3", "support@example.com", new HashMap<>(), releaseId3, tags3);

        // Search for releases with AND semantics
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        assertEquals(List.of("release-1"), matchingReleaseIdsAnd, "Only release-1 should match both tags with AND semantics");

        // Search for releases with OR semantics
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag3")), false);
        assertEquals(List.of("release-0", "release-1", "release-2"), matchingReleaseIdsOr, "All releases should match with at least one tag with OR semantics");

        // Search for releases with no matches
        List<String> matchingReleaseIdsNoMatch = Main.apiSearchByAudience(new HashSet<>(List.of("tag4")), false);
        assertEquals(List.of(), matchingReleaseIdsNoMatch, "No releases should match the non-existent tag with OR semantics");

        List<String> matchingReleaseIdsNoMatchAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag4")), true);
        assertEquals(List.of(), matchingReleaseIdsNoMatchAnd, "No releases should match the non-existent tag with AND semantics");

        // Search for releases with all tags
        List<String> matchingReleaseIdsAllTags = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2", "tag3")), true);
        assertEquals(List.of("release-1"), matchingReleaseIdsAllTags, "Only release-1 should match all tags with AND semantics");

        // Search for releases with no specified tags
        List<String> matchingReleaseIdsNoTags = Main.apiSearchByAudience(new HashSet<>(), false);
        assertEquals(List.of("release-0", "release-1", "release-2"), matchingReleaseIdsNoTags, "All releases should match when no tags are specified with OR semantics");

        List<String> matchingReleaseIdsNoTagsAnd = Main.apiSearchByAudience(new HashSet<>(), true);
        assertEquals(List.of("release-0", "release-1", "release-2"), matchingReleaseIdsNoTagsAnd, "All releases should match when no tags are specified with AND semantics");
    }
}