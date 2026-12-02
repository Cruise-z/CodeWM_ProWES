import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}\nLocation: ${location}");
        
        // Create release
        Map<String, String> custom = new HashMap<>();
        custom.put("location", "San Francisco");
        String releaseId = Main.apiCreateRelease("Hello World", "This is a press release.", "contact@company.com", custom, templateId, Collections.singleton("Tech"));

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello World\nThis is a press release.\nContact: contact@company.com\nLocation: San Francisco\n", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");
        
        // Create release
        Map<String, String> custom = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@company.com", custom, templateId, Collections.emptySet());

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
        
        // Attempt update after submitting
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish and check final state
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        // Attempt further state transition
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");
        
        // Create releases with various tags
        Set<String> tags1 = Set.of("Tech", "Finance");
        Set<String> tags2 = Set.of("Tech");
        Set<String> tags3 = Set.of("Marketing", "Finance");

        Map<String, String> custom = new HashMap<>();
        Main.apiCreateRelease("Tech Finance Headline", "Tech Finance Body", "contact@company.com", custom, templateId, tags1);
        Main.apiCreateRelease("Tech Headline", "Tech Body", "contact@company.com", custom, templateId, tags2);
        Main.apiCreateRelease("Marketing Finance Headline", "Marketing Finance Body", "contact@company.com", custom, templateId, tags3);

        // Search for releases with AND semantics
        List<String> andMatches = Main.apiSearchByAudience(Set.of("Tech", "Finance"), true);
        assertEquals(1, andMatches.size());
        
        // Search for releases with OR semantics
        List<String> orMatches = Main.apiSearchByAudience(Set.of("Tech", "Marketing"), false);
        assertEquals(3, orMatches.size());
    }
}