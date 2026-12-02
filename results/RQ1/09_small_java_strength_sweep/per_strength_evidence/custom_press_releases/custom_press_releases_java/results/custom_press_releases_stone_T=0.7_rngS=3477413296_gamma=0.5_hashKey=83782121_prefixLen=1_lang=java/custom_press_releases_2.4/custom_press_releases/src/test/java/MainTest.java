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

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, World!", renderedText);
    }

    @Test
    public void testUpdateFieldsAndVersioning() {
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

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "name", "Everyone");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Everyone!", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testLifecycleTransitions() {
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

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testSearchByAudience() {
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
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Everyone");

        String releaseId2 = Main.apiCreateRelease(
                "Greetings",
                "These are greetings messages.",
                "contact@example.com",
                customFields2,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId2);

        List<String> resultOr = Main.apiSearchByAudience(new HashSet<>(Set.of("audience1")), false);
        assertEquals(2, resultOr.size());

        List<String> resultAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("audience1", "audience2")), true);
        assertEquals(1, resultAnd.size());
        assertEquals(releaseId2, resultAnd.get(0));
    }
}