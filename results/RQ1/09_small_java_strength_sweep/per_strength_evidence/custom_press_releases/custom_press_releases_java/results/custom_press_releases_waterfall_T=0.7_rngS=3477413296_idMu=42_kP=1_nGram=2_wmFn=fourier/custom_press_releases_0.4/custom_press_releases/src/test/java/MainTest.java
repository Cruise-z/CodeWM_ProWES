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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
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

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testUpdateFieldsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial body.",
                "initial_contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId);

        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 1);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 2);

        Main.apiUpdateField(releaseId, "body", "Updated body.");
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 3);

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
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

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello, Alice!");

        // Test unknown placeholder
        String templateWithUnknownPlaceholder = Main.apiCreateTemplate("Test Template with Unknown Placeholder", "Hello, ${unknown}!");
        assertNotNull(templateWithUnknownPlaceholder);

        String releaseWithUnknownPlaceholder = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateWithUnknownPlaceholder,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseWithUnknownPlaceholder);

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholder);
        assertEquals(renderedTextWithUnknownPlaceholder, "Hello, ${unknown}!");
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is a test body 1.",
                "contact1@example.com",
                customFields1,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is a test body 2.",
                "contact2@example.com",
                customFields2,
                templateId,
                new HashSet<>(Set.of("audience2", "audience3"))
        );
        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Charlie");

        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "This is a test body 3.",
                "contact3@example.com",
                customFields3,
                templateId,
                new HashSet<>(Set.of("audience1", "audience3"))
        );
        assertNotNull(releaseId3);

        Set<String> searchTagsOr = new HashSet<>(Set.of("audience1"));
        List<String> searchResultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(searchResultOr.contains(releaseId1));
        assertTrue(searchResultOr.contains(releaseId3));
        assertFalse(searchResultOr.contains(releaseId2));

        Set<String> searchTagsAnd = new HashSet<>(Set.of("audience1", "audience3"));
        List<String> searchResultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(searchResultAnd.contains(releaseId3));
        assertFalse(searchResultAnd.contains(releaseId1));
        assertFalse(searchResultAnd.contains(releaseId2));
    }
}