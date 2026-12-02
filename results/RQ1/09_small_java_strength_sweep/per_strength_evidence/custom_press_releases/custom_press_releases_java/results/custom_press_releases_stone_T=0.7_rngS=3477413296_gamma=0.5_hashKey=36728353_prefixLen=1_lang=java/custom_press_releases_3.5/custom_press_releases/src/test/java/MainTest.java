import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

## src/test/java/MainTest.java
public class MainTest {

    private static final String TEMPLATE_NAME = "SampleTemplate";
    private static final String TEMPLATE_TEXT = "Hello {{name}}, this is {{contact}}. {{body}}";
    private static final String RELEASE_HEADLINE = "Sample Headline";
    private static final String RELEASE_BODY = "Sample Body Text";
    private static final String RELEASE_CONTACT = "Sample Contact";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");

        Set<String> tags = new HashSet<>();
        tags.add("AudienceA");
        tags.add("AudienceB");

        releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String expectedOutput = "Hello John Doe, this is Sample Contact. Sample Body Text";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testUpdateFieldVersioning() {
        String newBody = "Updated Body Text";
        Main.apiUpdateField(releaseId, "body", newBody);

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedOutput = "Hello John Doe, this is Sample Contact. Updated Body Text";
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals("REVIEW", stateAfterSubmit);

        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", stateAfterPublish);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Another change"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already in published
    }

    @Test
    public void testSearchByAudience() {
        Set<String> searchTags = new HashSet<>();
        searchTags.add("AudienceA");

        List<String> matchingIds = Main.apiSearchByAudience(searchTags, false);
        assertEquals(1, matchingIds.size());

        searchTags.clear();
        searchTags.add("AudienceC");
        List<String> noMatch = Main.apiSearchByAudience(searchTags, false);
        assertEquals(0, noMatch.size());

        Set<String> bothTags = new HashSet<>();
        bothTags.add("AudienceA");
        bothTags.add("AudienceB");

        List<String> bothMatch = Main.apiSearchByAudience(bothTags, true);
        assertEquals(1, bothMatch.size());

        List<String> eitherMatch = Main.apiSearchByAudience(bothTags, false);
        assertEquals(1, eitherMatch.size());

        bothTags.clear();
        bothTags.add("AudienceC");
        bothTags.add("AudienceD");

        List<String> noneMatch = Main.apiSearchByAudience(bothTags, true);
        assertEquals(0, noneMatch.size());
    }
}