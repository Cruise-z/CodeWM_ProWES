import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String DEFAULT_HEADLINE = "Default Headline";
    private static final String DEFAULT_BODY = "Default Body";
    private static final String DEFAULT_CONTACT = "Default Contact";
    private static final String DEFAULT_TEMPLATE_NAME = "Default Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "{{HEADLINE}} - {{BODY}} - Contact: {{CONTACT}}";

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("finance", "update"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        assertNotNull(templateId, "Template ID should not be null");
        assertNotNull(releaseId, "Release ID should not be null");

        assertEquals(Main.apiGetState(releaseId), "DRAFT", "Initial release state should be DRAFT");
    }

    @Test
    public void testUpdateFieldAndSubmitPublish() {
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("finance", "update"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size(), "There should be two versions after the update.");

        assertEquals(Main.apiGetState(releaseId), "PUBLISHED", "Release state after publish should be PUBLISHED.");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"), "Cannot update field after publication.");
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>(Map.of("CUSTOM_FIELD", "Custom Value"));
        Set<String> tags = new HashSet<>(List.of("finance", "update"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        String expectedOutput = DEFAULT_HEADLINE + " - " + DEFAULT_BODY + " - Contact: " + DEFAULT_CONTACT + " Custom Value";
        String actualOutput = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedOutput, actualOutput, "Rendered plain text does not match expected output.");
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("finance", "update"));
        String releaseId1 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("technology", "update"));
        String releaseId2 = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields2, templateId, tags2);

        List<String> resultAnd = Main.apiSearchByAudience(new HashSet<>(List.of("finance", "update")), true);
        List<String> resultOr = Main.apiSearchByAudience(new HashSet<>(List.of("finance", "technology")), false);

        assertEquals(1, resultAnd.size(), "AND search should find exactly one release with both finance and update tags.");
        assertEquals(2, resultOr.size(), "OR search should find two releases with either finance or technology tags.");

        assertTrue(resultAnd.contains(releaseId1), "Release with both finance and update tags should be found by AND search.");
        assertTrue(resultOr.contains(releaseId1), "Release with finance tag should be found by OR search.");
        assertTrue(resultOr.contains(releaseId2), "Release with technology tag should be found by OR search.");
    }
}