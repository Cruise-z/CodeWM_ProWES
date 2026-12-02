import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is an ${example} template.");
        assertEquals("1", templateId);
    }

    @Test
    public void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is an ${example} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("example", "sample");
        Set<String> tags = new HashSet<>();
        tags.add("sample-tag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);
        assertEquals("1", releaseId);
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is an ${example} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("example", "sample");
        Set<String> tags = new HashSet<>();
        tags.add("sample-tag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is an sample template.", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is an ${example} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("example", "sample");
        Set<String> tags = new HashSet<>();
        tags.add("sample-tag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is an sample template.", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(2));

        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "state", "Published");
        });

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Updated Headline");
        });
    }

    @Test
    public void testApiSubmitPublish() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is an ${example} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("example", "sample");
        Set<String> tags = new HashSet<>();
        tags.add("sample-tag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });

        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "This is an ${example} template.");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("example", "sample");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId, tags2);

        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId1, resultsAnd.get(0));

        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}