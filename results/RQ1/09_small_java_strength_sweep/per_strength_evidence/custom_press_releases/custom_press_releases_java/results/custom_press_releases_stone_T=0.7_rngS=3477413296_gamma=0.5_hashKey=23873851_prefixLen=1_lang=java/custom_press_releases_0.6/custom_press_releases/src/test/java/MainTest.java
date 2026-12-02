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
    private static final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom Field: {customField}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testBootstrapAndRendering() {
        String expectedOutput = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Custom Value";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields should create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit should transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Updates should be rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        // Search with matchAll = false should return releases with any overlapping tags
        List<String> releaseIdsOr = Main.apiSearchByAudience(tags, false);
        assertEquals(1, releaseIdsOr.size());

        // Add another release with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        Set<String> differentTags = new HashSet<>();
        differentTags.add("audience3");

        String anotherReleaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, differentTags);

        // Search with matchAll = false should now return both releases
        releaseIdsOr = Main.apiSearchByAudience(tags, false);
        assertEquals(2, releaseIdsOr.size());

        // Search with matchAll = true should return only releases with all requested tags
        List<String> releaseIdsAnd = Main.apiSearchByAudience(tags, true);
        assertEquals(1, releaseIdsAnd.size());
    }
}