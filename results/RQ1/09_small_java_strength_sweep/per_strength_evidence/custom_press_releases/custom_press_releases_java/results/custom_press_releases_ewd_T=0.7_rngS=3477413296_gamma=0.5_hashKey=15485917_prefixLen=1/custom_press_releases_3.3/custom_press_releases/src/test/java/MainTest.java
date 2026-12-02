import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testDeterministicInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}\nCustomField1: {custom1}\nCustomField2: {custom2}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "Value1");
        customFields.put("custom2", "Value2");

        Set<String> tags = Set.of("audience1", "audience2");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: test@example.com\nCustomField1: Value1\nCustomField2: Value2", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.resetInMemoryStore();
        Map<String, String> customFields = new HashMap<>();

        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Set<String> tags = Set.of("audience1", "audience2");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionsAfterUpdates = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionsAfterUpdates);

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempted Update Headline");
        });

        Main.resetInMemoryStore();
        releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Main.resetInMemoryStore();
        Map<String, String> customFields = new HashMap<>();

        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Set<String> tags1 = Set.of("audience1", "audience2");
        Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test1@example.com", customFields, templateId, tags1);
        
        Set<String> tags2 = Set.of("audience2", "audience3");
        Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test2@example.com", customFields, templateId, tags2);

        List<String> searchOrResult = Main.apiSearchByAudience(Set.of("audience2"), false);
        assertEquals(2, searchOrResult.size(), "Expected two matches when using OR semantics");

        List<String> searchAndResult = Main.apiSearchByAudience(Set.of("audience1", "audience2"), true);
        assertEquals(1, searchAndResult.size(), "Expected one match when using AND semantics");

        List<String> searchNonMatchingResult = Main.apiSearchByAudience(Set.of("audience4"), false);
        assertTrue(searchNonMatchingResult.isEmpty(), "Expected no matches when no tags match");

        List<String> searchNonMatchingResultAll = Main.apiSearchByAudience(Set.of("audience4", "audience2"), true);
        assertTrue(searchNonMatchingResultAll.isEmpty(), "Expected no matches when no tags fully match");

        Main.resetInMemoryStore();
    }
}