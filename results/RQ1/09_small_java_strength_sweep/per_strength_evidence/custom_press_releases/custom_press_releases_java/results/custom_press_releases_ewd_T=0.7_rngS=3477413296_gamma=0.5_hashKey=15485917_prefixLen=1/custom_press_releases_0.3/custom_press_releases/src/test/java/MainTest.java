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
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Custom: {{customField}}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";
    private static final String TAG_1 = "tag1";
    private static final String TAG_2 = "tag2";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add(TAG_1);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testBootstrapAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Custom: Custom Value";
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}, Unknown: {{unknown}}";
        templateId = Main.apiCreateTemplate("Template with Unknown", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, new HashMap<>(), templateId, new HashSet<>());
        renderedText = Main.apiRenderPlainText(releaseId);
        expectedText = "Headline: Test Headline, Unknown: {{unknown}}";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherReleaseId = createReleaseWithTags(TAG_2);

        List<String> results = Main.apiSearchByAudience(Set.of(TAG_1), false);
        assertTrue(results.contains(releaseId));
        assertTrue(results.contains(anotherReleaseId));

        results = Main.apiSearchByAudience(Set.of(TAG_1, TAG_2), true);
        assertFalse(results.contains(releaseId));
        assertTrue(results.contains(anotherReleaseId));

        results = Main.apiSearchByAudience(Set.of(TAG_1, TAG_2), false);
        assertTrue(results.contains(releaseId));
        assertTrue(results.contains(anotherReleaseId));
    }

    private String createReleaseWithTags(String tag) {
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add(tag);
        return Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }
}