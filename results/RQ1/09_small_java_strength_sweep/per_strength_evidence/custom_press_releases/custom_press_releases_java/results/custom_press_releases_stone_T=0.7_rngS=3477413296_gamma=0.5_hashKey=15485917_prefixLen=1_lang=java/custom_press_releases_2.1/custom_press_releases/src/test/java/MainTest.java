import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body Contact us at test@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} Contact us at ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceA");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "test@example.com",
                customFields,
                templateId,
                tags1
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "test@example.com",
                customFields,
                templateId,
                tags2
        );
        assertNotNull(releaseId2);

        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId1, resultsAnd.get(0));

        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}