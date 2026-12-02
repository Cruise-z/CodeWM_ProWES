import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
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
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a test template.", renderedText);
    }

    @Test
    public void testUpdateFieldsWithVersioning() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "initial value");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "placeholder", "updated value");

        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a updated value template.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "placeholder", "new value"));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("placeholder", "test");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "Test Contact 1",
                customFields1,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("placeholder", "test");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "Test Contact 2",
                customFields2,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("placeholder", "test");

        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "Test Body 3",
                "Test Contact 3",
                customFields3,
                templateId,
                new HashSet<>(Set.of("audience3"))
        );

        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("audience1", "audience2")), true);
        assertEquals(1, resultsAnd.size());
        assertEquals(releaseId2, resultsAnd.get(0));

        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(Set.of("audience1", "audience3")), false);
        assertEquals(3, resultsOr.size());

        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
        assertTrue(resultsOr.contains(releaseId3));

    }
}