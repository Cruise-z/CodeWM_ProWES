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
    private static final String TEMPLATE_TEXT = "Hello, ${name}! This is a ${type} message.";
    private static final String HEADLINE = "Important Announcement";
    private static final String BODY = "Please read this important information.";
    private static final String CONTACT = "contact@example.com";
    private static final String FIELD_KEY = "name";
    private static final String FIELD_VALUE = "John Doe";
    private static final String CUSTOM_FIELD_KEY = "type";
    private static final String CUSTOM_FIELD_VALUE = "press release";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("important");
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testCreateTemplateAndRelease() {
        assertNotNull(templateId);
        assertNotNull(releaseId);

        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());
        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateField() {
        Main.apiUpdateField(releaseId, FIELD_KEY, FIELD_VALUE);
        assertEquals(FIELD_VALUE, Main.apiRenderPlainText(releaseId).split("! ")[0].split(", ")[1]);

        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        Exception exception = assertThrows(IllegalStateException.class, () ->
                Main.apiUpdateField(releaseId, FIELD_KEY, "New Value"));
        assertEquals("Cannot update fields in REVIEW state", exception.getMessage());
    }

    @Test
    public void testLifecycleTransitions() {
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        Exception exception = assertThrows(IllegalStateException.class, () ->
                Main.apiSubmit(releaseId));
        assertEquals("Cannot submit from PUBLISHED state", exception.getMessage());

        exception = assertThrows(IllegalStateException.class, () ->
                Main.apiPublish(releaseId));
        assertEquals("Cannot publish from PUBLISHED state", exception.getMessage());
    }

    @Test
    public void testSearchByAudience() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("announcement");

        List<String> results = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, results.size());
        assertEquals(releaseId, results.get(0));

        searchTags.add("important");
        results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, results.size());
        assertEquals(releaseId, results.get(0));

        searchTags.add("unrelated");
        results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(0, results.size());

        results = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, results.size());
        assertEquals(releaseId, results.get(0));
    }

    @Test
    public void testRenderPlainText() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, ${name}! This is a press release message.", renderedText);

        Main.apiUpdateField(releaseId, FIELD_KEY, FIELD_VALUE);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, John Doe! This is a press release message.", renderedText);
    }
}