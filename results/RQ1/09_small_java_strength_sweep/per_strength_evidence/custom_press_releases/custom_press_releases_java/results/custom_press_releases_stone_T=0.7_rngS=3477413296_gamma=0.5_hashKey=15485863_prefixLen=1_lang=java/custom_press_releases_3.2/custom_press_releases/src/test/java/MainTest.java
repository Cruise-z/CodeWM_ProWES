import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Assertions.assertNotNull(templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customKey", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Render plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Assertions.assertNotNull(templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());  // Initial + Updated snapshot

        // Attempt to update published release
        Main.apiPublish(releaseId);
        Assertions.assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        Exception exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Should not work");
        });
        Assertions.assertEquals("Cannot update published release", exception.getMessage());

        // Validate lifecycle transitions
        Exception submitException = Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        Assertions.assertEquals("Cannot submit non-draft release", submitException.getMessage());

        Exception publishException = Assertions.assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);  // Already published
        });
        Assertions.assertEquals("Cannot publish from PUBLISHED", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Assertions.assertNotNull(templateId);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", new HashMap<>(), templateId, tags1);
        Assertions.assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", new HashMap<>(), templateId, tags2);
        Assertions.assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");
        tags3.add("tag4");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", new HashMap<>(), templateId, tags3);
        Assertions.assertNotNull(releaseId3);

        // Search for tag2 (OR semantics)
        List<String> matchingReleaseIdsOR = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        Assertions.assertTrue(matchingReleaseIdsOR.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIdsOR.contains(releaseId2));
        Assertions.assertEquals(2, matchingReleaseIdsOR.size());

        // Search for tag2 AND tag3 (AND semantics)
        List<String> matchingReleaseIdsAND = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        Assertions.assertTrue(matchingReleaseIdsAND.contains(releaseId2));
        Assertions.assertEquals(1, matchingReleaseIdsAND.size());
    }
}