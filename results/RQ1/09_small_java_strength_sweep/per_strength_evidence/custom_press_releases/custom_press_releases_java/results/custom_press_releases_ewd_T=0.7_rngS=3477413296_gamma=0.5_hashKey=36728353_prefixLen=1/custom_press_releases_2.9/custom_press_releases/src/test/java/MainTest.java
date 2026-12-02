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
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already published
    }

    @Test
    void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        
        String releaseId1 = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag1", "tag3"));
        String releaseId2 = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag1", "tag2"));

        List<String> searchResultsOr = Main.apiSearchByAudience(TAGS, false);
        List<String> searchResultsAnd = Main.apiSearchByAudience(TAGS, true);

        assertEquals(3, searchResultsOr.size()); // All match with OR
        assertEquals(1, searchResultsAnd.size()); // Only releaseId3 matches with AND
        assertEquals(releaseId3, searchResultsAnd.get(0));
    }
}