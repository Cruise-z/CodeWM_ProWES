// src/test/java/MainTest.java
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
        // Initialize the store by resetting it
        Main.main(new String[]{});
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}");
        
        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customKey", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals("Initial Headline\nInitial Body\nContact: contact@example.com", renderedText);

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals("Updated Headline\nInitial Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}");
        
        // Create release
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", new HashMap<>(), templateId, tags);

        // Validate versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(Integer.valueOf(1), versionNumbers.get(0));

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);

        assertEquals(2, versionNumbers.size());
        assertEquals(Integer.valueOf(2), versionNumbers.get(1));

        // Transition lifecycle
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot publish from DRAFT state
        Main.apiSubmit(releaseId); // Move to REVIEW state
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Cannot transition again from REVIEW to REVIEW
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot transition back to DRAFT
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Cannot transition again from PUBLISHED

        Main.apiPublish(releaseId); // Move to PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should fail"));
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}");
        
        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        tags2.add("tag2");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Release 1 Headline", "Body 1", "contact1@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Release 2 Headline", "Body 2", "contact2@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Release 3 Headline", "Body 3", "contact3@example.com", new HashMap<>(), templateId, tags3);

        // Search for tag1 (OR semantics)
        List<String> matchingReleaseIdsOR = Main.apiSearchByAudience(tags1, false);
        assertTrue(matchingReleaseIdsOR.contains(releaseId1));
        assertTrue(matchingReleaseIdsOR.contains(releaseId2));
        assertEquals(2, matchingReleaseIdsOR.size());

        // Search for tag2 (AND semantics)
        Set<String> tagsMatchAll = new HashSet<>();
        tagsMatchAll.add("tag1");
        tagsMatchAll.add("tag2");

        List<String> matchingReleaseIdsAND = Main.apiSearchByAudience(tagsMatchAll, true);
        assertTrue(matchingReleaseIdsAND.contains(releaseId2));
        assertEquals(1, matchingReleaseIdsAND.size());
    }
}