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
    private static final String TEMPLATE_TEXT = "Hello, {name}! Contact us at {contact}.";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "This is a test body.";
    private static final String CONTACT = "test@example.com";
    private static final String FIELD_KEY = "name";
    private static final String NEW_VALUE = "John Doe";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(FIELD_KEY, "Jane Doe");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Jane Doe! Contact us at test@example.com.", renderedText);

        // Update field and check rendering again
        Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, John Doe! Contact us at test@example.com.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit should transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Update should fail in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE));

        // Submit should fail in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Publish should fail in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioning() {
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(Integer.valueOf(1), versionNumbers.get(0));

        // Update field and check versioning
        Main.apiUpdateField(releaseId, FIELD_KEY, NEW_VALUE);
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(Integer.valueOf(2), versionNumbers.get(1));
    }

    @Test
    public void testAudienceTagSearch() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("test");

        // Search with matchAll=false should return the release
        List<String> results = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, results.size());
        assertTrue(results.contains(releaseId));

        // Search with matchAll=true should return the release
        results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, results.size());
        assertTrue(results.contains(releaseId));

        // Add another tag and search with both tags
        searchTags.add("example");
        results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, results.size());
        assertTrue(results.contains(releaseId));

        // Search with an extra tag should return no results
        searchTags.add("nonexistent");
        results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(0, results.size());

        // Search with an extra tag using matchAll=false should still return the release
        results = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, results.size());
        assertTrue(results.contains(releaseId));
    }
}