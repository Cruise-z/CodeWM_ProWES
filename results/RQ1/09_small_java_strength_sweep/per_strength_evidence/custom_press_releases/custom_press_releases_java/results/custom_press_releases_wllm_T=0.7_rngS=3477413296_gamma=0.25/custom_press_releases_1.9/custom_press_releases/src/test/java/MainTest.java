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
    private static final String TEMPLATE_TEXT = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final Set<String> TAGS = new HashSet<>(List.of("tag1", "tag2"));
    private static final Map<String, String> CUSTOM_FIELDS = new HashMap<>();

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
    }

    @Test
    public void testInitializationAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact";
        assertEquals(expectedText, renderedText);

        // Verify placeholders remain unchanged for unknown keys
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateIdWithUnknownPlaceholder, TAGS);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        String expectedTextWithUnknownPlaceholder = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nUnknown: ${unknown}";
        assertEquals(expectedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Initial state is DRAFT
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "customField", "Custom Value");

        // Submit and transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish and transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify versions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4, 5), versionNumbers);

        // Check that further updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create additional releases with different tags
        String releaseId2 = Main.apiCreateRelease("Other Headline", "Other Body", "Other Contact", CUSTOM_FIELDS, templateId, new HashSet<>(List.of("tag2", "tag3")));
        String releaseId3 = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", CUSTOM_FIELDS, templateId, new HashSet<>(List.of("tag1", "tag2", "tag3")));

        // Search with matchAll=false (OR semantics)
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertTrue(searchResultsOr.containsAll(List.of(releaseId, releaseId2, releaseId3)));

        // Search with matchAll=true (AND semantics)
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertTrue(searchResultsAnd.containsAll(List.of(releaseId, releaseId3)));
        assertFalse(searchResultsAnd.contains(releaseId2));
    }
}