import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String TEMPLATE_NAME = "Announcement";
    private static final String TEMPLATE_TEXT = "Hello {headline}, {body} Contact us at {contact}";
    private static final String HEADLINE = "Important Update";
    private static final String BODY = "Please read the new terms of service.";
    private static final String CONTACT = "info@example.com";
    private static final String CUSTOM_FIELD_KEY = "location";
    private static final String CUSTOM_FIELD_VALUE = "New York";
    private static final Set<String> AUDIENCE_TAGS = Set.of("customers", "staff");

    private String templateId;
    private String releaseId;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();
        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, AUDIENCE_TAGS);
    }

    @Test
    void testBootstrapAndRendering() {
        // Verify rendering
        String expectedOutput = "Hello Important Update, Please read the new terms of service. Contact us at info@example.com";
        assertEquals(expectedOutput, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Urgent Important Update");
        assertEquals("Urgent Important Update", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit for review and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in published state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Error"));
    }

    @Test
    void testTagSearchSemantics() {
        // Create another release with different tags
        Set<String> differentTags = Set.of("customers", "partners");
        Map<String, String> differentCustomFields = new HashMap<>();
        differentCustomFields.put("location", "San Francisco");
        String differentReleaseId = Main.apiCreateRelease(
                "Partnership Announcement",
                "New partnership with Acme Corp.",
                "partners@acme.com",
                differentCustomFields,
                templateId,
                differentTags
        );

        // Search with AND semantics
        List<String> andSearchResult = Main.apiSearchByAudience(AUDIENCE_TAGS, true);
        assertEquals(List.of(releaseId), andSearchResult);

        // Search with OR semantics
        List<String> orSearchResult = Main.apiSearchByAudience(Set.of("customers"), false);
        assertTrue(orSearchResult.containsAll(List.of(releaseId, differentReleaseId)));

        // Ensure deterministic ordering
        assertEquals(List.of(differentReleaseId, releaseId), orSearchResult);
    }
}