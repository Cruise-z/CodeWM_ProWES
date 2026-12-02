import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom: {customField}";
    private static final String RELEASE_HEADLINE = "Test Headline";
    private static final String RELEASE_BODY = "Test Body";
    private static final String RELEASE_CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";
    private static final Set<String> TAGS = Set.of("tag1", "tag2");

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE);
        releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, customFields, templateId, TAGS);
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom: Custom Value";
        String actualOutput = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void testUpdateField() {
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);
        assertEquals(newHeadline, Main.apiRenderPlainText(releaseId).split("\n")[0].substring(10));

        String newCustomValue = "Updated Custom Value";
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, newCustomValue);
        assertEquals(newCustomValue, Main.apiRenderPlainText(releaseId).split("\n")[3].substring(8));
    }

    @Test
    public void testLifecycleTransitions() {
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioning() {
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "Updated Custom Value");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
    }

    @Test
    public void testSearchByAudience() {
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", new HashMap<>(), templateId, Set.of("tag2", "tag3"));

        List<String> resultsAnd = Main.apiSearchByAudience(TAGS, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId));

        List<String> resultsOr = Main.apiSearchByAudience(TAGS, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId));
        assertTrue(resultsOr.contains(anotherReleaseId));
    }
}