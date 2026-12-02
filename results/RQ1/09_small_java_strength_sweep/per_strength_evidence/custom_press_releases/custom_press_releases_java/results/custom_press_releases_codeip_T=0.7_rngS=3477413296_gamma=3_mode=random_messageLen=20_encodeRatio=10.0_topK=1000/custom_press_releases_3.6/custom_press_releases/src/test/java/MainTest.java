// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String VALID_HEADLINE = "Valid Headline";
    private static final String VALID_BODY = "Valid Body";
    private static final String VALID_CONTACT = "Valid Contact";
    private static final String VALID_TEMPLATE_NAME = "Valid Template Name";
    private static final String VALID_TEMPLATE_TEXT = "Hello ${headline}, here is the ${body} and contact ${contact}";
    private static final Set<String> VALID_TAGS = new HashSet<>(Set.of("tag1", "tag2"));

    private String templateId;
    private String releaseId;

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
        // Create a template
        templateId = Main.apiCreateTemplate(VALID_TEMPLATE_NAME, VALID_TEMPLATE_TEXT);
        // Create a release using the template
        releaseId = Main.apiCreateRelease(
            VALID_HEADLINE, VALID_BODY, VALID_CONTACT, new HashMap<>(), templateId, VALID_TAGS
        );
    }

    @Test
    void testBootstrapAndRendering() {
        // Render the plain text of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Valid Headline, here is the Valid Body and contact Valid Contact", renderedText);

        // Update a field and verify the render changes accordingly
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Updated Headline, here is the Valid Body and contact Valid Contact", renderedText);

        // Verify that unknown placeholders remain unchanged
        Main.apiCreateTemplate("Template with unknown", "Unknown placeholder ${unknown}");
        String unknownTemplateId = Main.apiCreateTemplate("Template with unknown", "Unknown placeholder ${unknown}");
        String unknownReleaseId = Main.apiCreateRelease(
            "Unknown headline", "Unknown body", "Unknown contact", new HashMap<>(), unknownTemplateId, Set.of()
        );
        renderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Unknown placeholder ${unknown}", renderedText);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Initial state after creation is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update fields in PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not be updated");
        });

        // Verify version numbers
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create additional releases for testing
        String releaseId2 = Main.apiCreateRelease(
            "Second Headline", "Second Body", "Second Contact", new HashMap<>(), templateId, Set.of("tag1", "tag3")
        );

        // Create another template
        String templateId2 = Main.apiCreateTemplate("Second Template", "Second Template Text");
        // Create another release
        String releaseId3 = Main.apiCreateRelease(
            "Third Headline", "Third Body", "Third Contact", new HashMap<>(), templateId2, Set.of("tag4")
        );

        // AND search
        List<String> andSearchResult = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), true);
        assertEquals(List.of(releaseId2), andSearchResult);

        // OR search
        List<String> orSearchResult = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag4")), false);
        assertEquals(List.of(releaseId2, releaseId3), orSearchResult);
    }
}