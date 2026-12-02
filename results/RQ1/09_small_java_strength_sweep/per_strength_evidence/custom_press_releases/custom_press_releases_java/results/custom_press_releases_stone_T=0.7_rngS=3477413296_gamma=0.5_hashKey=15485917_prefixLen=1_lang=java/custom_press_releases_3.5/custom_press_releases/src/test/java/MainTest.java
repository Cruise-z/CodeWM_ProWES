import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @AfterEach
    public void tearDown() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a ${type} message.");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "test");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("audienceA"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Alice! This is a test message.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, Set.of("audienceB"));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should not update"));
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versions);

        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        customFields = new HashMap<>();
        customFields.put("name", "Charlie");

        releaseId = Main.apiCreateRelease("Charlie's Headline", "Charlie's Body", "charlie@example.com", customFields, templateId, Set.of("audienceC"));
        Main.apiUpdateField(releaseId, "headline", "Updated Charlie's Headline");
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should not update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");

        Map<String, String> customFieldsA = new HashMap<>();
        customFieldsA.put("name", "David");

        Map<String, String> customFieldsB = new HashMap<>();
        customFieldsB.put("name", "Eve");

        Map<String, String> customFieldsC = new HashMap<>();
        customFieldsC.put("name", "Frank");

        String releaseIdA = Main.apiCreateRelease("David's Headline", "David's Body", "david@example.com", customFieldsA, templateId, Set.of("audienceA", "audienceB"));
        String releaseIdB = Main.apiCreateRelease("Eve's Headline", "Eve's Body", "eve@example.com", customFieldsB, templateId, Set.of("audienceB"));
        String releaseIdC = Main.apiCreateRelease("Frank's Headline", "Frank's Body", "frank@example.com", customFieldsC, templateId, Set.of("audienceA"));

        List<String> searchOR = Main.apiSearchByAudience(Set.of("audienceA"), false);
        List<String> searchAND = Main.apiSearchByAudience(Set.of("audienceA", "audienceB"), true);

        assertEquals(List.of(releaseIdA, releaseIdB, releaseIdC), searchOR);
        assertEquals(List.of(releaseIdA), searchAND);
    }
}