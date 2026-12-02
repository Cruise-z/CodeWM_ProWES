import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

## src/test/java/MainTest.java
public class MainTest {

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
    private final String RELEASE_HEADLINE = "Test Headline";
    private final String RELEASE_BODY = "Test Body";
    private final String RELEASE_CONTACT = "Test Contact";

    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private final Set<String> TAGS_1 = new HashSet<>();
    private final Set<String> TAGS_2 = new HashSet<>();
    private final Set<String> SEARCH_TAGS_AND = new HashSet<>();
    private final Set<String> SEARCH_TAGS_OR = new HashSet<>();

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        CUSTOM_FIELDS.clear();
        CUSTOM_FIELDS.put("custom1", "Value1");

        TAGS_1.clear();
        TAGS_1.add("tagA");
        TAGS_1.add("tagB");

        TAGS_2.clear();
        TAGS_2.add("tagB");
        TAGS_2.add("tagC");

        SEARCH_TAGS_AND.clear();
        SEARCH_TAGS_AND.add("tagA");
        SEARCH_TAGS_AND.add("tagB");

        SEARCH_TAGS_OR.clear();
        SEARCH_TAGS_OR.add("tagB");

        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
    }

    @Test
    public void testInitializationAndRendering() {
        releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS_1);
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = String.format("Headline: %s, Body: %s, Contact: %s", RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT);
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS_1);
        
        // Update in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Ensure update is not allowed in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));
    }

    @Test
    public void testAudienceTagSearch() {
        String releaseId1 = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS_1);
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", new HashMap<>(), templateId, TAGS_2);

        List<String> matchingIdsAnd = Main.apiSearchByAudience(SEARCH_TAGS_AND, true);
        List<String> matchingIdsOr = Main.apiSearchByAudience(SEARCH_TAGS_OR, false);

        assertEquals(1, matchingIdsAnd.size());
        assertTrue(matchingIdsAnd.contains(releaseId1));

        assertEquals(2, matchingIdsOr.size());
        assertTrue(matchingIdsOr.contains(releaseId1));
        assertTrue(matchingIdsOr.contains(releaseId2));
    }

    private <E> void assertTrue(E element, Set<E> collection) {
        if (!collection.contains(element)) {
            throw new AssertionError("Element " + element + " not found in " + collection);
        }
    }
}