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
        String templateId = Main.apiCreateTemplate("Template1", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Welcome",
                "This is a welcome message.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Template1", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Welcome",
                "This is a welcome message.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "name", "Everyone");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "name", "Test"));

        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "name", "Test"));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Template1", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");

        String releaseId = Main.apiCreateRelease(
                "Welcome",
                "This is a welcome message.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, World!", renderedText);
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Template1", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "World");
        String releaseId1 = Main.apiCreateRelease(
                "Welcome",
                "This is a welcome message.",
                "contact@example.com",
                customFields1,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Everyone");
        String releaseId2 = Main.apiCreateRelease(
                "Greetings",
                "These are greetings for all.",
                "contact@example.com",
                customFields2,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId2);

        List<String> resultsOR = Main.apiSearchByAudience(new HashSet<>(Set.of("audience1")), false);
        assertEquals(2, resultsOR.size());

        List<String> resultsAND = Main.apiSearchByAudience(new HashSet<>(Set.of("audience1", "audience2")), true);
        assertEquals(1, resultsAND.size());
        assertEquals(releaseId1, resultsAND.get(0));
    }
}