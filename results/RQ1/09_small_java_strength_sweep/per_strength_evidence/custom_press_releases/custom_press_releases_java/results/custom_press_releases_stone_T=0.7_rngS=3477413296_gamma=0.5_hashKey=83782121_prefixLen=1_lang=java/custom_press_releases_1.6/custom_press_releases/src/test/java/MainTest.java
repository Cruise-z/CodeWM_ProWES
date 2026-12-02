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
    private static final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom Field: {customField}";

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
    public void testBootstrapAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: " + HEADLINE + "\nBody: " + BODY + "\nContact: " + CONTACT + "\nCustom Field: " + CUSTOM_FIELD_VALUE;
        assertEquals(expectedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Test {unknown}";
        templateId = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease("Headline", "Body", "Contact", new HashMap<>(), templateId, Set.of());
        String renderedWithUnknown = Main.apiRenderPlainText(releaseId);
        assertEquals("Test {unknown}", renderedWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Cannot resubmit from REVIEW state

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot republish from PUBLISHED state

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline")); // Updates not allowed in PUBLISHED state

        Main.resetInMemoryStore();
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, new HashMap<>(), templateId, TAGS);
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial snapshot + 3 updates
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", new HashMap<>(), templateId, Set.of("tag1", "tag3"));
        String yetAnotherReleaseId = Main.apiCreateRelease("Yet Another Headline", "Yet Another Body", "Yet Another Contact", new HashMap<>(), templateId, Set.of("tag3", "tag4"));

        Set<String> searchTags = Set.of("tag1");
        List<String> matchingIdsOr = Main.apiSearchByAudience(searchTags, false);
        assertTrue(matchingIdsOr.contains(releaseId));
        assertTrue(matchingIdsOr.contains(anotherReleaseId));
        assertFalse(matchingIdsOr.contains(yetAnotherReleaseId));

        List<String> matchingIdsAnd = Main.apiSearchByAudience(searchTags, true);
        assertTrue(matchingIdsAnd.contains(releaseId));
        assertFalse(matchingIdsAnd.contains(anotherReleaseId));
        assertFalse(matchingIdsAnd.contains(yetAnotherReleaseId));
    }

    private enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}