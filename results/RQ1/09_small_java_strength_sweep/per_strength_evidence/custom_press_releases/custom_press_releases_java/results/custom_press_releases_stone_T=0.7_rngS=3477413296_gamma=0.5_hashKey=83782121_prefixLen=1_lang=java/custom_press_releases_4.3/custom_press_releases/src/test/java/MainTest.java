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
                "This is the main body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("test", "example")
        );
        assertNotNull(releaseId);
    }

    @Test
    public void testUpdateFieldsWithVersioning() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                Set.of("test", "example")
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId1 = Main.apiCreateTemplate("Template 1", "This is template 1.");
        String templateId2 = Main.apiCreateTemplate("Template 2", "This is template 2.");

        Map<String, String> customFields1 = new HashMap<>();
        Map<String, String> customFields2 = new HashMap<>();
        Map<String, String> customFields3 = new HashMap<>();
        Map<String, String> customFields4 = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "contact@example.com",
                customFields1,
                templateId1,
                Set.of("test", "example")
        );

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "contact@example.com",
                customFields2,
                templateId1,
                Set.of("test")
        );

        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "Test Body 3",
                "contact@example.com",
                customFields3,
                templateId2,
                Set.of("sample")
        );

        String releaseId4 = Main.apiCreateRelease(
                "Test Headline 4",
                "Test Body 4",
                "contact@example.com",
                customFields4,
                templateId2,
                Set.of("test", "example", "sample")
        );

        List<String> resultOr = Main.apiSearchByAudience(Set.of("test"), false);
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));
        assertTrue(resultOr.contains(releaseId4));

        List<String> resultAnd = Main.apiSearchByAudience(Set.of("test", "example", "sample"), true);
        assertEquals(Arrays.asList(releaseId4), resultAnd);
    }

    @Test
    public void testPlaceholderRendering() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the main body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("test", "example")
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a test template.", renderedText);
    }
}