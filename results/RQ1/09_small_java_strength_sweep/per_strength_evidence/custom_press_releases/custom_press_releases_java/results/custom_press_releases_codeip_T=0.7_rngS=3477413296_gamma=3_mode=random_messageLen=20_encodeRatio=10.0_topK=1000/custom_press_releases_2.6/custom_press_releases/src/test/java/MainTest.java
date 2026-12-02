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
    private static final String UPDATED_HEADLINE = "Urgent Important Update";

    private String templateId;
    private String releaseId;

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
        // Create a template
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("important");
        tags.add("guidelines");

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
    void testBootstrapAndRendering() {
        // Verify initial creation of template and release
        assertNotNull(templateId);
        assertNotNull(releaseId);

        // Render the plain text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Important Update, Please read the new guidelines. Contact us at info@example.com", renderedText);

        // Update a field and verify the render again
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Urgent Important Update, Please read the new guidelines. Contact us at info@example.com", renderedText);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update some fields and verify a snapshot is created
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Try to update fields after submission should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Updated body");
        });

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update fields after publishing should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        });
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create another release with different tags for testing
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("custom1", "value3");
        customFields2.put("custom2", "value4");

        Set<String> tags2 = new HashSet<>();
        tags2.add("important");
        tags2.add("new");

        String releaseId2 = Main.apiCreateRelease(
                "Second Release",
                "Second release content.",
                "second@example.com",
                customFields2,
                templateId,
                tags2
        );

        // Search with AND (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("important", "guidelines")), true);
        assertEquals(Collections.singletonList(releaseId), matchingReleasesAnd);

        // Search with OR (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("important", "new")), false);
        assertEquals(List.of(releaseId, releaseId2), matchingReleasesOr);
    }
}