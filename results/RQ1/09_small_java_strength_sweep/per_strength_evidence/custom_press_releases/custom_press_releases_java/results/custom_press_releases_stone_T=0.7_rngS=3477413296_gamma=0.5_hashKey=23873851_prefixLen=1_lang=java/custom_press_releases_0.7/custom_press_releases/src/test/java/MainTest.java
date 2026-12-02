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
    private static final String TEMPLATE_TEXT = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom Field: ${customField}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";
    private static final Set<String> TAGS = new HashSet<>(Set.of("test", "example"));
    private static final Set<String> SEARCH_TAGS_AND = new HashSet<>(Set.of("test", "example"));
    private static final Set<String> SEARCH_TAGS_OR = new HashSet<>(Set.of("test", "nonexistent"));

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
        // Verify rendering with placeholders
        String expectedRenderedText = "Headline: " + HEADLINE + "\nBody: " + BODY + "\nContact: " + CONTACT + "\nCustom Field: " + CUSTOM_FIELD_VALUE;
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = TEMPLATE_TEXT + "\nUnknown Placeholder: ${unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, new HashMap<>(), unknownTemplateId, TAGS);
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals(templateWithUnknownPlaceholder.replace("${headline}", HEADLINE)
                                                   .replace("${body}", BODY)
                                                   .replace("${contact}", CONTACT)
                                                   .replace("${unknown}", "${unknown}"), unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Verify initial state
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "Updated Custom Value");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(5, versionNumbers.size());

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create additional releases for testing
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("anotherField", "Another Value");
        Set<String> tags2 = new HashSet<>(Set.of("example", "another"));
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields2, templateId, tags2);

        // Search with AND semantics (all tags must match)
        List<String> andSearchResults = Main.apiSearchByAudience(SEARCH_TAGS_AND, true);
        assertEquals(1, andSearchResults.size());
        assertTrue(andSearchResults.contains(releaseId));

        // Search with OR semantics (at least one tag must match)
        List<String> orSearchResults = Main.apiSearchByAudience(SEARCH_TAGS_OR, false);
        assertEquals(2, orSearchResults.size());
        assertTrue(orSearchResults.contains(releaseId));
        assertTrue(orSearchResults.contains(releaseId2));
    }
}