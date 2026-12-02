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
        // Initialize the in-memory store for each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello, {name}! This is a {event}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");
        customFields.put("event", "Test Event");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("test");
        String releaseId = Main.apiCreateRelease("Welcome!", "Join us for an exciting event.", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify the rendered text
        assertEquals("Hello, World! This is a Test Event.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Simple template.");

        // Create a release
        Set<String> tags = new HashSet<>();
        tags.add("initial");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Get version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(1, (int) versionNumbers.get(0));
        assertEquals(2, (int) versionNumbers.get(1));

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update after publishing
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should fail"));

        // Attempt to publish directly from DRAFT
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "contact@example.com", new HashMap<>(), templateId, tags);
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tagA");
        tags3.add("tagC");

        String templateId1 = Main.apiCreateTemplate("Template 1", "Text 1");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact@example.com", new HashMap<>(), templateId1, tags1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Text 2");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact@example.com", new HashMap<>(), templateId2, tags2);

        String templateId3 = Main.apiCreateTemplate("Template 3", "Text 3");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact@example.com", new HashMap<>(), templateId3, tags3);

        // Search for releases with tagB (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tagB");
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchingReleaseIdsOr.size());
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId2));

        // Search for releases with tagA and tagB (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tagA");
        searchTagsAnd.add("tagB");
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleaseIdsAnd.size());
        assertTrue(matchingReleaseIdsAnd.contains(releaseId1));

        // Search for releases with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>();
        searchTagsNonExisting.add("tagX");
        List<String> matchingReleaseIdsNonExisting = Main.apiSearchByAudience(searchTagsNonExisting, false);
        assertEquals(0, matchingReleaseIdsNonExisting.size());
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected true but was false");
        }
    }
}