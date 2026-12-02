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

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();

        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String expectedRenderedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Custom Value";
        String actualRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, actualRenderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit transition from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish transition from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testVersionHistory() {
        // Initial version snapshot after creation
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());

        // Update fields to create a new version snapshot
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Verify version numbers
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
    }

    @Test
    public void testAudienceTagSearch() {
        // Search with AND semantics (matchAll=true)
        Set<String> andTags = new HashSet<>();
        andTags.add("audience1");
        andTags.add("audience2");
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId));

        // Search with OR semantics (matchAll=false)
        Set<String> orTags = new HashSet<>();
        orTags.add("audience1");
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(1, orResults.size());
        assertTrue(orResults.contains(releaseId));

        // Search with non-matching tag
        Set<String> nonMatchTags = new HashSet<>();
        nonMatchTags.add("nonexistentTag");
        List<String> nonMatchResults = Main.apiSearchByAudience(nonMatchTags, true);
        assertTrue(nonMatchResults.isEmpty());
    }
}