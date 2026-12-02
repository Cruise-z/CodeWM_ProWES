
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        Assertions.assertNotNull(templateId);
        Assertions.assertTrue(templateId.startsWith("T"));
    }

    @Test
    public void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Extra Info");
        Set<String> tags = new HashSet<>();
        tags.add("News");
        tags.add("Important");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        Assertions.assertNotNull(releaseId);
        Assertions.assertTrue(releaseId.startsWith("R"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Test Headline\nTest Body\nContact: Test Contact\nExtra: Extra Info", renderedText);

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(1, versions.size());
        Assertions.assertEquals(Integer.valueOf(1), versions.get(0));

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags, true);
        Assertions.assertEquals(1, matchingReleasesAnd.size());
        Assertions.assertEquals(releaseId, matchingReleasesAnd.get(0));

        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags, false);
        Assertions.assertEquals(1, matchingReleasesOr.size());
        Assertions.assertEquals(releaseId, matchingReleasesOr.get(0));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versions.size());
        Assertions.assertTrue(versions.contains(2));

        renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Updated Headline\nTest Body\nContact: Test Contact\nExtra: Extra Info", renderedText);

        Main.apiSubmit(releaseId);
        Assertions.assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        Assertions.assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        try {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
            Assertions.fail("Expected exception not thrown for updating PUBLISHED release");
        } catch (IllegalStateException e) {
            // Expected
        }

        try {
            Main.apiPublish(releaseId);
            Assertions.fail("Expected exception not thrown for republishing");
        } catch (IllegalStateException e) {
            // Expected
        }
    }
}