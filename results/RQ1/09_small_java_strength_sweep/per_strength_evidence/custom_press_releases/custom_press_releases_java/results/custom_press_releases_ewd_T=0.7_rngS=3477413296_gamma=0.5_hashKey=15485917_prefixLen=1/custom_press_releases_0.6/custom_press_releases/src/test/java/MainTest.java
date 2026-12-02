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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} message.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body of the test release.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} message.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body of the test release.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "CustomValue");

        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} message.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body of the test release.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId);

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} message.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "test");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is the body of the test release 1.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is the body of the test release 2.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience2", "audience3"))
        );
        assertNotNull(releaseId2);

        assertEquals(List.of(releaseId1, releaseId2), Main.apiSearchByAudience(new HashSet<>(Set.of("audience2")), false));
        assertEquals(List.of(releaseId1), Main.apiSearchByAudience(new HashSet<>(Set.of("audience1", "audience2")), true));
        assertEquals(List.of(releaseId2), Main.apiSearchByAudience(new HashSet<>(Set.of("audience3")), true));
    }

    @Test
    public void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} message.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body of the test release.",
                "contact@example.com",
                customFields,
                templateId,
                new HashSet<>(Set.of("audience1", "audience2"))
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test message.", renderedText);
    }
}