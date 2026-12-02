import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n${body}\nContact: ${contact}\nLocation: ${location}");
        String releaseId = Main.apiCreateRelease("Hello World", "This is a press release.", "info@example.com", Collections.singletonMap("location", "Example City"), templateId, Collections.emptySet());
        String rendered = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Hello World\nThis is a press release.\nContact: info@example.com\nLocation: Example City\n", rendered);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n${body}\nContact: ${contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", Collections.emptyMap(), templateId, Collections.emptySet());
        
        // Initial version
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(Arrays.asList(1), versions);

        // Update headline and body
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Two more versions after updates
        versions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(Arrays.asList(1, 2, 3), versions);

        // Attempt to publish directly from DRAFT state
        try {
            Main.apiPublish(releaseId);
            Assertions.fail("Expected to throw IllegalStateException");
        } catch (IllegalStateException e) {
            // Expected
        }

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);

        // Attempt to update after publishing
        try {
            Main.apiUpdateField(releaseId, "headline", "Should Not Update");
            Assertions.fail("Expected to throw IllegalStateException");
        } catch (IllegalStateException e) {
            // Expected
        }
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "${headline}\n${body}\nContact: ${contact}");
        String releaseId1 = Main.apiCreateRelease("Release 1", "Body 1", "contact1@example.com", Collections.emptyMap(), templateId, new HashSet<>(Arrays.asList("tag1", "tag2")));
        String releaseId2 = Main.apiCreateRelease("Release 2", "Body 2", "contact2@example.com", Collections.emptyMap(), templateId, new HashSet<>(Arrays.asList("tag2", "tag3")));

        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag3")), false);
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);

        Assertions.assertEquals(Arrays.asList(releaseId1, releaseId2), resultsOr);
        Assertions.assertEquals(Arrays.asList(releaseId1), resultsAnd);
    }
}