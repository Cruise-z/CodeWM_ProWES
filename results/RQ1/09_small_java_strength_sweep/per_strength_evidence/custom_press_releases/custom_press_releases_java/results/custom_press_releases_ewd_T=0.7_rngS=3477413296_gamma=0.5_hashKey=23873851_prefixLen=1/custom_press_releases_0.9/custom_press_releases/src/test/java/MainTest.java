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
    private static final Set<String> TAGS = Set.of("test", "example");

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
        // Verify initial state
        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));

        // Render plain text
        String expectedOutput = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Update a field and re-render
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "Updated Value");
        String updatedExpectedOutput = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(updatedExpectedOutput, updatedRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Initial state is DRAFT
        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));

        // Submit should transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish should transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        // Versioning should be correct
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tags
        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "Another Contact",
                new HashMap<>(),
                templateId,
                Set.of("test", "another")
        );

        // Search with OR semantics (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(Set.of("example"), false);
        assertTrue(orSearchResults.contains(releaseId));
        assertTrue(orSearchResults.contains(anotherReleaseId));

        // Search with AND semantics (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(Set.of("test", "example"), true);
        assertTrue(andSearchResults.contains(releaseId));
        assertFalse(andSearchResults.contains(anotherReleaseId));
    }
}