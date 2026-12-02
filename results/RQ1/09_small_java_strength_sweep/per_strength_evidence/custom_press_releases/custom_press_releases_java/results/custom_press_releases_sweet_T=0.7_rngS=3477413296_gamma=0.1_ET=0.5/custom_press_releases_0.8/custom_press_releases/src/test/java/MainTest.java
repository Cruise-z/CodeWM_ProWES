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
    private static final String TEMPLATE_TEXT = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom Field: ${customField}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();

        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String expectedRenderedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Custom Value";
        String actualRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, actualRenderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit should change state to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should change state to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempting to update in PUBLISHED state should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testVersionHistory() {
        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Get version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testAudienceTagSearch() {
        // Search with matchAll=false (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("audience1");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId), matchingReleasesOr);

        // Search with matchAll=true (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("audience1");
        searchTagsAnd.add("audience2");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId), matchingReleasesAnd);

        // Search with non-matching tags
        Set<String> nonMatchingTags = new HashSet<>();
        nonMatchingTags.add("audience3");
        List<String> nonMatchingReleases = Main.apiSearchByAudience(nonMatchingTags, false);
        assertTrue(nonMatchingReleases.isEmpty());
    }
}