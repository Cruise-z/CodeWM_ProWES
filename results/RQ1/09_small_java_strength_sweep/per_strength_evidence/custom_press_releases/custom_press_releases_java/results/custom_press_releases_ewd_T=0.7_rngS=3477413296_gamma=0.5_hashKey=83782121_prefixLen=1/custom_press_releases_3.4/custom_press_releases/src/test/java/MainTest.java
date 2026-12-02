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
    private static final String CUSTOM_FIELD_KEY = "placeholder";
    private static final String CUSTOM_FIELD_VALUE = "customized";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        Map<String, String> customFields = Map.of(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = Set.of("test", "example");

        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testCreateTemplateAndRelease() {
        assertNotNull(templateId);
        assertNotNull(releaseId);

        assertEquals(TEMPLATE_NAME, Main.STORE.templates.get(templateId).name);
        assertEquals(TEMPLATE_TEXT, Main.STORE.templates.get(templateId).text);
    }

    @Test
    public void testRenderPlainText() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a customized test.", renderedText);
    }

    @Test
    public void testUpdateField() {
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "updated");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a updated test.", renderedText);
    }

    @Test
    public void testUpdateFieldAfterPublishShouldFail() {
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalArgumentException.class, () -> 
            Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "updated"));
    }

    @Test
    public void testSubmitAndPublishLifecycle() {
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testInvalidLifecycleTransitions() {
        assertThrows(IllegalArgumentException.class, () ->
            Main.apiPublish(releaseId)); // Can't go directly to published from draft

        Main.apiSubmit(releaseId);
        assertThrows(IllegalArgumentException.class, () ->
            Main.apiSubmit(releaseId)); // Can't resubmit from review
    }

    @Test
    public void testSearchByAudience() {
        Set<String> searchTags = Set.of("test");
        List<String> results = Main.apiSearchByAudience(searchTags, true);

        assertEquals(1, results.size());
        assertEquals(releaseId, results.get(0));

        searchTags = Set.of("nonexistent");
        results = Main.apiSearchByAudience(searchTags, true);

        assertTrue(results.isEmpty());
    }

    @Test
    public void testVersioning() {
        Main.apiUpdateField(releaseId, "anotherKey", "anotherValue");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        assertEquals(1, versionNumbers.get(0));
        assertEquals(2, versionNumbers.get(1));
    }
}