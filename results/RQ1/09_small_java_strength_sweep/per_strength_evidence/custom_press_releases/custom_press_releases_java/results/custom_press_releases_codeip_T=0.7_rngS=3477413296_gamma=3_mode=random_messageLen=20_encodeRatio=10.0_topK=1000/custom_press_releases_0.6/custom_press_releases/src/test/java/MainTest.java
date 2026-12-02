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
    private static final String TEMPLATE_TEXT = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final Map<String, String> CUSTOM_FIELDS = Map.of("field1", "value1", "field2", "value2");
    private static final Set<String> TAGS = Set.of("tag1", "tag2");

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplate() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);
        assertTrue(templateId.startsWith("template-"));
    }

    @Test
    public void testCreateRelease() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);
        assertTrue(releaseId.startsWith("release-"));
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testUpdateField() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.store.releases.get(releaseId).headline);
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        // Submit from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        // Attempt to submit a non-DRAFT release should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish a non-REVIEW release should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create two releases with different tags
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag1"));
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag2"));
        String releaseId3 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, Set.of("tag1", "tag2"));

        // Search with matchAll=false (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId3));
        assertFalse(resultsOr.contains(releaseId2));

        // Search with matchAll=true (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertTrue(resultsAnd.contains(releaseId3));
        assertFalse(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId2));
    }
}