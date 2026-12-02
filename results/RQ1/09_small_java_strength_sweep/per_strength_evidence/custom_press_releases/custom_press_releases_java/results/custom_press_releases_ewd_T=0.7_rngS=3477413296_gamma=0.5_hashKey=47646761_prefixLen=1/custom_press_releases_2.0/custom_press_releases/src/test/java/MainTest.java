import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Extra information");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        
        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nExtra: Extra information", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Contact Info",
                customFields,
                templateId,
                Set.of("initialTag")
        );
        
        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "extra", "Extra Info");
        
        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
        
        // Submit and publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        
        // Try to update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        
        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                customFields1,
                templateId,
                Set.of("tag1", "tag2")
        );
        
        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                customFields2,
                templateId,
                Set.of("tag2", "tag3")
        );
        
        Map<String, String> customFields3 = new HashMap<>();
        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "Contact 3",
                customFields3,
                templateId,
                Set.of("tag4")
        );
        
        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
        assertFalse(resultsOr.contains(releaseId3));
        
        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertFalse(resultsAnd.contains(releaseId2));
        assertFalse(resultsAnd.contains(releaseId3));
    }
}