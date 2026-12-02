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
    private static final String VALID_TAG1 = "Tag1";
    private static final String VALID_TAG2 = "Tag2";
    
    private String templateId;
    private String releaseId;

    @BeforeEach
    void setup() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();

        // Create a template
        templateId = Main.apiCreateTemplate("Sample Template", "Hello %headline%. This is %body%. Contact us via %contact%.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "Custom Value 1");
        customFields.put("custom2", "Custom Value 2");

        Set<String> tags = new HashSet<>();
        tags.add(VALID_TAG1);
        tags.add(VALID_TAG2);

        releaseId = Main.apiCreateRelease(
            VALID_HEADLINE,
            VALID_BODY,
            VALID_CONTACT,
            customFields,
            templateId,
            tags);
    }

    @Test
    void testResetInMemoryStore() {
        Main.resetInMemoryStore();
        assertThrows(IllegalArgumentException.class, () -> {
            Main.getTemplateById(templateId);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.getReleaseById(releaseId);
        });
    }

    @Test
    void testApiRenderPlainText() {
        // Initial plain text rendering
        String expectedRenderText = "Hello Valid Headline. This is Valid Body. Contact us via Valid Contact." +
                                  "Custom Value 1Custom Value 2";
        assertEquals(expectedRenderText, Main.apiRenderPlainText(releaseId));

        // Update headline and test rendering
        Main.apiUpdateField(releaseId, "HEADLINE", "Updated Headline");
        expectedRenderText = "Hello Updated Headline. This is Valid Body. Contact us via Valid Contact." +
                                  "Custom Value 1Custom Value 2";
        assertEquals(expectedRenderText, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleAndVersioning() {
        // Initial check for DRAFT state and no custom field update yet.
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
    
        // Update headline to move to the next version
        Main.apiUpdateField(releaseId, "HEADLINE", "New Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    
        // Attempt illegal update on PUBLISHED state and expect exception
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
    
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    
        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "HEADLINE", "Should not be possible");
        });
    }

    @Test
    void testApiSearchByAudience() {
        // Create another release with different tag to test searching.
        Map<String, String> secondCustomFields = new HashMap<>();
        secondCustomFields.put("custom3", "Custom Value 3");
        secondCustomFields.put("custom4", "Custom Value 4");

        Set<String> secondTags = new HashSet<>();
        secondTags.add(VALID_TAG2);

        Main.apiCreateRelease(
            VALID_HEADLINE,
            VALID_BODY + " Second",
            VALID_CONTACT + " Second",
            secondCustomFields,
            templateId,
            secondTags
        );

        // AND search
        assertTrue(Main.apiSearchByAudience(secondTags, true).size() > 0, "Should find the second release");

        // OR search
        assertTrue(Main.apiSearchByAudience(secondTags, false).size() > 1, "Should find the second and the original releases");
    }
}