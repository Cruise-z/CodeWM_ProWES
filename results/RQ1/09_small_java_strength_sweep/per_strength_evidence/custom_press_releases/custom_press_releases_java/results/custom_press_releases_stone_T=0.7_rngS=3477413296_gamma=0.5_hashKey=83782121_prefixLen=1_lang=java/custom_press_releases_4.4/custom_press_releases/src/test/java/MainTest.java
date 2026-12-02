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

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline after publish"));
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size()); // No new version after publish
    }

    @Test
    public void testSearchByAudience() {
        String templateId1 = Main.apiCreateTemplate("Template 1", "This is a ${placeholder} template.");
        assertNotNull(templateId1);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("placeholder", "test");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is the main body 1.",
                "contact@example.com",
                customFields1,
                templateId1,
                Set.of("test", "example")
        );
        assertNotNull(releaseId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "This is a ${placeholder} template.");
        assertNotNull(templateId2);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("placeholder", "test");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is the main body 2.",
                "contact@example.com",
                customFields2,
                templateId2,
                Set.of("test", "another-example")
        );
        assertNotNull(releaseId2);

        List<String> resultsOR = Main.apiSearchByAudience(Set.of("test", "example"), false);
        assertTrue(resultsOR.size() >= 2);
        assertTrue(resultsOR.contains(releaseId1));
        assertTrue(resultsOR.contains(releaseId2));

        List<String> resultsAND = Main.apiSearchByAudience(Set.of("test", "example"), true);
        assertEquals(1, resultsAND.size());
        assertTrue(resultsAND.contains(releaseId1));

        List<String> resultsEmpty = Main.apiSearchByAudience(Set.of("non-existing"), false);
        assertTrue(resultsEmpty.isEmpty());
    }

    @Test
    public void testStateTransitions() {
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

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.DRAFT, State.REVIEW));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.REVIEW, State.DRAFT));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.DRAFT, State.PUBLISHED));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.REVIEW, State.DRAFT));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.REVIEW, State.REVIEW));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.DRAFT, State.DRAFT));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.PUBLISHED, State.REVIEW));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.PUBLISHED, State.DRAFT));
        assertThrows(IllegalArgumentException.class, () -> Main.changeState(releaseId, State.PUBLISHED, State.PUBLISHED));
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