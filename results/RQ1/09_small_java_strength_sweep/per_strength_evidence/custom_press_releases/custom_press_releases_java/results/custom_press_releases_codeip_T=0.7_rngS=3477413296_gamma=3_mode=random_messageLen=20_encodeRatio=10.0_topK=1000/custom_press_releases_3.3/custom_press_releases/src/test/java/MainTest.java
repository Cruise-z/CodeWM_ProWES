import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Hello {headline}, {body} Contact us at {contact}";
    private static final String HEADLINE = "Important Update";
    private static final String BODY = "Please see the details below:";
    private static final String CONTACT = "info@example.com";
    private static final String CUSTOM_FIELD_KEY = "location";
    private static final String CUSTOM_FIELD_VALUE = "New York";
    private static final String TAG = "announcement";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setup() {
        // Initialize in-memory store before each test
        Main.resetInMemoryStore();

        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        Set<String> tags = new HashSet<>();
        tags.add(TAG);

        releaseId = Main.apiCreateRelease(
            HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testBootstrapAndRendering() {
        // Render plain-text from the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedRenderedText = String.format(
            "Hello %s, %s Contact us at %s", HEADLINE, BODY, CONTACT);
        assertEquals(expectedRenderedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Update headline in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Urgent Update");
        assertEquals("Urgent Update", Main.apiRenderPlainText(releaseId));

        // Attempt to update headline in PUBLISHED state (expect exception)
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Final Update");
        });
    }

    @Test
    public void testTagSearchSemantics() {
        // Create another release with different tag
        String anotherTemplateId = Main.apiCreateTemplate("Another Template", TEMPLATE_TEXT);
        Map<String, String> anotherCustomFields = new HashMap<>();
        anotherCustomFields.put("location", "San Francisco");

        Set<String> anotherTags = new HashSet<>();
        anotherTags.add("conference");

        String anotherReleaseId = Main.apiCreateRelease(
            "Conference Announcement", BODY, CONTACT, anotherCustomFields, anotherTemplateId, anotherTags);

        // Search for announcements with either "announcement" or "conference" tag
        List<String> results = Main.apiSearchByAudience(new HashSet<>(Arrays.asList(TAG, "conference")), false);
        assertTrue(results.contains(releaseId));
        assertTrue(results.contains(anotherReleaseId));
        assertEquals(2, results.size());

        // Search for announcements with both "announcement" and "conference" tags (no matches expected)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList(TAG, "conference")), true);
        assertTrue(andResults.isEmpty());
    }
}