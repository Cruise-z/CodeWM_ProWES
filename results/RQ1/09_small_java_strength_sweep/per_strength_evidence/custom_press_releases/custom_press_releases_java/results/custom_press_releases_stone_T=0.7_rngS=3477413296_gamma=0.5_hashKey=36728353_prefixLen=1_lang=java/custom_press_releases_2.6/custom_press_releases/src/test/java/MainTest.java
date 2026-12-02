import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is a {{placeholder}} template.");
        assertEquals("TEMPLATE-1", templateId);
    }

    @Test
    public void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is a {{placeholder}} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "custom value");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Example Headline", "This is the body.", "contact@example.com", customFields, templateId, tags);
        assertEquals("RELEASE-1", releaseId);
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is a {{placeholder}} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "custom value");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Example Headline", "This is the body.", "contact@example.com", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a custom value template.", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is a {{placeholder}} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "custom value");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Example Headline", "This is the body.", "contact@example.com", customFields, templateId, tags);
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a custom value template.", renderedText); // No change in render due to placeholder

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(2)); // Initial + Update
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is a {{placeholder}} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "custom value");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Example Headline", "This is the body.", "contact@example.com", customFields, templateId, tags);

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });

        // Ensure invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> {
            Main.transitionState(releaseId, Main.State.DRAFT);
        });

        assertThrows(IllegalStateException.class, () -> {
            Main.transitionState(releaseId, Main.State.REVIEW);
        });
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is a {{placeholder}} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "custom value");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "This is the body 1.", "contact1@example.com", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "This is the body 2.", "contact2@example.com", customFields, templateId, tags2);

        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId2));

        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(matchingReleaseIdsAnd.contains(releaseId1));
        assertTrue(!matchingReleaseIdsAnd.contains(releaseId2));

        Set<String> bothTags = new HashSet<>();
        bothTags.add("tag1");
        bothTags.add("tag2");

        List<String> matchingReleaseIdsBoth = Main.apiSearchByAudience(bothTags, true);
        assertTrue(matchingReleaseIdsBoth.isEmpty());

        List<String> matchingReleaseIdsNeither = Main.apiSearchByAudience(bothTags, false);
        assertTrue(matchingReleaseIdsNeither.contains(releaseId1));
        assertTrue(matchingReleaseIdsNeither.contains(releaseId2));
    }
}