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

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustomField: {customField}";
    private final String HEADLINE = "Test Headline";
    private final String BODY = "Test Body";
    private final String CONTACT = "Test Contact";
    private final String CUSTOM_FIELD_KEY = "customField";
    private final String CUSTOM_FIELD_VALUE = "Custom Value";
    private final Set<String> TAGS = new HashSet<>(List.of("tag1", "tag2"));
    private final Set<String> SEARCH_TAGS_AND = new HashSet<>(List.of("tag1", "tag2"));
    private final Set<String> SEARCH_TAGS_OR = new HashSet<>(List.of("tag1", "tag3"));

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, createCustomMap(), templateId, TAGS);
    }

    private Map<String, String> createCustomMap() {
        Map<String, String> customMap = new HashMap<>();
        customMap.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        return customMap;
    }

    @Test
    public void testInitializationAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedOutput = String.format("Headline: %s\nBody: %s\nContact: %s\nCustomField: %s", HEADLINE, BODY, CONTACT, CUSTOM_FIELD_VALUE);
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Update fields and verify version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        // Transition states and verify state changes
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates in published state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Should Fail"));

        // Ensure invalid transitions are blocked
        assertThrows(IllegalStateException.class, () -> Main.transitionState(releaseId, State.REVIEW));
    }

    @Test
    public void testAudienceTagSearch() {
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", createCustomMap(), templateId, Set.of("tag1", "tag3"));

        List<String> searchResultsAnd = Main.apiSearchByAudience(SEARCH_TAGS_AND, true);
        assertEquals(1, searchResultsAnd.size());
        assertEquals(releaseId, searchResultsAnd.get(0));

        List<String> searchResultsOr = Main.apiSearchByAudience(SEARCH_TAGS_OR, false);
        assertEquals(2, searchResultsOr.size());
        assertTrue(searchResultsOr.contains(releaseId) && searchResultsOr.contains(anotherReleaseId));
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(null, BODY, CONTACT, createCustomMap(), templateId, TAGS));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(HEADLINE, "", CONTACT, createCustomMap(), templateId, TAGS));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(HEADLINE, BODY, null, createCustomMap(), templateId, TAGS));
    }
}