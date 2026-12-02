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
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom: {custom}");
        assertEquals("1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom", "Value");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("1", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: contact@example.com\nCustom: Value", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("1", releaseId);

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Validate illegal state transition
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Transition from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Transition from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Not Work"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("1", templateId);

        // Create releases with tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", new HashMap<>(), templateId, tags1);
        assertEquals("1", releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", new HashMap<>(), templateId, tags2);
        assertEquals("2", releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", new HashMap<>(), templateId, tags3);
        assertEquals("3", releaseId3);

        // Search for releases with tag2 (OR semantics)
        List<String> matchingReleasesOR = Main.apiSearchByAudience(tags2, false);
        assertTrue(matchingReleasesOR.contains(releaseId1));
        assertTrue(matchingReleasesOR.contains(releaseId2));
        assertEquals(2, matchingReleasesOR.size());

        // Search for releases with both tag2 and tag3 (AND semantics)
        List<String> matchingReleasesAND = Main.apiSearchByAudience(tags2, true);
        assertTrue(matchingReleasesAND.contains(releaseId2));
        assertEquals(1, matchingReleasesAND.size());
    }
}