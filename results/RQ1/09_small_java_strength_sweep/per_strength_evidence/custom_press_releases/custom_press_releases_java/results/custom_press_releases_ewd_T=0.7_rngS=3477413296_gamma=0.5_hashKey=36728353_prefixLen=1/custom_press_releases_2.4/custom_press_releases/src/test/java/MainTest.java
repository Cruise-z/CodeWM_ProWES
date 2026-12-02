import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private final String RELEASE_HEADLINE = "Test Headline";
    private final String RELEASE_BODY = "Test Body";
    private final String RELEASE_CONTACT = "Test Contact";
    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private final Set<String> TAGS = Set.of("tag1", "tag2");

    @BeforeEach
    void setUp() {
        CUSTOM_FIELDS.put("custom1", "Value1");
        CUSTOM_FIELDS.put("custom2", "Value2");
        Main.resetInMemoryStore();
    }

    @Test
    void testApiCreateTemplateAndRender() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = String.format("Headline: %s\nBody: %s\nContact: %s", RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT);
        
        assertEquals(expectedText, renderedText);
    }

    @Test
    void testApiUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "custom1", "Updated Value1");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size()); // Initial + two updates
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already in PUBLISHED state
    }

    @Test
    void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId1 = Main.apiCreateRelease("Headline1", RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag1"));
        String releaseId2 = Main.apiCreateRelease("Headline2", RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag2"));
        String releaseId3 = Main.apiCreateRelease("Headline3", RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag1", "tag2"));

        List<String> searchResultOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertEquals(3, searchResultOr.size());

        List<String> searchResultAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(1, searchResultAnd.size());
        assertEquals(releaseId3, searchResultAnd.get(0));
    }
}