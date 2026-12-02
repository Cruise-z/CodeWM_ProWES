import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Hello ${name}, ${message}!");
        
        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");
        customFields.put("message", "Welcome to the press release system.");
        Set<String> tags = new HashSet<>();
        tags.add("welcome");
        tags.add("announcement");
        String releaseId = Main.apiCreateRelease(
                "Welcome Announcement",
                "Our company has just launched a new product!",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        
        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello World, Welcome to the press release system!.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "${message}");
        
        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("message", "Initial message.");
        Set<String> tags = new HashSet<>();
        tags.add("initial");
        String releaseId = Main.apiCreateRelease(
                "First Release",
                "First version of the release.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        
        // Update release
        Main.apiUpdateField(releaseId, "message", "Updated message.");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        
        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        
        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        
        // Attempt to update published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "message", "Should fail."));
        
        // Attempt to publish again
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "${message}");
        
        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("innovation");
        String releaseId1 = Main.apiCreateRelease(
                "Tech News",
                "Latest tech updates.",
                "contact1@example.com",
                new HashMap<>(),
                templateId,
                tags1
        );
        
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("football");
        String releaseId2 = Main.apiCreateRelease(
                "Sports News",
                "Upcoming football matches.",
                "contact2@example.com",
                new HashMap<>(),
                templateId,
                tags2
        );
        
        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");
        tags3.add("sports");
        tags3.add("gaming");
        String releaseId3 = Main.apiCreateRelease(
                "Tech & Sports News",
                "Intersection of tech and sports.",
                "contact3@example.com",
                new HashMap<>(),
                templateId,
                tags3
        );
        
        // Search with AND semantics
        Set<String> andSearchTags = new HashSet<>();
        andSearchTags.add("tech");
        andSearchTags.add("sports");
        List<String> andResults = Main.apiSearchByAudience(andSearchTags, true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId3));
        
        // Search with OR semantics
        Set<String> orSearchTags = new HashSet<>();
        orSearchTags.add("tech");
        List<String> orResults = Main.apiSearchByAudience(orSearchTags, false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId3));
    }
}