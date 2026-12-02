
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Hello, {{name}}! This is a {{type}} press release.";
    private static final String HEADLINE = "Important Announcement";
    private static final String BODY = "Details of the announcement.";
    private static final String CONTACT = "contact@example.com";
    private static final String FIELD_KEY = "type";
    private static final String NEW_VALUE = "special";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(FIELD_KEY, "general");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("announcement");

        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        assertNotNull(templateId);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, {{name}}! This is a general press release.", renderedText);

        Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, {{name}}! This is a special press release.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE);
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, FIELD_KEY, "should fail"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("news");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId), matchingReleasesOr);

        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("news");
        searchTagsAnd.add("announcement");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId), matchingReleasesAnd);

        Set<String> nonMatchingTags = new HashSet<>();
        nonMatchingTags.add("event");
        List<String> nonMatchingReleases = Main.apiSearchByAudience(nonMatchingTags, false);
        assertTrue(nonMatchingReleases.isEmpty());
    }
}