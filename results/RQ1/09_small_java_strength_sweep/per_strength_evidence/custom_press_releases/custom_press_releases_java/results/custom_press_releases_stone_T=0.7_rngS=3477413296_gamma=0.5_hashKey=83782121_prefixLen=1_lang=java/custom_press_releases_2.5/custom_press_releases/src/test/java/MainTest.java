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

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, World!", renderedText);
    }

    @Test
    public void testUpdateFieldAndLifecycleTransitions() {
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
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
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
                new HashSet<>(Set.of("audience1", "audience2"))
        );

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Friend");
        String releaseId2 = Main.apiCreateRelease(
                "Greetings",
                "This is a greetings message.",
                "contact@example.com",
                customFields2,
                templateId,
                new HashSet<>(Set.of("audience2", "audience3"))
        );

        Set<String> searchTagsOr = new HashSet<>(Set.of("audience1"));
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));

        Set<String> searchTagsAnd = new HashSet<>(Set.of("audience1", "audience2"));
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(resultAnd.contains(releaseId1));
        assertFalse(resultAnd.contains(releaseId2));

        Set<String> searchTagsAndNone = new HashSet<>(Set.of("audience1", "audience3"));
        List<String> resultAndNone = Main.apiSearchByAudience(searchTagsAndNone, true);
        assertTrue(resultAndNone.isEmpty());
    }
}