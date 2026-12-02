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
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}}\n{{body}}\nContact us at {{contact}}");

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Initial Headline\nInitial Body\nContact us at contact@example.com", renderedText);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Updated Headline\nUpdated Body\nContact us at contact@example.com", renderedText);

        // Unknown placeholder remains unchanged
        templateId = Main.apiCreateTemplate("Unknown Placeholder Template", "{{unknown}}");
        releaseId = Main.apiCreateRelease("Dummy Headline", "Dummy Body", "dummy@example.com", new HashMap<>(), templateId, Set.of());
        renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("{{unknown}}", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}}");

        // Create release
        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, tags);

        // Initial state
        Assertions.assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Assertions.assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Transition from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Attempt update in REVIEW state
        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        Assertions.assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Transition from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt update in PUBLISHED state
        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        Assertions.assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Attempt illegal transition from PUBLISHED to DRAFT
        Assertions.assertThrows(IllegalStateException.class, () -> Main.changeState(releaseId, State.PUBLISHED, State.DRAFT));
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId1 = Main.apiCreateTemplate("Template 1", "{{headline}}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "{{headline}}");

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", new HashMap<>(), templateId1, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", new HashMap<>(), templateId1, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");
        tags3.add("tag5");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", new HashMap<>(), templateId2, tags3);

        // Search for tag2
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag2");
        List<String> matchingReleaseIds = Main.apiSearchByAudience(searchTags, false);
        Assertions.assertEquals(2, matchingReleaseIds.size());
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId2));

        // Search for tag2 AND tag3
        searchTags.add("tag3");
        matchingReleaseIds = Main.apiSearchByAudience(searchTags, true);
        Assertions.assertEquals(1, matchingReleaseIds.size());
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId2));

        // Search for tag4 OR tag5
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag4");
        searchTagsOr.add("tag5");
        matchingReleaseIds = Main.apiSearchByAudience(searchTagsOr, false);
        Assertions.assertEquals(1, matchingReleaseIds.size());
        Assertions.assertTrue(matchingReleaseIds.contains(releaseId3));
    }
}