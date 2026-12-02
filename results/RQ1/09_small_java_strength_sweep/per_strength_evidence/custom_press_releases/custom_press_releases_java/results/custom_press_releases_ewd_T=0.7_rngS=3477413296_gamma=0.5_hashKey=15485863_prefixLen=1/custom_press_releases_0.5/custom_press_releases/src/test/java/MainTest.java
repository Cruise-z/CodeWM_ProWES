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
        String expectedText = String.format("Headline: %s\nBody: %s\nContact: %s\nCustom Field: %s", HEADLINE, BODY, CONTACT, CUSTOM_FIELD_VALUE);
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiPublish(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Set<String> tagsToSearch = new HashSet<>();
        tagsToSearch.add("audienceTag1");

        List<String> matchingReleasesOr = Main.apiSearchByAudience(tagsToSearch, false);
        assertTrue(matchingReleasesOr.contains(releaseId));

        tagsToSearch.add("audienceTag3");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tagsToSearch, true);
        assertTrue(matchingReleasesAnd.isEmpty());

        tagsToSearch.clear();
        tagsToSearch.add("audienceTag1");
        tagsToSearch.add("audienceTag2");
        List<String> matchingReleasesExact = Main.apiSearchByAudience(tagsToSearch, true);
        assertTrue(matchingReleasesExact.contains(releaseId));
    }
}