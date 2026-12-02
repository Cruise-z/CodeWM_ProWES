import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String DEFAULT_HEADLINE = "Default Headline";
    private static final String DEFAULT_BODY = "Default Body";
    private static final String DEFAULT_CONTACT = "contact@example.com";
    private static final String DEFAULT_TEMPLATE_NAME = "Default Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "{{headline}} - {{body}} - Contact: {{contact}} - {{customField}}";

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedRenderedText = DEFAULT_HEADLINE + " - " + DEFAULT_BODY + " - Contact: " + DEFAULT_CONTACT + " - Custom Value";
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholder remains unchanged
        String templateWithUnknownPlaceholder = "{{unknownPlaceholder}} - " + DEFAULT_TEMPLATE_TEXT;
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateWithUnknownPlaceholderId, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        String expectedRenderedTextWithUnknownPlaceholder = "{{unknownPlaceholder}} - " + expectedRenderedText;
        assertEquals(expectedRenderedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        Main.apiUpdateField(releaseId, "customField", "Updated Custom Value");

        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size()); // Initial creation + 2 updates

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update after publishing
        Exception exception = assertThrows(UnsupportedOperationException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempted Update");
        });
        assertEquals("Release is already published.", exception.getMessage());

        // Attempt to publish from draft
        String anotherReleaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);
        Main.apiSubmit(anotherReleaseId); // Change to REVIEW state
        Main.apiPublish(anotherReleaseId);
        Exception illegalTransitionException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiSubmit(anotherReleaseId);
        });
        assertEquals("Illegal state transition", illegalTransitionException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("test", "example"));
        String releaseId1 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("test", "unique"));
        String releaseId2 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("example"));
        String releaseId3 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields3, templateId, tags3);

        // Search with AND semantics (matchAll = true)
        List<String> andSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("test", "example")), true);
        assertEquals(1, andSearchResult.size());
        assertTrue(andSearchResult.contains(releaseId1));

        // Search with OR semantics (matchAll = false)
        List<String> orSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("test")), false);
        assertEquals(2, orSearchResult.size());
        assertTrue(orSearchResult.contains(releaseId1));
        assertTrue(orSearchResult.contains(releaseId2));
    }
}