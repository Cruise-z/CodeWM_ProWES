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
    private static final String CUSTOM_FIELD_VALUE = "Test Custom Value";

    private static final Set<String> TAGS = Set.of("tag1", "tag2");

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
    public void testDeterministicInitializationAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Test Custom Value";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiPublish(releaseId);

        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline", "Another Body", "Another Contact",
                Map.of(), templateId, Set.of("tag2", "tag3")
        );

        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertTrue(searchResultsOr.contains(releaseId));
        assertTrue(searchResultsOr.contains(anotherReleaseId));

        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertFalse(searchResultsAnd.contains(releaseId));
        assertTrue(searchResultsAnd.contains(anotherReleaseId));
    }

    @Test
    public void testUnknownPlaceholdersRemainUnchanged() {
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nUnknown Placeholder: ${unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        String unknownReleaseId = Main.apiCreateRelease(
                HEADLINE, BODY, CONTACT, customFields, unknownTemplateId, TAGS
        );

        String renderedText = Main.apiRenderPlainText(unknownReleaseId);
        String expectedText = "Headline: Test Headline\nUnknown Placeholder: ${unknown}";
        assertEquals(expectedText, renderedText);
    }
}