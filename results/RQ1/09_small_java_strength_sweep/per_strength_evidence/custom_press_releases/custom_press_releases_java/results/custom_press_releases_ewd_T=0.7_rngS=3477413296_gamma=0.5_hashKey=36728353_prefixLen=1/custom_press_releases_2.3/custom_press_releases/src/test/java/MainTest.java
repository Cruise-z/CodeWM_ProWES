import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEMPLATE_NAME = "Template1";
    private final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustomField: {customField}";
    private final String HEADLINE = "Sample Headline";
    private final String BODY = "Sample Body";
    private final String CONTACT = "Sample Contact";
    private final String CUSTOM_FIELD_KEY = "customField";
    private final String CUSTOM_FIELD_VALUE = "Custom Value";
    private final String TEMPLATE_ID = "1";
    private final String RELEASE_ID = "1";

    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private final Set<String> TAGS = new HashSet<>();

    @BeforeEach
    public void setUp() {
        CUSTOM_FIELDS.clear();
        CUSTOM_FIELDS.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        TAGS.clear();
        TAGS.add("tag1");
        TAGS.add("tag2");

        Main.resetInMemoryStore();
        Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
    }

    @Test
    public void testInitializationAndRendering() {
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, TAGS);
        String renderedText = Main.apiRenderPlainText(releaseId);

        String expectedOutput = String.format("Headline: %s\nBody: %s\nContact: %s\nCustomField: %s",
                HEADLINE, BODY, CONTACT, CUSTOM_FIELD_VALUE);
        assertEquals(expectedOutput, renderedText);

        // Check that unknown placeholders are left unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknownPlaceholder: {unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("TemplateWithUnknownPlaceholder", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, unknownTemplateId, TAGS);
        String renderedWithUnknown = Main.apiRenderPlainText(unknownReleaseId);
        String expectedWithUnknown = String.format("Headline: %s\nBody: %s\nContact: %s\nUnknownPlaceholder: {unknown}",
                HEADLINE, BODY, CONTACT);
        assertEquals(expectedWithUnknown, renderedWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, TAGS);
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        Main.apiSubmit(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Should Fail"));

        assertThrows(IllegalStateException.class, () -> Main.transitionState(releaseId, State.REVIEW));

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField("NonExistentRelease", "body", "Some Body"));
    }

    @Test
    public void testTagSearchSemantics() {
        String releaseId1 = Main.apiCreateRelease("Headline1", BODY, CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, Set.of("tag1", "tag3"));
        String releaseId2 = Main.apiCreateRelease("Headline2", BODY, CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline3", BODY, CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, Set.of("tag2", "tag4"));

        List<String> searchResultOr = Main.apiSearchByAudience(TAGS, false);
        assertEquals(3, searchResultOr.size());

        List<String> searchResultAnd = Main.apiSearchByAudience(TAGS, true);
        assertEquals(2, searchResultAnd.size());

        assertTrue(searchResultOr.contains(releaseId1));
        assertTrue(searchResultOr.contains(releaseId2));
        assertTrue(searchResultOr.contains(releaseId3));

        assertTrue(searchResultAnd.contains(releaseId2));

        assertFalse(searchResultAnd.contains(releaseId3));
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed: Expected condition to be true");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Assertion failed: Expected condition to be false");
        }
    }
}