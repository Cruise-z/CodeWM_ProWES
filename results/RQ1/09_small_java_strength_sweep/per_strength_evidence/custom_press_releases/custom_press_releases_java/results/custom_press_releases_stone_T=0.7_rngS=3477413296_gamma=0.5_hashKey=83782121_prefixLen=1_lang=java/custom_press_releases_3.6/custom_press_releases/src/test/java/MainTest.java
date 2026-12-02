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
    private static final String TEMPLATE_TEXT = "This is a ${headline} with ${body} and contact information ${contact}. Also, ${customField}.";

    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";

    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Test Custom Field Value";

    private static final String TAG1 = "tag1";
    private static final String TAG2 = "tag2";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        Set<String> tags = new HashSet<>();
        tags.add(TAG1);
        tags.add(TAG2);

        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testDeterministicInitialization() {
        assertNotNull(templateId);
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "This is a Test Headline with Test Body and contact information Test Contact. Also, Test Custom Field Value.";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testValidationAndPlaceholderSubstitution() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "This is a Updated Headline with Updated Body and contact information Updated Contact. Also, Test Custom Field Value.";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioningBehavior() {
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherTemplateId = Main.apiCreateTemplate(TEMPLATE_NAME + "2", TEMPLATE_TEXT);
        Set<String> anotherTags = new HashSet<>();
        anotherTags.add(TAG1);

        String anotherReleaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, new HashMap<>(), anotherTemplateId, anotherTags);

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of(TAG1, TAG2), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId));
        assertFalse(resultsAnd.contains(anotherReleaseId));

        List<String> resultsOr = Main.apiSearchByAudience(Set.of(TAG1, TAG2), false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId));
        assertTrue(resultsOr.contains(anotherReleaseId));
    }
}