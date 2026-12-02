import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Sample Template";
    private static final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private static final String HEADLINE = "Important Release";
    private static final String BODY = "Details about the release.";
    private static final String CONTACT = "contact@example.com";
    private static final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private static final Set<String> TAGS = new HashSet<>();
    private static final Set<String> SEARCH_TAGS = new HashSet<>();

    static {
        CUSTOM_FIELDS.put("field1", "value1");
        CUSTOM_FIELDS.put("field2", "value2");
        TAGS.add("tag1");
        TAGS.add("tag2");
        SEARCH_TAGS.add("tag1");
    }

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Important Release\nBody: Details about the release.\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testUpdateField() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Details about the release.\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versions);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versions);
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, tags2);

        List<String> results = Main.apiSearchByAudience(SEARCH_TAGS, false);
        assertTrue(results.contains(releaseId1));
        assertFalse(results.contains(releaseId2));

        results = Main.apiSearchByAudience(SEARCH_TAGS, true);
        assertTrue(results.contains(releaseId1));
        assertFalse(results.contains(releaseId2));
    }
}