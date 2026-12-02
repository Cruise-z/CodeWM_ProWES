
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
        Main.apiUpdateField(releaseId, "contact", "janedoe@updated.com");
        Main.apiUpdateField(releaseId, "website", "https://example.com");
        
        // Verify updated state and version
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertTrue(versions.contains(1));
        assertTrue(versions.contains(2));
        
        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        
        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        // Verify publication
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        
        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body text for anniversary celebration.\nContact: janedoe@updated.com\nJane Doe", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        // Create some templates and releases
        String templateId1 = Main.apiCreateTemplate("Example Template 1", "{headline}\n{body}\nContact: {contact}");
        String templateId2 = Main.apiCreateTemplate("Example Template 2", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("author", "Jane Doe");
        Set<String> tags1 = new HashSet<>();
        tags1.add("team");
        tags1.add("anniversary");
        String releaseId1 = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("author", "John Smith");
        Set<String> tags2 = new HashSet<>();
        tags2.add("team");
        tags2.add("event");
        String releaseId2 = Main.apiCreateRelease("Event Highlight", "Our event was a huge success.", "johnsmith@example.com", customFields2, templateId2, tags2);

        // Search with matchAll=false (OR search)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("team");
        searchTagsOr.add("anniversary");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with matchAll=true (AND search)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("team");
        searchTagsAnd.add("anniversary");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));
    }

    @Test
    public void testValidator() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        
        // Create a release with valid fields
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("team");
        tags.add("anniversary");
        String releaseId = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Try to create a release with empty headline
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Our team is celebrating another year of success.", "janedoe@example.com", customFields, templateId, tags));

        // Try to create a release with empty body
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Happy Anniversary!", "", "janedoe@example.com", customFields, templateId, tags));

        // Try to create a release with invalid contact (neither email nor phone)
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "invalid_contact", customFields, templateId, tags));

        // Update valid fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body text for anniversary celebration.");
        Main.apiUpdateField(releaseId, "contact", "janedoe@updated.com");
        Main.apiUpdateField(releaseId, "website", "https://example.com");

        // Update invalid fields
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "invalid_contact"));
    }
}