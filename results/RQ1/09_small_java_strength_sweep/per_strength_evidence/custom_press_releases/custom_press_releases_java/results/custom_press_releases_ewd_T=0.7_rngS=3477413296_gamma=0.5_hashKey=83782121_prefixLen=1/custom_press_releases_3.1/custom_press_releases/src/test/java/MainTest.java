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
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String FIELD_KEY = "placeholder";
    private static final String FIELD_VALUE = "real";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(FIELD_KEY, FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("test");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testCreateTemplateAndRelease() {
        assertNotNull(templateId);
        assertNotNull(releaseId);
        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    public void testUpdateFieldAndSnapshotting() {
        Main.apiUpdateField(releaseId, "anotherKey", "anotherValue");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "anotherKey", "updatedValue"));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testPlaceholderRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a real test.", renderedText);
    }

    @Test
    public void testTagSearch() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("test");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTags, true);
        List<String> resultsOr = Main.apiSearchByAudience(searchTags, false);

        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId, resultsAnd.get(0));

        assertEquals(1, resultsOr.size());
        assertEquals(releaseId, resultsOr.get(0));
    }

    @Test
    public void testLifecycleTransitions() {
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", BODY, CONTACT, Map.of(), templateId, Set.of()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(HEADLINE, "", CONTACT, Map.of(), templateId, Set.of()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(HEADLINE, BODY, "", Map.of(), templateId, Set.of()));
    }
}