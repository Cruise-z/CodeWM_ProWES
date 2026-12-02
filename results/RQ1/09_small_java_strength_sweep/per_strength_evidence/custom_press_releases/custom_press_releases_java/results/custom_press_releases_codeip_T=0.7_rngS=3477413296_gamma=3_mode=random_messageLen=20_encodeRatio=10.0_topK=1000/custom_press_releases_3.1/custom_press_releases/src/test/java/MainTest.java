import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Hello ${headline}, here is the ${body} and contact ${contact}";
    private static final String HEADLINE = "Important Update";
    private static final String BODY = "Please see the details below";
    private static final String CONTACT = "contact@example.com";
    private static final String CUSTOM_FIELD_KEY = "location";
    private static final String CUSTOM_FIELD_VALUE = "New York";
    private static final String TAG = "important";
    private static final String UPDATED_HEADLINE = "Urgent Important Update";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add(TAG);
        releaseId = Main.apiCreateRelease(
                HEADLINE,
                BODY,
                CONTACT,
                customFields,
                templateId,
                tags
        );
    }

    @Test
    public void testBootstrapAndRendering() {
        // Verify rendering
        String expectedOutput = "Hello Important Update, here is the Please see the details below and contact contact@example.com";
        assertEquals(expectedOutput, Main.apiRenderPlainText(releaseId));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Initial state check
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update headline
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Attempt illegal update (should throw exception in PUBLISHED state after publishing)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Illegal Update");
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tags for testing
        Set<String> differentTags = new HashSet<>();
        differentTags.add("urgent");
        differentTags.add(TAG);
        Main.apiCreateRelease(
                UPDATED_HEADLINE,
                BODY,
                CONTACT,
                new HashMap<>(),
                templateId,
                differentTags
        );

        // AND search
        List<String> andSearchResult = Main.apiSearchByAudience(differentTags, true);
        assertEquals(1, andSearchResult.size());
        assertTrue(andSearchResult.contains(releaseId));

        // OR search
        Set<String> orSearchTags = new HashSet<>();
        orSearchTags.add("urgent");
        orSearchTags.add("important");
        List<String> orSearchResult = Main.apiSearchByAudience(orSearchTags, false);
        assertEquals(2, orSearchResult.size());
        assertTrue(orSearchResult.contains(releaseId));
    }
}