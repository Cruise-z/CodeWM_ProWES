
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
        tags.add("internal");
        tags.add("team");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "jane.doe@example.com", customFields, templateId, tags);
        
        // Verify initial state
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);
        
        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
        
        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        
        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        // Verify publication restrictions
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        
        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nContact: jane.doe@example.com\nJane Doe", renderedText);
    }

    @Test
    public void testValidatorWithInvalidInput() {
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Doe");
        Set<String> tags = new HashSet<>();
        tags.add("internal");
        tags.add("team");
        
        // Invalid Contact
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid Body", "invalid-email", customFields, "T1", tags));
        
        // Empty Headline
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Valid Body", "jane.doe@example.com", customFields, "T1", tags));
        
        // Empty Body
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "", "jane.doe@example.com", customFields, "T1", tags));
    }

    @Test
    public void testAudienceTagSearchWithOrSemantics() {
        // Create some releases
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Jane Doe");
        Set<String> tags1 = new HashSet<>();
        tags1.add("internal");
        tags1.add("team");
        Main.apiCreateRelease("Headline 1", "Body 1", "jane.doe@example.com", customFields1, "T1", tags1);
        
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "John Smith");
        Set<String> tags2 = new HashSet<>();
        tags2.add("external");
        tags2.add("team");
        Main.apiCreateRelease("Headline 2", "Body 2", "john.smith@example.com", customFields2, "T1", tags2);
        
        // Search with OR semantics (default)
        Set<String> searchTags = new HashSet<>();
        searchTags.add("internal");
        searchTags.add("external");
        List<String> matches = Main.apiSearchByAudience(searchTags, false);
        assertEquals(2, matches.size());
        
        // Search with empty tags
        List<String> matchesEmptyTags = Main.apiSearchByAudience(new HashSet<>(), false);
        assertEquals(2, matchesEmptyTags.size());
    }

    @Test
    public void testAudienceTagSearchWithAndSemantics() {
        // Create some releases
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Jane Doe");
        Set<String> tags1 = new HashSet<>();
        tags1.add("internal");
        tags1.add("team");
        Main.apiCreateRelease("Headline 1", "Body 1", "jane.doe@example.com", customFields1, "T1", tags1);
        
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "John Smith");
        Set<String> tags2 = new HashSet<>();
        tags2.add("external");
        tags2.add("team");
        Main.apiCreateRelease("Headline 2", "Body 2", "john.smith@example.com", customFields2, "T1", tags2);
        
        // Search with AND semantics
        Set<String> searchTags = new HashSet<>();
        searchTags.add("internal");
        searchTags.add("team");
        List<String> matches = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, matches.size());
        
        // Search with tags that don't intersect
        Set<String> nonIntersectingTags = new HashSet<>();
        nonIntersectingTags.add("internal");
        nonIntersectingTags.add("external");
        List<String> nonIntersectingMatches = Main.apiSearchByAudience(nonIntersectingTags, true);
        assertEquals(0, nonIntersectingMatches.size());
    }
}