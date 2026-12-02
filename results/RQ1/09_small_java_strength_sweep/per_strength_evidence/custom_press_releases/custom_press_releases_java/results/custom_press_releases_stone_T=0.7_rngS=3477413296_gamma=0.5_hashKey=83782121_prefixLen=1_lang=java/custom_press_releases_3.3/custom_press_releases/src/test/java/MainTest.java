import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template1", "This is a ${placeholder} template.");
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
        String templateId = Main.apiCreateTemplate("Template1", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease("Headline", "Body", "Contact", customFields, templateId, Set.of("tag1"));
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "New Headline");
        Main.apiUpdateField(releaseId, "body", "New Body");
        Main.apiUpdateField(releaseId, "contact", "New Contact");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Template1", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("placeholder", "test");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", customFields1, templateId, Set.of("tag1", "tag2"));

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("placeholder", "test");

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", customFields2, templateId, Set.of("tag2", "tag3"));

        Set<String> searchTagsOr = new HashSet<>(Set.of("tag1"));
        searchTagsOr.addAll(Set.of("tag3"));
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultsOr.size());

        Set<String> searchTagsAnd = new HashSet<>(Set.of("tag2"));
        searchTagsAnd.addAll(Set.of("tag3"));
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId2, resultsAnd.get(0));
    }
}