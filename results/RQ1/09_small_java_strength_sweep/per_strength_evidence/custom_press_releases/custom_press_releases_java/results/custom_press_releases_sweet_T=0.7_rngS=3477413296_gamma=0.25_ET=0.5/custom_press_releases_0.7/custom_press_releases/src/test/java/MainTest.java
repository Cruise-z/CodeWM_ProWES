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

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Custom Value", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "Updated Custom Value");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags1);
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags2);
        assertNotNull(releaseId2);

        List<String> results = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertTrue(results.contains(releaseId1));
        assertTrue(results.contains(releaseId2));
        assertEquals(2, results.size());

        results = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag3")), false);
        assertTrue(results.contains(releaseId1));
        assertTrue(results.contains(releaseId2));
        assertEquals(2, results.size());

        results = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertTrue(results.contains(releaseId1));
        assertFalse(results.contains(releaseId2));
        assertEquals(1, results.size());
    }
}