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
    public void testUpdateFieldAndVersioning() {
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
        Main.apiPublish(releaseId);

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("placeholder", "test");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is the main body.",
                "contact@example.com",
                customFields1,
                templateId,
                Set.of("test", "example")
        );

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("placeholder", "another test");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is the another body.",
                "another_contact@example.com",
                customFields2,
                templateId,
                Set.of("test", "another_example")
        );

        assertNotNull(releaseId1);
        assertNotNull(releaseId2);

        List<String> resultOr = Main.apiSearchByAudience(Set.of("test"), false);
        assertEquals(2, resultOr.size());

        List<String> resultAnd = Main.apiSearchByAudience(Set.of("test", "another_example"), true);
        assertEquals(1, resultAnd.size());
        assertEquals(releaseId2, resultAnd.get(0));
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