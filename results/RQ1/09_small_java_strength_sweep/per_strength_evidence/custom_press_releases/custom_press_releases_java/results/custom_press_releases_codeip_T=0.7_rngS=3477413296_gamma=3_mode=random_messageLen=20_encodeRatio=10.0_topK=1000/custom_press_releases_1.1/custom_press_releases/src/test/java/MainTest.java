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

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]);
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testResetInMemoryStore() {
        Main.resetInMemoryStore();
        assertThrows(IllegalArgumentException.class, () -> Main.apiGetState(releaseId));
    }

    @Test
    public void testApiCreateTemplate() {
        assertNotNull(templateId);
        assertEquals("template-1", templateId);
    }

    @Test
    public void testApiCreateRelease() {
        assertNotNull(releaseId);
        assertEquals("release-1", releaseId);
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testApiRenderPlainText() {
        String expectedOutput = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Custom: Custom Value";
        assertEquals(expectedOutput, Main.apiRenderPlainText(releaseId));
    }

    @Test
    public void testApiUpdateField() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testApiUpdateFieldInPublishedState() {
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testApiSubmitAndPublish() {
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testApiSubmitInvalidTransition() {
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testApiPublishInvalidTransition() {
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testApiSearchByAudienceOr() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag1");
        List<String> matchingReleases = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, matchingReleases.size());
        assertEquals(releaseId, matchingReleases.get(0));
    }

    @Test
    public void testApiSearchByAudienceAnd() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag1");
        searchTags.add("tag2");
        List<String> matchingReleases = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, matchingReleases.size());
        assertEquals(releaseId, matchingReleases.get(0));
    }

    @Test
    public void testApiSearchByAudienceNoMatch() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag3");
        List<String> matchingReleases = Main.apiSearchByAudience(searchTags, false);
        assertEquals(0, matchingReleases.size());
    }
}