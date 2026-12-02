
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
    public void testFullLifecycleWithVersioningAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}\n{name}");
        
        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Doe");
        Set<String> tags = new HashSet<>();
        tags.add("team");
        tags.add("anniversary");
        String releaseId = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFields, templateId, tags);
        
        // Verify initial state and version
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(1, versions.get(0).intValue());
        
        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body text for anniversary celebration.");
        Main.apiUpdateField(releaseId, "contact", "janedoe-contact@example.com");
        Main.apiUpdateField(releaseId, "website", "https://example.com");
        
        // Verify updated state and incremented version
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(2, versions.get(1).intValue());
        
        // Submit the release for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        
        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        // Verify rendering
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body text for anniversary celebration.\nContact: janedoe-contact@example.com\nJane Doe", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        
        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("team");
        String releaseId = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFields, templateId, tags);
        
        // Verify initial state
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        
        // Cannot publish directly from DRAFT
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        
        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        
        // Cannot publish directly from REVIEW
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        
        // Publish
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        // Cannot update once published
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testTagSearch() {
        // Create some templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Example Template 1", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("team");
        tags1.add("anniversary");
        String releaseId1 = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFields1, templateId1, tags1);
        
        String templateId2 = Main.apiCreateTemplate("Example Template 2", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("team");
        String releaseId2 = Main.apiCreateRelease("Team Showcase", "Our team is featured in a magazine.", "janedoe@example.com", customFields2, templateId2, tags2);
        
        // Search releases by tags with matchAll=false (OR search)
        List<String> matchesOr = Main.apiSearchByAudience(Set.of("team", "anniversary"), false);
        assertTrue(matchesOr.contains(releaseId1));
        assertTrue(matchesOr.contains(releaseId2));
        assertEquals(2, matchesOr.size());
        
        // Search releases by tags with matchAll=true (AND search)
        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("team", "anniversary"), true);
        assertTrue(matchesAnd.contains(releaseId1));
        assertFalse(matchesAnd.contains(releaseId2));
        assertEquals(1, matchesAnd.size());
    }
}