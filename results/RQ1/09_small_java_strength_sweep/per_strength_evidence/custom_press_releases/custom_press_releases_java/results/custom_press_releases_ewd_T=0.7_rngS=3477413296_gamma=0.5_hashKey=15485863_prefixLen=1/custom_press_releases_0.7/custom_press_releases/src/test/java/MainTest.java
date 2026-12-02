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

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("audienceTag1");
        tags.add("audienceTag2");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testBootstrapAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Custom Value", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Set<String> tagsToMatch = new HashSet<>();
        tagsToMatch.add("audienceTag1");

        List<String> matchedReleasesOr = Main.apiSearchByAudience(tagsToMatch, false);
        assertTrue(matchedReleasesOr.contains(releaseId));

        tagsToMatch.add("audienceTag3");
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(tagsToMatch, true);
        assertTrue(matchedReleasesAnd.isEmpty());

        tagsToMatch.remove("audienceTag3");
        List<String> matchedReleasesAndExact = Main.apiSearchByAudience(tagsToMatch, true);
        assertTrue(matchedReleasesAndExact.contains(releaseId));
    }
}