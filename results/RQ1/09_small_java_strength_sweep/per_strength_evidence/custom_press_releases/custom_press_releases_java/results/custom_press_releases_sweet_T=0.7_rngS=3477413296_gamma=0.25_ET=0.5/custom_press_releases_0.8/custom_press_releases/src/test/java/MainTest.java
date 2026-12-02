import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom Field: ${customField}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom Field: Custom Value", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));

        // Version history should have 1 version initially
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());

        // Update in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Update in REVIEW state
        Main.apiSubmit(releaseId);
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags1);
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags2);
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags3);
        assertNotNull(releaseId3);

        // Search with AND semantics (matchAll = true)
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, matchedReleasesAnd.size());
        assertTrue(matchedReleasesAnd.contains(releaseId1));

        // Search with OR semantics (matchAll = false)
        List<String> matchedReleasesOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, matchedReleasesOr.size());
        assertTrue(matchedReleasesOr.contains(releaseId1));
        assertTrue(matchedReleasesOr.contains(releaseId2));

        // Search with tags not present in any release
        Set<String> nonExistentTags = new HashSet<>();
        nonExistentTags.add("tag5");

        List<String> matchedReleasesNonExistent = Main.apiSearchByAudience(nonExistentTags, false);
        assertEquals(0, matchedReleasesNonExistent.size());
    }
}