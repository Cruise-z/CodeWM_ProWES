import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "This is a ${headline}. Body: ${body}, Contact: ${contact}";
    private static final String HEADLINE = "Important Announcement";
    private static final String BODY = "This is the detailed content of the announcement.";
    private static final String CONTACT = "contact@example.com";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = createRelease(HEADLINE, BODY, CONTACT, templateId, Set.of("general", "announcements"), Map.of());
    }

    @Test
    public void testCreateAndRenderTemplate() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(String.format("This is a %s. Body: %s, Contact: %s", HEADLINE, BODY, CONTACT), renderedText);
    }

    @Test
    public void testUpdateFieldsWithVersioning() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(String.format("This is a %s. Body: %s, Contact: %s", newHeadline, BODY, CONTACT), renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Newer Headline"),
                "Updates should not be possible after publishing.");
    }

    @Test
    public void testInvalidStateTransitions() {
        Main.apiSubmit(releaseId);
        
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId),
                "Transition should not allow direct from DRAFT to PUBLISHED.");

        Main.apiPublish(releaseId);
        
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId),
                "Transition should not allow PUBLISHED to REVIEW.");

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId),
                "Transition should not allow PUBLISHED to DRAFT.");
    }

    @Test
    public void testAudienceTagSearch() {
        String anotherTemplateId = Main.apiCreateTemplate("Another Template", "This is ${headline} with tags.");
        String anotherReleaseId = createRelease(
                "Event Update", "Event details here.", "event@host.com", anotherTemplateId, Set.of("event", "announcements"), Map.of());
        String yetAnotherReleaseId = createRelease(
                "General News", "General news here.", "general@host.com", templateId, Set.of("general"), Map.of());
        String noMatchReleaseId = createRelease(
                "No Matching Tags", "No match here.", "no@host.com", templateId, Set.of("unrelated", "tags"), Map.of());
        String multiTagReleaseId = createRelease(
                "Multiple Matches", "Matches here.", "multi@host.com", templateId, Set.of("general", "event"), Map.of());
        String emptyTagsReleaseId = createRelease(
                "Empty Tags", "Empty tags here.", "empty@host.com", templateId, Set.of(), Map.of());
        String allTagsReleaseId = createRelease(
                "All Tags Match", "All match here.", "all@host.com", templateId, Set.of("general", "announcements"), Map.of());

        Set<String> searchTags = Set.of("general", "announcements");
        List<String> results = Main.apiSearchByAudience(searchTags, true);

        assertEquals(Arrays.asList(allTagsReleaseId, releaseId), results);

        searchTags = Set.of("general", "event");
        results = Main.apiSearchByAudience(searchTags, false);

        assertEquals(Arrays.asList(multiTagReleaseId, yetAnotherReleaseId, releaseId, emptyTagsReleaseId, allTagsReleaseId), results);

        searchTags = Set.of("unrelated");
        results = Main.apiSearchByAudience(searchTags, true);

        assertEquals(Arrays.asList(noMatchReleaseId), results);

        searchTags = Set.of("unrelated");
        results = Main.apiSearchByAudience(searchTags, false);

        assertEquals(Arrays.asList(noMatchReleaseId), results);

        searchTags = Set.of("unrelated", "tags");
        results = Main.apiSearchByAudience(searchTags, true);

        assertEquals(Arrays.asList(noMatchReleaseId), results);

        searchTags = Set.of("unrelated", "tags");
        results = Main.apiSearchByAudience(searchTags, false);

        assertEquals(Arrays.asList(noMatchReleaseId), results);

    }

    private String createRelease(
            String headline, String body, String contact, String templateId, Set<String> tags, Map<String, String> customFields) {
        return Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
    }
}