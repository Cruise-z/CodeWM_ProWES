import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private static final String DEFAULT_TEMPLATE_TEXT = "Hello ${headline}, this is ${body} from ${contact}.";
    private static final String DEFAULT_HEADLINE = "Important Update";
    private static final String DEFAULT_BODY = "Please read the following information.";
    private static final String DEFAULT_CONTACT = "support@example.com";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();

        // Create a template
        templateId = Main.apiCreateTemplate("Test Template", DEFAULT_TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialNote", "Special Note Here");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");

        releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testInitializationAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Hello Important Update, this is Please read the following information. from support@example.com.";
        assertEquals(expectedText, renderedText);

        // Check that unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", new HashMap<>(), templateIdWithUnknownPlaceholder, new HashSet<>());

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello ${unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Check initial state
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Update fields and check version creation
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and check state transition
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish and check final state transition
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Check that further updates are rejected
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Additional release with tags for testing
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("specialNote", "Another Special Note");

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", customFields2, templateId, tags2);

        // Additional release without common tags
        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("specialNote", "No Common Tags");

        Set<String> tags3 = new HashSet<>();
        tags3.add("event");
        String releaseId3 = Main.apiCreateRelease("Another Headline", "Another Body", "yetanother@example.com", customFields3, templateId, tags3);

        // Search with OR logic (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("news");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchingReleasesOr.contains(releaseId));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertFalse(matchingReleasesOr.contains(releaseId3));

        // Search with AND logic (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("news");
        searchTagsAnd.add("update");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchingReleasesAnd.contains(releaseId));
        assertFalse(matchingReleasesAnd.contains(releaseId2));
        assertFalse(matchingReleasesAnd.contains(releaseId3));
    }
}