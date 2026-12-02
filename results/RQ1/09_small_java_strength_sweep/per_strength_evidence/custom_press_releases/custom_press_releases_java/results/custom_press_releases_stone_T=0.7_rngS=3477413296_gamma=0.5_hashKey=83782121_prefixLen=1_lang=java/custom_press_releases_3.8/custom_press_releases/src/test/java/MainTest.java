import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease("Headline", "Body", "Contact", customFields, templateId, Set.of("tag1"));
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a test template.", renderedText);
    }

    @Test
    public void testUpdateFieldsWithVersioning() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "initial");

        String releaseId = Main.apiCreateRelease("Headline", "Initial Body", "Initial Contact", customFields, templateId, Set.of("tag1"));
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a initial template.", renderedText); // Custom fields are not updated

        Main.apiUpdateField(releaseId, "placeholder", "updated");

        String renderedTextUpdated = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a updated template.", renderedTextUpdated);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Arrays.asList(1, 2, 3, 4), versionNumbers); // 1 initial, 1 per update
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease("Headline", "Body", "Contact", customFields, templateId, Set.of("tag1"));
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("placeholder", "test");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", customFields1, templateId, Set.of("tag1", "tag2"));
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("placeholder", "test");

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", customFields2, templateId, Set.of("tag3", "tag4"));
        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("placeholder", "test");

        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", customFields3, templateId, Set.of("tag2", "tag3"));
        assertNotNull(releaseId3);

        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(Arrays.asList(releaseId3), searchResultsAnd);

        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tag2", "tag3"), false);
        assertEquals(Arrays.asList(releaseId1, releaseId2, releaseId3), searchResultsOr);

        searchResultsAnd = Main.apiSearchByAudience(Set.of("tag5"), true);
        assertTrue(searchResultsAnd.isEmpty());

        searchResultsOr = Main.apiSearchByAudience(Set.of("tag5"), false);
        assertTrue(searchResultsOr.isEmpty());
    }
}