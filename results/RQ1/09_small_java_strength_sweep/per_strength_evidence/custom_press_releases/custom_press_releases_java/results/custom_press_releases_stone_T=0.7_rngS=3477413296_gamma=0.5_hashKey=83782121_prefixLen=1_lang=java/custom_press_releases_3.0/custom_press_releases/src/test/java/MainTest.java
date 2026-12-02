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
    private static final String TEMPLATE_TEXT = "This is a ${headline} with ${body} and ${contact}. Also, ${customField}.";

    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";

    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Test Custom Value";

    private static final String TAG1 = "tag1";
    private static final String TAG2 = "tag2";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = createTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = createRelease(HEADLINE, BODY, CONTACT, Map.of(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE), templateId, Set.of(TAG1));
    }

    @Test
    public void testCreateTemplateAndRelease() {
        assertNotNull(templateId);
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a Test Headline with Test Body and Test Contact. Also, Test Custom Value.", renderedText);
    }

    @Test
    public void testUpdateFields() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a Updated Headline with Updated Body and Updated Contact. Also, Test Custom Value.", renderedText);
    }

    @Test
    public void testSubmitAndPublish() {
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testInvalidTransitions() {
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testTagSearch() {
        String anotherTemplateId = createTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String anotherReleaseId = createRelease(HEADLINE, BODY, CONTACT, Map.of(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE), anotherTemplateId, Set.of(TAG1, TAG2));

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of(TAG1, TAG2), true);
        assertEquals(List.of(anotherReleaseId), resultsAnd);

        List<String> resultsOr = Main.apiSearchByAudience(Set.of(TAG1, TAG2), false);
        assertEquals(List.of(releaseId, anotherReleaseId), resultsOr);

        Main.resetInMemoryStore();
        assertEquals(0, Main.apiSearchByAudience(Set.of(TAG1, TAG2), true).size());
        assertEquals(0, Main.apiSearchByAudience(Set.of(TAG1, TAG2), false).size());
    }

    private String createTemplate(String name, String templateText) {
        return Main.apiCreateTemplate(name, templateText);
    }

    private String createRelease(
            String headline, String body, String contact,
            Map<String, String> customFields, String templateId,
            Set<String> tags) {
        return Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
    }
}