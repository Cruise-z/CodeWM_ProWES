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
    private static final String TEMPLATE_TEXT = "Headline: {{HEADLINE}}, Body: {{BODY}}, Contact: {{CONTACT}}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "CustomKey";
    private static final String CUSTOM_FIELD_VALUE = "CustomValue";
    private static final Set<String> TAGS = new HashSet<>(Set.of("tag1", "tag2"));

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
    }

    @Test
    public void testCreateTemplateAndRelease() {
        assertNotNull(templateId);
        assertNotNull(releaseId);
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = String.format("Headline: %s, Body: %s, Contact: %s", HEADLINE, BODY, CONTACT);
        assertEquals(expectedOutput, Main.apiRenderPlainText(releaseId));
    }

    @Test
    public void testUpdateField() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        assertEquals(newHeadline, Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        Set<String> searchTags = new HashSet<>(Set.of("tag1"));
        List<String> matchingReleases = Main.apiSearchByAudience(searchTags, false);
        assertTrue(matchingReleases.contains(releaseId));

        searchTags.add("tag3");
        List<String> noMatchingReleases = Main.apiSearchByAudience(searchTags, true);
        assertTrue(noMatchingReleases.isEmpty());
    }

    @Test
    public void testUnknownPlaceholderRemainsUnchanged() {
        String templateTextWithUnknownPlaceholder = TEMPLATE_TEXT + ", Unknown: {{UNKNOWN_PLACEHOLDER}}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template with Unknown", templateTextWithUnknownPlaceholder);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        String releaseIdWithUnknown = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateIdWithUnknown, TAGS);

        String expectedOutput = String.format("Headline: %s, Body: %s, Contact: %s, Unknown: {{UNKNOWN_PLACEHOLDER}}", HEADLINE, BODY, CONTACT);
        assertEquals(expectedOutput, Main.apiRenderPlainText(releaseIdWithUnknown));
    }
}