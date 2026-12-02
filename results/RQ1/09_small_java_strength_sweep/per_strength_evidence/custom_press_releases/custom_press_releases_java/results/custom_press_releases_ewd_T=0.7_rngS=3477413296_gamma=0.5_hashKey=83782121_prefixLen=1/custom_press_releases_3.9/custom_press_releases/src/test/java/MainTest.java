import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1")
        );
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1")
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "placeholder", "updated test");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiUpdateField(releaseId, "placeholder", "another test")
        );
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("placeholder", "test");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is the body 1.",
                "contact@example.com",
                customFields1,
                templateId,
                Set.of("audience1")
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("placeholder", "test");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is the body 2.",
                "contact@example.com",
                customFields2,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("placeholder", "test");

        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "This is the body 3.",
                "contact@example.com",
                customFields3,
                templateId,
                Set.of("audience3")
        );
        assertNotNull(releaseId3);

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("audience1"), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("audience1", "audience2"), true);
        assertTrue(resultsAnd.contains(releaseId2));
        assertFalse(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId3));

        assertEquals(2, resultsOr.size());
        assertEquals(1, resultsAnd.size());
    }

    @Test
    public void testInvalidLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1")
        );
        assertNotNull(releaseId);

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiPublish(releaseId + "invalid")
        );

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiSubmit(releaseId)
        );

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiSubmit(releaseId)
        );

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiPublish(releaseId)
        );
    }

    @Test
    public void testPlaceholderRendering() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1")
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a test template.", renderedText);
    }
}