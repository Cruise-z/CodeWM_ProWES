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
        String templateId = Main.apiCreateTemplate("Template1", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body of the test press release.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a test template.", renderedText);
    }

    @Test
    public void testUpdateFieldsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Template1", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "placeholder", "updated test");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a updated test template.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template1", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body of the test press release.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "placeholder", "updated test"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template1", "This is a ${placeholder} template.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("placeholder", "test");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is the body of the test press release 1.",
                "contact@example.com",
                customFields1,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("placeholder", "test");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is the body of the test press release 2.",
                "contact@example.com",
                customFields2,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId2);

        Set<String> searchTags1 = new HashSet<>(Set.of("audience1"));
        List<String> results1 = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(2, results1.size());

        Set<String> searchTags2 = new HashSet<>(Set.of("audience1", "audience2"));
        List<String> results2 = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(1, results2.size());
        assertEquals(releaseId1, results2.get(0));

        Set<String> searchTags3 = new HashSet<>(Set.of("nonexistent"));
        List<String> results3 = Main.apiSearchByAudience(searchTags3, true);
        assertEquals(0, results3.size());

        Set<String> searchTags4 = new HashSet<>(Set.of("nonexistent"));
        List<String> results4 = Main.apiSearchByAudience(searchTags4, false);
        assertEquals(0, results4.size());
    }
}