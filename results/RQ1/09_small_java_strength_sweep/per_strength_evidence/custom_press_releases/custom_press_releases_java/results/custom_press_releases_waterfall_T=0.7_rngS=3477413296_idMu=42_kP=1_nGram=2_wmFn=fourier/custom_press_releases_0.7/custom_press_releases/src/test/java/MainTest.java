import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial body.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "body", "Updated body.");
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));

        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1.",
                "contact1@example.com",
                customFields1,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2.",
                "contact2@example.com",
                customFields2,
                templateId,
                new HashSet<>(Set.of("audience2", "audience3"))
        );
        assertNotNull(releaseId2);

        assertEquals(
                List.of(releaseId1, releaseId2),
                Main.apiSearchByAudience(new HashSet<>(Set.of("audience2")), false)
        );

        assertEquals(
                List.of(releaseId1),
                Main.apiSearchByAudience(new HashSet<>(Set.of("audience1", "audience2")), true)
        );

        assertEquals(
                List.of(),
                Main.apiSearchByAudience(new HashSet<>(Set.of("audience4")), false)
        );
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1"))
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice!", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, {name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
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
}