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
        Set<String> audienceTags = new HashSet<>();
        audienceTags.add("tag1");
        audienceTags.add("tag2");
        releaseId = Main.apiCreateRelease(
            VALID_HEADLINE, VALID_BODY, VALID_CONTACT, customFields, templateId, audienceTags
        );
    }

    @Test
    void testResetInMemoryStore() {
        Main.resetInMemoryStore();
        assertThrows(IllegalArgumentException.class, () -> Main.getTemplateById(templateId));
        assertThrows(IllegalArgumentException.class, () -> Main.getReleaseById(releaseId));
    }

    @Test
    void testApiCreateTemplate() {
        assertNotNull(templateId);
        assertEquals("T_1", templateId);
    }

    @Test
    void testApiCreateRelease() {
        assertNotNull(releaseId);
        assertEquals("R_1", releaseId);
    }

    @Test
    void testApiRenderPlainText() {
        String expectedOutput = String.format("%s - %s - %s", VALID_HEADLINE, VALID_BODY, VALID_CONTACT);
        assertEquals(expectedOutput, Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testApiUpdateField() {
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        assertEquals(UPDATED_HEADLINE, Main.getReleaseById(releaseId).getHeadline());
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    void testApiUpdateFieldInPublishedRelease() {
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(UnsupportedOperationException.class, 
                     () -> Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE));
    }

    @Test
    void testApiSubmit() {
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
    }

    @Test
    void testApiPublish() {
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    void testApiGetState() {
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
    }

    @Test
    void testApiGetVersionNumbers() {
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
        Main.apiUpdateField(releaseId, "headline", UPDATED_HEADLINE);
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    void testApiSearchByAudienceWithMatchAll() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag1");
        searchTags.add("tag2");
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(searchTags, true));
    }

    @Test
    void testApiSearchByAudienceWithOrCondition() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag1");
        searchTags.add("tag3");
        assertEquals(List.of(releaseId), Main.apiSearchByAudience(searchTags, false));
    }

    @Test
    void testApiSearchByAudienceWithEmptyIntersection() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("tag3");
        searchTags.add("tag4");
        assertEquals(List.of(), Main.apiSearchByAudience(searchTags, true));
    }
}