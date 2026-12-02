import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

## src/test/java/MainTest.java
public class MainTest {

    @BeforeEach
    public void setUp() {
        // Ensure the store is reset before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Press Release Template", "${headline}\n${body}\nContact: ${contact}\n${customField}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Information");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Finance");

        String releaseId = Main.apiCreateRelease(
                "New Product Launch",
                "We are excited to announce our new product!",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Render the plain text of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "New Product Launch\nWe are excited to announce our new product!\nContact: contact@example.com\nCustom Information";
        assertEquals(expectedText, renderedText);

        // Update a field in the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        expectedText = "Updated Headline\nWe are excited to announce our new product!\nContact: contact@example.com\nCustom Information";
        assertEquals(expectedText, renderedText);

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());
        assertEquals(2, versionNumbers.get(1).intValue());

        // Check state transitions
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure further updates are rejected in published state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });

        // Search by audience tags
        List<String> matchingReleases = Main.apiSearchByAudience(tags, true);
        assertEquals(1, matchingReleases.size());
        assertEquals(releaseId, matchingReleases.get(0));

        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags, false);
        assertEquals(1, matchingReleasesOr.size());
        assertEquals(releaseId, matchingReleasesOr.get(0));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Press Release Template", "${headline}\n${body}\nContact: ${contact}");

        // Create a release using the template
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                new HashMap<>(),
                templateId,
                tags
        );

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Transition through states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> {
            Main.transitionState(releaseId, Main.State.DRAFT);
        });

        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });

        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Press Release Template", "${headline}\n${body}\nContact: ${contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("Tech");
        tags1.add("Finance");

        Set<String> tags2 = new HashSet<>();
        tags2.add("Health");
        tags2.add("Tech");

        Set<String> tags3 = new HashSet<>();
        tags3.add("Finance");

        String releaseId1 = Main.apiCreateRelease(
                "Release 1",
                "Description 1",
                "contact1@example.com",
                new HashMap<>(),
                templateId,
                tags1
        );

        String releaseId2 = Main.apiCreateRelease(
                "Release 2",
                "Description 2",
                "contact2@example.com",
                new HashMap<>(),
                templateId,
                tags2
        );

        String releaseId3 = Main.apiCreateRelease(
                "Release 3",
                "Description 3",
                "contact3@example.com",
                new HashMap<>(),
                templateId,
                tags3
        );

        // Perform AND search
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId1, matchingReleasesAnd.get(0));

        // Perform OR search
        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, matchingReleasesOr.size()); // Should match releaseId2 and releaseId3
    }
}