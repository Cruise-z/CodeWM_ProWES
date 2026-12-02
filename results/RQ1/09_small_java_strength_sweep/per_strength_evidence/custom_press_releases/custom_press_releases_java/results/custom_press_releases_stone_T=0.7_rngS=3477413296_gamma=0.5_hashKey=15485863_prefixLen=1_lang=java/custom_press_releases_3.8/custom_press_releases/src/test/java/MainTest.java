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
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should fail"));

        Main.apiPublish(releaseId); // Move to PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot transition again from PUBLISHED to PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));   // Cannot transition again from PUBLISHED to REVIEW
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should fail"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}");
        
        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");
        tags3.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Release 1 Headline", "Release 1 Body", "contact1@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Release 2 Headline", "Release 2 Body", "contact2@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Release 3 Headline", "Release 3 Body", "contact3@example.com", new HashMap<>(), templateId, tags3);

        // Search for any with "tag1"
        List<String> matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag1")), false);
        assertTrue(matchingReleaseIds.contains(releaseId1));
        assertTrue(matchingReleaseIds.contains(releaseId3));
        assertEquals(2, matchingReleaseIds.size());

        // Search for any with "tag2"
        matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertTrue(matchingReleaseIds.contains(releaseId2));
        assertTrue(matchingReleaseIds.contains(releaseId3));
        assertEquals(2, matchingReleaseIds.size());

        // Search for any with both "tag1" and "tag2"
        matchingReleaseIds = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertTrue(matchingReleaseIds.contains(releaseId3));
        assertEquals(1, matchingReleaseIds.size());
    }
}