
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
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom: {{customField}}";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
    }

    @Test
    public void testRenderPlainText() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: contact@example.com\nCustom: Custom Value", renderedText);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated.contact@example.com");
        Main.apiUpdateField(releaseId, "customField", "Updated Custom Value");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Updated Body\nContact: updated.contact@example.com\nCustom: Updated Custom Value", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4, 5), versionNumbers);
    }

    @Test
    public void testLifecycleTransitions() {
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testSearchByAudience() {
        Set<String> orTags = new HashSet<>();
        orTags.add("audienceA");
        orTags.add("audienceC");

        List<String> orMatches = Main.apiSearchByAudience(orTags, false);
        assertEquals(List.of(releaseId), orMatches);

        Set<String> andTags = new HashSet<>();
        andTags.add("audienceA");
        andTags.add("audienceB");

        List<String> andMatches = Main.apiSearchByAudience(andTags, true);
        assertEquals(List.of(releaseId), andMatches);

        Set<String> nonMatchingTags = new HashSet<>();
        nonMatchingTags.add("audienceC");

        List<String> nonMatches = Main.apiSearchByAudience(nonMatchingTags, true);
        assertTrue(nonMatches.isEmpty());
    }
}