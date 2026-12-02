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
        assertEquals(List.of(1), versionNumbers);

        // Update field should create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testUpdateFieldInPublishedState() {
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testSearchByAudience() {
        // Create another release with different tags
        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "Another Contact",
                new HashMap<>(),
                templateId,
                Set.of("tag2", "tag3")
        );

        // Search with AND semantics (matchAll=true)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(List.of(releaseId), resultsAnd);

        // Search with OR semantics (matchAll=false)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertEquals(List.of(releaseId, anotherReleaseId), resultsOr);
    }
}