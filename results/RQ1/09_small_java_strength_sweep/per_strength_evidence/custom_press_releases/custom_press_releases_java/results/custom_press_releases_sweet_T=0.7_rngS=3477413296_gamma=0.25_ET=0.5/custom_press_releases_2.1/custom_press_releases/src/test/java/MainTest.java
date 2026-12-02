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
    private static final String TEMPLATE_TEXT = "Hello, ${name}! Contact us at ${contact}.";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "This is a test body.";
    private static final String CONTACT = "test@example.com";
    private static final Set<String> TAGS = new HashSet<>(List.of("test", "example"));
    private static final Map<String, String> CUSTOM_FIELDS = new HashMap<>(Map.of("name", "John Doe"));

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        // Create release
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, John Doe! Contact us at test@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        // Create release
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));

        // Verify invalid transition
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        // Create release with tags
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId1);

        // Create another release with different tags
        Set<String> differentTags = new HashSet<>(List.of("example", "different"));
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, differentTags);
        assertNotNull(releaseId2);

        // Search with OR semantics (matchAll=false)
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("test")), false);
        assertEquals(List.of(releaseId1, releaseId2), searchResultsOr);

        // Search with AND semantics (matchAll=true)
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("test", "example")), true);
        assertEquals(List.of(releaseId1), searchResultsAnd);
    }
}