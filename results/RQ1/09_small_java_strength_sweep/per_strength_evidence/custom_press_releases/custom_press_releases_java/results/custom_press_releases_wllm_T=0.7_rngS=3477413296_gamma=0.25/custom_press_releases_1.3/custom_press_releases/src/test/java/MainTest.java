import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Default Template";
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom Field: {{customField}}";
    private static final String HEADLINE = "Important Announcement";
    private static final String BODY = "This is the body of the announcement.";
    private static final String CONTACT = "contact@example.com";
    private static final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private static final Set<String> TAGS = new HashSet<>();
    private static final Set<String> SEARCH_TAGS_AND = new HashSet<>();
    private static final Set<String> SEARCH_TAGS_OR = new HashSet<>();

    static {
        CUSTOM_FIELDS.put("customField", "Custom Value");
        TAGS.add("tag1");
        TAGS.add("tag2");
        SEARCH_TAGS_AND.add("tag1");
        SEARCH_TAGS_AND.add("tag2");
        SEARCH_TAGS_OR.add("tag1");
        SEARCH_TAGS_OR.add("tag3");
    }

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertNotNull(releaseId);

        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "customField", "Updated Custom Value");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Important Announcement\nBody: This is the body of the announcement.\nContact: contact@example.com\nCustom Field: Custom Value";

        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", CUSTOM_FIELDS, templateId, new HashSet<>());

        // Test AND search
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(SEARCH_TAGS_AND, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId1));

        // Test OR search
        List<String> matchingReleasesOr = Main.apiSearchByAudience(SEARCH_TAGS_OR, false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
    }
}