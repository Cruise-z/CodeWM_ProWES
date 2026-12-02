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
            Main.apiUpdateField(releaseId, "state", "INVALID_STATE");
        });

        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Updated Headline");
        });

        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Yet Another Updated Headline");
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

        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "Example Body 1", "Example Contact 1", customFields, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "Example Body 2", "Example Contact 2", customFields, templateId, tags2);

        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags2, false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags2, true);
        assertTrue(matchingReleasesAnd.contains(releaseId2));
        assertTrue(!matchingReleasesAnd.contains(releaseId1));
    }
}