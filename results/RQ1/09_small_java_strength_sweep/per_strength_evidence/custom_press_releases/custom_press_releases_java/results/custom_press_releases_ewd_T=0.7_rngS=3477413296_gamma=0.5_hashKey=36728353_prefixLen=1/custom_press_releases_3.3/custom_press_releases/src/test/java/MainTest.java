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
    private final String TEMPLATE_TEXT = "Hello {headline}! This is {body}. Contact us at {contact} for more info.";
    private final String RELEASE_HEADLINE = "Test Headline";
    private final String RELEASE_BODY = "This is the test body of the release.";
    private final String RELEASE_CONTACT = "test@test.com";

    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private final Set<String> TAGS = new HashSet<>();
    private final Set<String> SEARCH_TAGS = new HashSet<>();
    private final Set<String> SEARCH_TAGS_MATCH_ALL = new HashSet<>();
    private final Set<String> INVALID_TAGS = new HashSet<>();

    private final String INVALID_HEADLINE = "Hi"; // Too short
    private final String INVALID_BODY = "Short";   // Too short
    private final String INVALID_CONTACT = "noemail"; // Invalid email format

    private final String TEMPLATE_ID = "1";
    private final String RELEASE_ID_1 = "1";
    private final String RELEASE_ID_2 = "2";

    @BeforeEach
    public void setUp() {
        CUSTOM_FIELDS.clear();
        CUSTOM_FIELDS.put("customKey", "customValue");

        TAGS.clear();
        TAGS.add("tag1");
        TAGS.add("tag2");

        SEARCH_TAGS.clear();
        SEARCH_TAGS.add("tag1");

        SEARCH_TAGS_MATCH_ALL.clear();
        SEARCH_TAGS_MATCH_ALL.add("tag1");
        SEARCH_TAGS_MATCH_ALL.add("tag2");

        INVALID_TAGS.clear();
        INVALID_TAGS.add("tag3");

        Main.resetInMemoryStore(); // Ensure clean state before each test
    }

    @Test
    public void testInitializationAndRendering() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        String renderedText = Main.apiRenderPlainText(releaseId);
        
        assertEquals(TEMPLATE_TEXT.replace("{headline}", RELEASE_HEADLINE)
                                    .replace("{body}", RELEASE_BODY)
                                    .replace("{contact}", RELEASE_CONTACT)
                                    .replace("{customKey}", CUSTOM_FIELDS.get("customKey")),
                     renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        // Update in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        // Move to REVIEW
        Main.apiSubmit(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        // Update in REVIEW state
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());

        // Move to PUBLISHED
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Ensure no update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "new@contact.com"));

        // Ensure invalid transitions are caught
        String newReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another@contact.com", new HashMap<>(), templateId, new HashSet<>());
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(newReleaseId)); // PUBLISH directly from DRAFT

        String anotherReleaseId = Main.apiCreateRelease("Another Another Headline", "Another Another Body", "another@another.com", new HashMap<>(), templateId, new HashSet<>());
        Main.apiPublish(anotherReleaseId);
        state = Main.apiGetState(anotherReleaseId);
        assertEquals("PUBLISHED", state);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(anotherReleaseId, "body", "Yet another update")); // UPDATE in PUBLISHED
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        
        String releaseId1 = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "another@contact.com", new HashMap<>(), templateId, INVALID_TAGS);
        
        List<String> searchResultsOr = Main.apiSearchByAudience(SEARCH_TAGS, false);
        List<String> searchResultsAnd = Main.apiSearchByAudience(SEARCH_TAGS_MATCH_ALL, true);

        assertEquals(2, searchResultsOr.size()); // Matches both releases due to OR condition
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));

        assertEquals(1, searchResultsAnd.size()); // Matches only the release with all requested tags
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));

        List<String> noMatch = Main.apiSearchByAudience(INVALID_TAGS, true); // No match for tags not present in any release
        assertTrue(noMatch.isEmpty());
    }

    @Test
    public void testValidation() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        
        // Valid creation
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);
        
        // Invalid headline
        assertThrows(IllegalArgumentException.class, 
                     () -> Main.apiCreateRelease(INVALID_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS));
        assertThrows(IllegalArgumentException.class,
                     () -> Main.apiUpdateField(releaseId, "headline", INVALID_HEADLINE));

        // Invalid body
        assertThrows(IllegalArgumentException.class,
                     () -> Main.apiCreateRelease(RELEASE_HEADLINE, INVALID_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, templateId, TAGS));
        assertThrows(IllegalArgumentException.class,
                     () -> Main.apiUpdateField(releaseId, "body", INVALID_BODY));

        // Invalid contact
        assertThrows(IllegalArgumentException.class,
                     () -> Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, INVALID_CONTACT, CUSTOM_FIELDS, templateId, TAGS));
        assertThrows(IllegalArgumentException.class,
                     () -> Main.apiUpdateField(releaseId, "contact", INVALID_CONTACT));
    }

    private void assertNotNull(String value) {
        if (value == null) {
            throw new AssertionError("Expected non-null, but got null");
        }
    }
}