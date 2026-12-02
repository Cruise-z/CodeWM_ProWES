import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String DEFAULT_HEADLINE = "Test Headline";
    private static final String DEFAULT_BODY = "Test Body";
    private static final String DEFAULT_CONTACT = "Test Contact";
    private static final String DEFAULT_TEMPLATE_NAME = "Test Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "${headline} ${body} ${contact}";

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Verify template ID allocation
        assertNotNull(templateId, "Template ID must not be null");

        // Prepare custom field
        Map<String, String> customFields = new HashMap<>();

        // Prepare tags
        Set<String> tags = new HashSet<>(List.of("Test", "Example"));

        // Create release
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Verify creation
        assertNotNull(releaseId, "Release ID must not be null");

        // Render plain text
        String plainText = Main.apiRenderPlainText(releaseId);

        // Verify rendered text
        String expectedText = DEFAULT_HEADLINE + " " + DEFAULT_BODY + " " + DEFAULT_CONTACT;
        assertEquals(expectedText, plainText, "Rendered plain text does not match expectations");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Prepare custom field
        Map<String, String> customFields = new HashMap<>();

        // Prepare tags
        Set<String> tags = new HashSet<>(List.of("Test", "Example"));

        // Create release
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated " + DEFAULT_HEADLINE);

        // Verify version count after the update
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size(), "There must be two versions");

        // Check state transitions
        Main.apiSubmit(releaseId);
        String statePostSubmit = Main.apiGetState(releaseId);
        assertEquals(Main.State.REVIEW.name(), statePostSubmit, "Release must transition to REVIEW state");

        Main.apiPublish(releaseId);
        String statePostPublish = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), statePostPublish, "Release must transition to PUBLISHED state");

        // Check rejected publication
        Exception e = assertThrows(UnsupportedOperationException.class, () -> Main.apiSubmit(releaseId));
        String expectedMessage = String.format("Can not transition release %s directly from %s to %s.",
                releaseId, Main.State.PUBLISHED, Main.State.REVIEW);
        assertEquals(expectedMessage, e.getMessage(), "Publication from wrong state did not throw expected error");
    }

    @Test
    public void testAudienceTagSearchSemantic() {
        // Prepare tags
        Set<String> tagsA = new HashSet<>(List.of("Test", "Example"));
        Set<String> tagsB = new HashSet<>(List.of("Test", "Different"));
        Set<String> searchTagsAND = new HashSet<>(List.of("Test", "Example"));
        Set<String> searchTagsOR = new HashSet<>(List.of("Example", "Different"));
        Set<String> searchNoMatch = new HashSet<>(List.of("Unrelated"));

        // Prepare custom field
        Map<String, String> customFields = new HashMap<>();

        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create releases
        String releaseIDA = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tagsA);
        String releaseIDB = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tagsB);

        // Perform search for AND
        List<String> resultAND = Main.apiSearchByAudience(searchTagsAND, true);

        // Verify result size and contents for AND
        assertEquals(1, resultAND.size(), "AND result should contain one release");
        assertTrue(resultAND.contains(releaseIDA), "AND result should contain the correct ID");

        // Perform search for OR
        List<String> resultOR = Main.apiSearchByAudience(searchTagsOR, false);

        // Verify result size and contents for OR
        assertEquals(2, resultOR.size(), "OR result should contain two releases");
        assertTrue(resultOR.contains(releaseIDA) && resultOR.contains(releaseIDB), "AND result should contain both IDs");

        // Perform search for no matches
        List<String> resultNone = Main.apiSearchByAudience(searchNoMatch, true);

        // Verify result is none for no matches
        assertEquals(0, resultNone.size(), "Search result should be zero when no matches exist.");
    }
}