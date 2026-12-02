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

    @BeforeEach
    public void setUp() {
        CUSTOM_FIELDS.put("field1", "value1");
        TAGS.add("tag1");
        TAGS.add("tag2");
        SEARCH_TAGS.add("tag1");
        SEARCH_TAGS.add("tag3");

        Main.resetInMemoryStore();
    }

    @Test
    public void testApiCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Important Release\nBody: Details about the release.\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testApiUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, tags2);

        List<String> results = Main.apiSearchByAudience(SEARCH_TAGS, false);
        assertTrue(results.contains(releaseId1));
        assertTrue(results.contains(releaseId2));

        results = Main.apiSearchByAudience(SEARCH_TAGS, true);
        assertTrue(results.contains(releaseId1));
        assertFalse(results.contains(releaseId2));
    }
}