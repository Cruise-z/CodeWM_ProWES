import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testDeterministicInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}\nCustomField1: {custom1}\nCustomField2: {custom2}");
        
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "Value1");
        customFields.put("custom2", "Value2");
        
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: test@example.com\nCustomField1: Value1\nCustomField2: Value2", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        Main.resetInMemoryStore();
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "Initial Value");

        Set<String> tags = Set.of("tagA", "tagB");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustomField1: {custom1}"), tags);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "custom1", "Updated Value");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4, 5), versions);

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        assertTrue(exception.getMessage().contains("Cannot transit from PUBLISHED to"));

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertTrue(exception.getMessage().contains("Cannot transit from PUBLISHED to"));

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertTrue(exception.getMessage().contains("Cannot transit from PUBLISHED to"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        Main.resetInMemoryStore();
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = Set.of("tagA", "tagB");
        Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields, apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustomField1: {custom1}"), tags1);

        Set<String> tags2 = Set.of("tagA", "tagC");
        Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields, apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustomField1: {custom1}"), tags2);

        Set<String> searchTagsAnd = Set.of("tagA", "tagC");
        List<String> matchingIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(), matchingIdsAnd);

        List<String> matchingIdsOr = Main.apiSearchByAudience(searchTagsAnd, false);
        List<String> sortedMatchingIdsOr = matchingIdsOr.stream().sorted().collect(Collectors.toList());
        assertEquals(List.of("R0", "R1"), sortedMatchingIdsOr);
    }
}