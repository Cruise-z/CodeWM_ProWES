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
    private static final String VALID_TEMPLATE_TEXT = "{{headline}} - {{body}} - {{contact}}";
    
    private static final String UPDATED_HEADLINE = "Updated Headline";
    
    private String templateId;
    private String releaseId;

    @BeforeEach
    void setup() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();
        
        // Create a valid template
        templateId = Main.apiCreateTemplate(VALID_TEMPLATE_NAME, VALID_TEMPLATE_TEXT);
        
        // Create a valid release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        releaseId = Main.apiCreateRelease(
                VALID_HEADLINE,
                VALID_BODY,
                VALID_CONTACT,
                customFields,
                templateId,
                tags);
    }

    @Test
    void testBootstrapAndRendering() {
        // Verify rendering
        String expectedRenderedText = String.format("%s - %s - %s", VALID_HEADLINE, VALID_BODY, VALID_CONTACT);
        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        // Update release headline
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(1)); // Initial snapshot
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(2)); // Updated snapshot

        // Attempt to update release when published should fail
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "New Headline");
        });
    }

    @Test
    void testTagSearchSemantics() {
        // Create another release with different tags
        Map<String, String> otherCustomFields = new HashMap<>();
        otherCustomFields.put("custom3", "value3");
        Set<String> otherTags = new HashSet<>();
        otherTags.add("tag1");  // Shared tag with previous release
        otherTags.add("tag3");  // Exclusive tag

        String otherReleaseId = Main.apiCreateRelease(
                VALID_HEADLINE,
                VALID_BODY,
                VALID_CONTACT,
                otherCustomFields,
                templateId,
                otherTags);

        // Tag search with AND (matchAll=true)
        assertEquals(List.of(otherReleaseId), Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), true));

        // Tag search with OR (matchAll=false)
        assertEquals(List.of(releaseId, otherReleaseId), Main.apiSearchByAudience(new HashSet<>(Set.of("tag1")), false));
    }
}