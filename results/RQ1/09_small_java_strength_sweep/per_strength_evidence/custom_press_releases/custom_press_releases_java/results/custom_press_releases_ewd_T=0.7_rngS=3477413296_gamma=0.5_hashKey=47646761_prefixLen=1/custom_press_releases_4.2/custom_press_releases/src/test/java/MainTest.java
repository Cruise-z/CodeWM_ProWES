
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testInitialization() {
        Main.main(new String[]{});
    }

    @Test
    void testTemplateAndReleaseCreation() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "%{headline}\n%{body}");
        assertNotNull(templateId);

        Map<String, String> customFields = Map.of("custom_field", "Value", "contact", "test@example.com");
        String releaseId = Main.apiCreateRelease("Test Title", "Test Body", "test@example.com", customFields, templateId, Set.of("tech"));
        assertNotNull(releaseId);
        assertEquals("Test Title\nTest Body", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testLifecycleTransitions() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "%{headline}\n%{body}");
        assertNotNull(templateId);

        Map<String, String> customFields = Map.of("custom_field", "Value", "contact", "test@example.com");
        String releaseId = Main.apiCreateRelease("Test Title", "Test Body", "test@example.com", customFields, templateId, Set.of("tech"));
        assertNotNull(releaseId);
        assertEquals("Test Title\nTest Body", Main.apiRenderPlainText(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiSubmit(releaseId), "Submitting already in REVIEW state.");

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, customFields), "Updates not allowed in PUBLISHED state.");
    }

    @Test
    void testVersionHistoryAndUpdates() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "%{headline}\n%{body}");
        assertNotNull(templateId);

        Map<String, String> customFields = Map.of("custom_field", "Value", "contact", "test@example.com");
        String releaseId = Main.apiCreateRelease("Test Title", "Test Body", "test@example.com", customFields, templateId, Set.of("tech"));
        assertNotNull(releaseId);
        assertEquals("Test Title\nTest Body", Main.apiRenderPlainText(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Map<String, String> updatedFields1 = Map.of("headline", "Updated Title");
        Main.apiUpdateField(releaseId, updatedFields1);
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Map<String, String> updatedFields2 = Map.of("custom_field", "Different Value");
        Main.apiUpdateField(releaseId, updatedFields2);
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    void testSearchByAudience() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "%{headline}\n%{body}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = Map.of("custom_field", "Value", "contact", "test@example.com");
        String releaseId1 = Main.apiCreateRelease("Test Title 1", "Test Body 1", "test@example.com", customFields1, templateId, Set.of("tech", "news"));
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = Map.of("custom_field", "Value", "contact", "test@example.com");
        String releaseId2 = Main.apiCreateRelease("Test Title 2", "Test Body 2", "test@example.com", customFields2, templateId, Set.of("sports"));
        assertNotNull(releaseId2);

        assertEquals(releaseId1, Main.apiSearchByAudience(Set.of("tech"), true));
        assertEquals("", Main.apiSearchByAudience(Set.of("tech", "sports"), true));

        assertEquals(releaseId1 + "," + releaseId2, Main.apiSearchByAudience(Set.of("tech"), false));
        assertEquals("", Main.apiSearchByAudience(Set.of("entertainment"), true));

        assertEquals("", Main.apiSearchByAudience(Set.of(), true));
        assertEquals("", Main.apiSearchByAudience(Set.of(), false));
    }
}