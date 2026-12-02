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
                VALID_HEADLINE,
                VALID_BODY,
                VALID_CONTACT,
                new HashMap<>(),
                templateId,
                VALID_TAGS
        );
    }

    @Test
    void testBootstrapAndRendering() {
        // Verify initial rendering
        String expectedRenderedText = String.format(
                "Hello %s, here is the %s and contact %s",
                VALID_HEADLINE,
                VALID_BODY,
                VALID_CONTACT
        );

        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        // Update headline in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.getReleaseById(releaseId).getHeadline());
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Attempt to update headline in REVIEW state and expect success
        Main.apiSubmit(releaseId);
        Main.apiUpdateField(releaseId, "headline", "Second Updated Headline");
        assertEquals("Second Updated Headline", Main.getReleaseById(releaseId).getHeadline());
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));

        // Attempt to update headline in PUBLISHED state and expect exception
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should not be updated"));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create another release with different tags for testing
        String releaseId2 = Main.apiCreateRelease(
                "Another Release Headline",
                "Another Release Body",
                "Another Release Contact",
                new HashMap<>(),
                templateId,
                new HashSet<>(Set.of("tag1", "differentTag"))
        );

        // Create another release with all the same tags for testing
        String releaseId3 = Main.apiCreateRelease(
                "Yet Another Release Headline",
                "Yet Another Release Body",
                "Yet Another Release Contact",
                new HashMap<>(),
                templateId,
                new HashSet<>(Set.of("tag1", "tag2"))
        );

        // AND search
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(VALID_TAGS, true));

        // OR search
        assertTrue(Main.apiSearchByAudience(VALID_TAGS, false).size() >= 3);

        // Ensure deterministic order (assuming natural order by releaseId)
        assertEquals(List.of(releaseId, releaseId2, releaseId3),
                     Main.apiSearchByAudience(VALID_TAGS, false));
    }

    // Helper method to get release by id (not part of public API in design)
    private Release getReleaseById(String id) {
        return Main.store.releases.get(id);
    }
}