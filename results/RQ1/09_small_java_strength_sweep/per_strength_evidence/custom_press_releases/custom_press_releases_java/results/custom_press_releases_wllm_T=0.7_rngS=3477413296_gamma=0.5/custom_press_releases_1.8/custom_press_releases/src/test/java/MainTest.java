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
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "More details here.");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("event");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: Initial Contact", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "additionalInfo", "Updated details.");

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Attempt to update in PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Attempt to submit from PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish from PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");

        Map<String, String> customFields1 = new HashMap<>();
        Map<String, String> customFields2 = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("event");

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        tags2.add("promotion");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId2, tags2);

        // Search with OR (matchAll=false)
        List<String> resultsOR = Main.apiSearchByAudience(new HashSet<>(Set.of("news", "promotion")), false);
        assertTrue(resultsOR.contains(releaseId1));
        assertTrue(resultsOR.contains(releaseId2));

        // Search with AND (matchAll=true)
        List<String> resultsAND = Main.apiSearchByAudience(new HashSet<>(Set.of("news", "event")), true);
        assertEquals(List.of(releaseId1), resultsAND);
    }
}