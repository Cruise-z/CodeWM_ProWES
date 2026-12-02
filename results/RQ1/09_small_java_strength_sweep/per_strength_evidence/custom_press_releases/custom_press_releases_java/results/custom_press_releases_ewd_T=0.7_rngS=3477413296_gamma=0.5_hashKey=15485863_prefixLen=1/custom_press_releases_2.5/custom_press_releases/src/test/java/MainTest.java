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
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Hello ${NAME}, ${CONTENT}!");
        
        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "World");
        customFields.put("CONTENT", "Welcome to the press release system.");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("general");

        String releaseId = Main.apiCreateRelease(
                "Important Announcement",
                "Our company has just launched a new product!",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello World, Welcome to the press release system!.", renderedText);

        // Unknown placeholders should remain unchanged
        customFields.put("UNKNOWN", "ShouldNotChange");
        Main.apiUpdateField(releaseId, "UNKNOWN", "ShouldNotChange");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertTrue(renderedText.contains("${UNKNOWN}"));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Hello ${NAME}, ${CONTENT}!");
        
        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "World");
        customFields.put("CONTENT", "Welcome to the press release system.");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("general");

        String releaseId = Main.apiCreateRelease(
                "Important Announcement",
                "Our company has just launched a new product!",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Update fields
        Main.apiUpdateField(releaseId, "HEADLINE", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempting to update published release should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "HEADLINE", "ShouldFail"));

        // Attempting to publish from draft should fail
        String releaseId2 = Main.apiCreateRelease(
                "Second Important Announcement",
                "Our company has just launched a second new product!",
                "contact@example.com",
                new HashMap<>(),
                templateId,
                new HashSet<>()
        );
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId2));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId1 = Main.apiCreateTemplate("Sample Template", "First Release");
        String templateId2 = Main.apiCreateTemplate("Sample Template", "Second Release");
        String templateId3 = Main.apiCreateTemplate("Sample Template", "Third Release");

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");

        String releaseId1 = Main.apiCreateRelease(
                "First Release",
                "Description of First Release",
                "contact@example.com",
                new HashMap<>(),
                templateId1,
                tags1
        );

        String releaseId2 = Main.apiCreateRelease(
                "Second Release",
                "Description of Second Release",
                "contact@example.com",
                new HashMap<>(),
                templateId2,
                tags2
        );

        String releaseId3 = Main.apiCreateRelease(
                "Third Release",
                "Description of Third Release",
                "contact@example.com",
                new HashMap<>(),
                templateId3,
                tags3
        );

        // Search for releases with AND semantics
        Set<String> andTags = new HashSet<>();
        andTags.add("tag1");
        andTags.add("tag2");
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId1));

        // Search for releases with OR semantics
        Set<String> orTags = new HashSet<>();
        orTags.add("tag1");
        orTags.add("tag3");
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(3, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));
    }
}