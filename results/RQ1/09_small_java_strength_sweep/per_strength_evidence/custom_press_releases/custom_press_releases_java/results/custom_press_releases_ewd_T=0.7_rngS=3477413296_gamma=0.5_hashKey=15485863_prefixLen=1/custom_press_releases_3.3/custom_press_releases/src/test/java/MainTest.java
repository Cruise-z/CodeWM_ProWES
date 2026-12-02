import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBasicFlow() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId);

        // Create release
        Map<String, String> custom = new HashMap<>();
        custom.put("customKey", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", custom, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Headline: Sample Headline\nBody: Sample Body\nContact: contact@example.com", renderedText);

        // Update field
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Headline: Updated Headline\nBody: Sample Body\nContact: contact@example.com", renderedText);

        // Get state
        Assertions.assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());
        Assertions.assertTrue(versionNumbers.contains(1));
        Assertions.assertTrue(versionNumbers.contains(2));

        // Search by audience
        List<String> matchingReleaseIds = Main.apiSearchByAudience(Set.of("tag1"), true);
        Assertions.assertEquals(1, matchingReleaseIds.size());
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId));

        matchingReleaseIds = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        Assertions.assertEquals(0, matchingReleaseIds.size());
    }

    @Test
    public void testIllegalUpdates() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId);

        // Create release
        Map<String, String> custom = new HashMap<>();
        custom.put("customKey", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", custom, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Attempt update after publishing
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should fail");
        });
    }

    @Test
    public void testIllegalLifecycleTransitions() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId);

        // Create release
        Map<String, String> custom = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", custom, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Attempt to publish directly from draft
        Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });

        // Attempt to re-submit from review
        Main.apiSubmit(releaseId);
        Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });

        // Attempt to update after publishing
        Main.apiPublish(releaseId);
        Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
    }

    @Test
    public void testUnknownPlaceholders() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}");
        Assertions.assertNotNull(templateId);

        // Create release
        Map<String, String> custom = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", custom, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Render plain text with unknown placeholders
        String renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Headline: Sample Headline\nBody: Sample Body\nContact: contact@example.com\nUnknown: ${unknown}", renderedText);
    }

    @Test
    public void testTagSearch() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", new HashMap<>(), templateId, tags1);
        Assertions.assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", new HashMap<>(), templateId, tags2);
        Assertions.assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", new HashMap<>(), templateId, tags3);
        Assertions.assertNotNull(releaseId3);

        // Search for tag2
        List<String> matchingReleaseIds = Main.apiSearchByAudience(Set.of("tag2"), true);
        Assertions.assertEquals(1, matchingReleaseIds.size());
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId2));

        // Search for tag2 OR tag4
        matchingReleaseIds = Main.apiSearchByAudience(Set.of("tag2", "tag4"), false);
        Assertions.assertEquals(3, matchingReleaseIds.size());
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId2));
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId3));
    }
}