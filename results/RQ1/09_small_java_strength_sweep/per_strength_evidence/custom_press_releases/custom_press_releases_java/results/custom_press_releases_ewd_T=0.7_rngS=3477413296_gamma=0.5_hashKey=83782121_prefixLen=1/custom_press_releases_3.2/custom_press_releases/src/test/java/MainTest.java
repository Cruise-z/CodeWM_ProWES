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
    private static final String TEMPLATE_TEXT = "This is a ${placeholder} test.";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "This is the body.";
    private static final String CONTACT = "contact@example.com";
    private static final String FIELD_KEY = "placeholder";
    private static final String FIELD_VALUE = "real";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = createTemplate();
        releaseId = createRelease(templateId);
    }

    @Test
    public void testCreateTemplateAndRelease() {
        assertNotNull(templateId);
        assertNotNull(releaseId);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        Main.apiUpdateField(releaseId, FIELD_KEY, FIELD_VALUE);
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a real test.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, FIELD_KEY, "anotherValue"));
    }

    @Test
    public void testAudienceTagSearch() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("testTag");

        List<String> resultsAnd = Main.apiSearchByAudience(searchTags, true);
        assertTrue(resultsAnd.isEmpty(), "No results expected for AND search with non-matching tags");

        searchTags.clear();
        searchTags.add("testTag1");
        searchTags.add("testTag2");

        List<String> resultsOr = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, resultsOr.size(), "One result expected for OR search with partially matching tags");
    }

    private String createTemplate() {
        return Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
    }

    private String createRelease(String templateId) {
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("testTag1");
        tags.add("testTag2");

        return Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }
}