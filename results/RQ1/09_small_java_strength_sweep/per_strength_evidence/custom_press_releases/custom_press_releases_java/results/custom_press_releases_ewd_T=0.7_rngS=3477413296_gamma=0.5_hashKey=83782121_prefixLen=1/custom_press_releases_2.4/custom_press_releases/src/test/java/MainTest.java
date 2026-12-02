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

        Main.apiUpdateField(releaseId, "headline", "Greetings");
        assertEquals("Greetings", Main.STORE.releases.get(releaseId).headline);

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiUpdateField(releaseId, "headline", "Updated Headline")
        );

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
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
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Everyone");
        String releaseId2 = Main.apiCreateRelease(
                "Goodbye",
                "This is a goodbye message.",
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
        assertTrue(results2.contains(releaseId1));

        Set<String> searchTags3 = new HashSet<>(Set.of("audience3"));
        List<String> results3 = Main.apiSearchByAudience(searchTags3, false);
        assertEquals(0, results3.size());

        Set<String> searchTags4 = new HashSet<>(Set.of("audience1"));
        List<String> results4 = Main.apiSearchByAudience(searchTags4, true);
        assertEquals(2, results4.size());
        assertTrue(results4.contains(releaseId1));
        assertTrue(results4.contains(releaseId2));

        Set<String> searchTags5 = new HashSet<>(Set.of("audience1", "audience3"));
        List<String> results5 = Main.apiSearchByAudience(searchTags5, true);
        assertEquals(0, results5.size());

        Set<String> searchTags6 = new HashSet<>(Set.of("audience1"));
        List<String> results6 = Main.apiSearchByAudience(searchTags6, false);
        assertEquals(2, results6.size());

        Set<String> searchTags7 = new HashSet<>(Set.of("audience1"));
        List<String> results7 = Main.apiSearchByAudience(searchTags7, true);
        assertEquals(2, results7.size());
        assertTrue(results7.contains(releaseId1));
        assertTrue(results7.contains(releaseId2));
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

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiSubmit(releaseId)
        );

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiPublish(releaseId)
        );

        assertThrows(IllegalArgumentException.class, () ->
            Main.apiSubmit(releaseId)
        );
    }

    @Test
    public void testPlaceholderSubstitution() {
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
}