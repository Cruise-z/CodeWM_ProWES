import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Hello {headline}, {body} Contact us at {contact}";
    private static final String HEADLINE = "Important Update";
    private static final String BODY = "Please read the new guidelines.";
    private static final String CONTACT = "info@example.com";
    private static final String CUSTOM_FIELD_KEY = "field1";
    private static final String CUSTOM_FIELD_VALUE = "value1";

    private String templateId;
    private String releaseId;

    @BeforeEach
    void setUp() {
        // Initialize in-memory store before each test
        Main.resetInMemoryStore();

        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    void testApiRenderPlainText() {
        // Render plain text and verify placeholders are correctly substituted
        String expectedRenderedText = "Hello Important Update, Please read the new guidelines. Contact us at info@example.com";
        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        // Update fields and verify a new version is created
        Main.apiUpdateField(releaseId, "headline", "Urgent Update");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Attempt to update fields after submission should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Final Update"));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to publish a release already published should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    void testApiSearchByAudience() {
        // Create another release with different tags
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field2", "value2");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag3");
        tags2.add("tag4");

        String releaseId2 = Main.apiCreateRelease("New Release", "New content", "contact@newexample.com", customFields2, templateId, tags2);

        // Search with AND (matchAll=true)
        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("tag1");
        searchTags1.add("tag2");
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(searchTags1, true));

        // Search with AND (matchAll=true) where no release matches
        searchTags1.add("tag3");
        assertTrue(Main.apiSearchByAudience(searchTags1, true).isEmpty());

        // Search with OR (matchAll=false)
        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("tag1");
        searchTags2.add("tag3");
        assertEquals(List.of(releaseId, releaseId2), Main.apiSearchByAudience(searchTags2, false));
    }
}