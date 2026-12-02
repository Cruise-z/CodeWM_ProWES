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
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());

        // Render the plain text and verify the output
        String expectedRenderedText = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Update a field and verify the rendered text changes
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "updatedValue");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(2, versionNumbers.get(1).intValue());

        expectedRenderedText = HEADLINE + "\n" + BODY + "\nContact: " + CONTACT;
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial + 3 updates

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update a field in a PUBLISHED release
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update fields in a PUBLISHED release", exception.getMessage());

        // Attempt to publish a non-REVIEW release
        Main.apiCreateRelease("New Headline", "New Body", "New Contact", Map.of(), templateId, Set.of("tag3"));
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a REVIEW release", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tags
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", Map.of(), templateId, Set.of("tag2", "tag3"));

        // Search with OR semantics (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertEquals(2, matchingReleasesOr.size());

        matchingReleasesOr = Main.apiSearchByAudience(Set.of("tag3"), false);
        assertEquals(1, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId2));

        // Search with AND semantics (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId));

        matchingReleasesAnd = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId2));
    }
}