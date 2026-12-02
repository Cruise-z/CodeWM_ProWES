import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testBasicLifecycleAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{{HEADLINE}}\n{{BODY}}\nContact: {{CONTACT}}\nCustomField: {{CUSTOM_FIELD}}");
        assertNotNull(templateId, "Template ID should not be null");

        String releaseId = Main.apiCreateRelease(
                "Test Headline", 
                "Test Body", 
                "Test Contact", 
                Collections.singletonMap("CUSTOM_FIELD", "Test Custom Value"), 
                templateId, 
                Collections.singleton("audienceA")
        );
        assertNotNull(releaseId, "Release ID should not be null");

        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nCustomField: Test Custom Value", renderedText);
    }

    @Test
    public void testVersionHistory() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{{HEADLINE}}\n{{BODY}}\nContact: {{CONTACT}}\nCustomField: {{CUSTOM_FIELD}}");
        assertNotNull(templateId, "Template ID should not be null");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline", 
                "Initial Body", 
                "Initial Contact", 
                Collections.singletonMap("CUSTOM_FIELD", "Initial Custom Value"), 
                templateId, 
                Collections.singleton("audienceA")
        );
        assertNotNull(releaseId, "Release ID should not be null");

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertNotNull(versions, "Versions list should not be null");
        assertEquals(3, versions.size(), "Should have 3 versions");
        assertEquals(1, versions.get(0).intValue());
        assertEquals(2, versions.get(1).intValue());
        assertEquals(3, versions.get(2).intValue());
    }

    @Test
    public void testTagSearch() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Test Template", "{{HEADLINE}}\n{{BODY}}\nContact: {{CONTACT}}\nCustomField: {{CUSTOM_FIELD}}");
        assertNotNull(templateId, "Template ID should not be null");

        Main.apiCreateRelease(
                "Headline A", 
                "Body A", 
                "Contact A", 
                Collections.emptyMap(), 
                templateId, 
                new HashSet<>(Arrays.asList("audienceA", "audienceB"))
        );
        
        Main.apiCreateRelease(
                "Headline B", 
                "Body B", 
                "Contact B", 
                Collections.emptyMap(), 
                templateId, 
                new HashSet<>(Arrays.asList("audienceB", "audienceC"))
        );
        
        Main.apiCreateRelease(
                "Headline C", 
                "Body C", 
                "Contact C", 
                Collections.emptyMap(), 
                templateId, 
                new HashSet<>(Arrays.asList("audienceA"))
        );

        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertNotNull(resultsAnd, "AND search results should not be null");
        assertEquals(1, resultsAnd.size(), "AND search should return 1 result");

        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);
        assertNotNull(resultsOr, "OR search results should not be null");
        assertEquals(2, resultsOr.size(), "OR search should return 2 results");
    }
}