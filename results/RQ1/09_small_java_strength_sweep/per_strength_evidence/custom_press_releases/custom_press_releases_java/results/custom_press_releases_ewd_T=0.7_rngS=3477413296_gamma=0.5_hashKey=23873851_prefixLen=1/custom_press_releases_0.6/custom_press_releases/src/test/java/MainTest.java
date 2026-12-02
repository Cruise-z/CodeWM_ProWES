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
    private static final String TEMPLATE_TEXT = "{headline}\n{body}\nContact: {contact}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customKey";
    private static final String CUSTOM_FIELD_VALUE = "customValue";
    private static final Set<String> TAGS = Set.of("tag1", "tag2");

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, createCustomFields(), templateId, TAGS);
    }

    private Map<String, String> createCustomFields() {
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        return customFields;
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit should change state to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should change state to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testInvalidLifecycleTransitions() {
        // Attempting to publish from DRAFT should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Submitting after publishing should throw an exception
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testVersioning() {
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());

        // Update a field and check for new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Publishing should not create a new version
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
    }

    @Test
    public void testUpdateFieldValidation() {
        // Valid update
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");

        // Invalid update should throw an exception
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));

        // Update in PUBLISHED state should throw an exception
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testSearchByAudience() {
        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "Another Contact",
                createCustomFields(),
                templateId,
                Set.of("tag1", "tag3")
        );

        // Search with matchAll=false should return both releases
        List<String> searchResults = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertEquals(2, searchResults.size());

        // Search with matchAll=true should return only the first release
        searchResults = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(1, searchResults.size());
        assertEquals(releaseId, searchResults.get(0));
    }
}