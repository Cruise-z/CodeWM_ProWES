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
    public void testDeterministicInitAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}, this is your {content}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Sample body text", "alice@example.com", customFields, templateId, tags);

        // Render plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is your notification.", renderedText);

        // Verify placeholder substitution with unknowns remaining unchanged
        String templateWithUnknowns = "Hello {unknow1}, this is your {unknow2}.";
        String templateIdWithUnknowns = Main.apiCreateTemplate("TemplateWithUnknowns", templateWithUnknowns);
        String releaseIdWithUnknowns = Main.apiCreateRelease("Unknowns Title", "Unknowns body", "bob@example.com", customFields, templateIdWithUnknowns, tags);
        String renderedTextWithUnknowns = Main.apiRenderPlainText(releaseIdWithUnknowns);
        assertEquals("Hello {unknow1}, this is your {unknow2}.", renderedTextWithUnknowns);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {name}. This is your {content}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("content", "notification");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial body text", "alice@example.com", customFields, templateId, tags);

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update and verify snapshotting works
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(" Updated Headline", Main.apiRenderPlainText(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit and verify transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish and verify transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updating in PUBLISHED state throws exception
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertEquals("Release can only be modified when it's in DRAFT or REVIEW state.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create first release
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        customFields1.put("content", "notification");
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");
        String releaseId1 = Main.apiCreateRelease("First Headline", "First body text", "alice@example.com", customFields1, apiCreateTemplate("Template 1", "Content1"), tags1);

        // Create second release
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        customFields2.put("content", "alert");
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Second Headline", "Second body text", "bob@example.com", customFields2, apiCreateTemplate("Template 2", "Content2"), tags2);

        // Search with OR (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("news", "update")), false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertEquals(2, matchingReleasesOr.size());

        // Search with AND (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("news", "update")), true);
        assertTrue(matchingReleasesAnd.contains(releaseId1));
        assertFalse(matchingReleasesAnd.contains(releaseId2));
        assertEquals(1, matchingReleasesAnd.size());
    }

    private String apiCreateTemplate(String name, String templateText) {
        return Main.apiCreateTemplate(name, templateText);
    }
}