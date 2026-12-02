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

        // Attempt illegal update (should throw exception)
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", HEADLINE);
        });

        // Publish
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt illegal update (should throw exception)
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", HEADLINE);
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create another release with different tag
        Set<String> differentTags = new HashSet<>();
        differentTags.add("urgent");

        Main.apiCreateRelease(
                "Urgent Notice",
                "Urgent message here",
                CONTACT,
                new HashMap<>(),
                templateId,
                differentTags
        );

        // Create another release with intersecting tag
        Set<String> intersectTags = new HashSet<>();
        intersectTags.add(TAG);
        intersectTags.add(differentTags.iterator().next());

        Main.apiCreateRelease(
                "Intersecting Tags Notice",
                "Message with intersecting tags",
                CONTACT,
                new HashMap<>(),
                templateId,
                intersectTags
        );

        // Search with AND (matchAll=true)
        List<String> andSearchResult = Main.apiSearchByAudience(intersectTags, true);
        assertEquals(1, andSearchResult.size());
        assertTrue(andSearchResult.contains(releaseId), "Expected the original release with intersecting tags");

        // Search with OR (matchAll=false)
        List<String> orSearchResult = Main.apiSearchByAudience(intersectTags, false);
        assertEquals(3, orSearchResult.size());
        assertTrue(orSearchResult.containsAll(Set.of(releaseId)), "Expected the original release with intersecting tags");
    }
}