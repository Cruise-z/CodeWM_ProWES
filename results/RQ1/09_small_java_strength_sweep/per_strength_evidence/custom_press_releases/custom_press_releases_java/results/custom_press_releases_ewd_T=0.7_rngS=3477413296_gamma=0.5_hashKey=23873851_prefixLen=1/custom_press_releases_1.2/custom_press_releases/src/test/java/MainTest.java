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
    private static final Set<String> TAGS = new HashSet<>(List.of("tag1", "tag2"));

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
        // Verify the initial state of the release
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        assertEquals(renderedText, expectedText);

        // Update a custom field and re-render
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "updatedValue");
        renderedText = Main.apiRenderPlainText(releaseId);
        expectedText = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        assertEquals(renderedText, expectedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Initial state check
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Update fields and take a snapshot
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers, List.of(1, 2));

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update after publishing
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers, List.of(1, 2));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create another release with different tags
        Set<String> otherTags = new HashSet<>(List.of("tag2", "tag3"));
        Map<String, String> customFields = new HashMap<>();
        String otherReleaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, otherTags);

        // Search with AND logic
        List<String> searchResults = Main.apiSearchByAudience(TAGS, true);
        assertEquals(searchResults, List.of(releaseId));

        // Search with OR logic
        searchResults = Main.apiSearchByAudience(TAGS, false);
        List<String> expectedResults = List.of(releaseId, otherReleaseId);
        assertTrue(searchResults.containsAll(expectedResults) && expectedResults.containsAll(searchResults));
    }
}