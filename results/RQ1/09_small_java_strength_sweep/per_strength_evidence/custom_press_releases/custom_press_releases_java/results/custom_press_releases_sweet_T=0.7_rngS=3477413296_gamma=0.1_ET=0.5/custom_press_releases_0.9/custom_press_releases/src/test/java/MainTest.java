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
    public void testApiCreateTemplate() {
        assertNotNull(templateId);
        assertTrue(templateId.startsWith("template-"));
    }

    @Test
    public void testApiCreateRelease() {
        assertNotNull(releaseId);
        assertTrue(releaseId.startsWith("release-"));
    }

    @Test
    public void testApiRenderPlainText() {
        String expectedOutput = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Custom Value";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        assertEquals(newHeadline, Main.apiRenderPlainText(releaseId).split("\n")[0].replace("Headline: ", ""));
    }

    @Test
    public void testApiSubmit() {
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
    }

    @Test
    public void testApiPublish() {
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testApiGetState() {
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testApiGetVersionNumbers() {
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());
    }

    @Test
    public void testApiSearchByAudienceOr() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("audience1");
        List<String> results = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, results.size());
        assertTrue(results.contains(releaseId));
    }

    @Test
    public void testApiSearchByAudienceAnd() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("audience1");
        searchTags.add("audience2");
        List<String> results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, results.size());
        assertTrue(results.contains(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        // DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // PUBLISHED to REVIEW (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // PUBLISHED to PUBLISHED (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Update in DRAFT
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId).split("\n")[0].replace("Headline: ", ""));

        // Update in REVIEW (should fail)
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Updated Headline"));

        // Update in PUBLISHED (should fail)
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Updated Headline"));
    }
}