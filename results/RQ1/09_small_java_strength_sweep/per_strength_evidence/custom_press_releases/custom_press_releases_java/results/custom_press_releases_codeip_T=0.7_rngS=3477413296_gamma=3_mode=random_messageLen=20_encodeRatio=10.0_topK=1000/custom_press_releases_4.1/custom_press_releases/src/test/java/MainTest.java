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
    private static final String VALID_TEMPLATE_TEXT = "{{HEADLINE}} - {{BODY}} - Contact: {{CONTACT}}";
    private static final String CUSTOM_FIELD_KEY = "CustomKey";
    private static final String CUSTOM_FIELD_VALUE = "CustomValue";
    private static final String TAG_A = "TagA";
    private static final String TAG_B = "TagB";

    private String templateId;
    private String releaseId;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();

        // Create a template
        templateId = Main.apiCreateTemplate(VALID_TEMPLATE_NAME, VALID_TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add(TAG_A);
        tags.add(TAG_B);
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
        // Verify initial rendering
        String expectedRenderedText = String.format("%s - %s - Contact: %s", VALID_HEADLINE, VALID_BODY, VALID_CONTACT);
        assertEquals(expectedRenderedText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Attempt illegal lifecycle transitions
        assertThrows(RuntimeException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(RuntimeException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    void testTagSearchSemantics() {
        // Create another release with different tags for testing
        Set<String> differentTags = new HashSet<>();
        differentTags.add(TAG_A);
        Main.apiCreateRelease(
                "Different Headline",
                "Different Body",
                "Different Contact",
                new HashMap<>(),
                templateId,
                differentTags);

        // AND search
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(new HashSet<>(Set.of(TAG_A, TAG_B)), true));

        // OR search
        assertEquals(List.of(1, 2), Main.apiSearchByAudience(new HashSet<>(Set.of(TAG_A, TAG_C)), false));
    }

    private static final String TAG_C = "TagC";
}