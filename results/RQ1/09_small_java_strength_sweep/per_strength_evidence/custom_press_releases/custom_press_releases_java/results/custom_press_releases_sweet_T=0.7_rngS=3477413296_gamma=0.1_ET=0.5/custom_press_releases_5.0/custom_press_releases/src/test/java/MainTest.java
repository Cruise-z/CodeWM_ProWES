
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
        String releaseId2 = Main.apiCreateRelease("Team Event!", "Our team is hosting an important event.", "johnsmith@example.com", customFields2, templateId2, tags2);

        // Verify search with matchAll=false (OR search)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("team");
        List<String> matchesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchesOr.size());
        assertTrue(matchesOr.contains(releaseId1));
        assertTrue(matchesOr.contains(releaseId2));

        // Verify search with matchAll=true (AND search)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("team");
        searchTagsAnd.add("anniversary");
        List<String> matchesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchesAnd.size());
        assertTrue(matchesAnd.contains(releaseId1));

        // Verify empty search
        Set<String> emptyTags = new HashSet<>();
        List<String> matchesEmpty = Main.apiSearchByAudience(emptyTags, false);
        assertEquals(0, matchesEmpty.size());
    }

    @Test
    public void testValidatorWithInvalidInput() {
        // Verify creation with empty headline
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Our team is celebrating another year of success.", "janedoe@example.com", new HashMap<>(), "T1", new HashSet<>()));

        // Verify creation with empty body
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Happy Anniversary!", "", "janedoe@example.com", new HashMap<>(), "T1", new HashSet<>()));

        // Verify creation with invalid contact (missing '@')
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoeexample.com", new HashMap<>(), "T1", new HashSet<>()));

        // Verify creation with invalid contact (wrong phone format)
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "123-456-7890", new HashMap<>(), "T1", new HashSet<>()));

        // Verify creation with empty name
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Our team is celebrating another year of success.", "janedoe@example.com", new HashMap<>(), "T1", new HashSet<>()));

        // Verify creation with empty name and valid phone contact
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Our team is celebrating another year of success.", "1234-5678-9012", new HashMap<>(), "T1", new HashSet<>()));

        // Verify creation with empty name and valid email contact
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Our team is celebrating another year of success.", "janedoe@example.com", new HashMap<>(), "T1", new HashSet<>()));
    }

    @Test
    public void testPlaceholderSubstitution() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}\n{name}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Doe");
        Set<String> tags = new HashSet<>();
        tags.add("team");
        tags.add("anniversary");
        String releaseId = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFields, templateId, tags);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Happy Anniversary!\nOur team is celebrating another year of success.\nContact: janedoe@example.com\nJane Doe", renderedText);

        // Verify unknown placeholders are left unchanged
        String templateIdUnknownPlaceholder = Main.apiCreateTemplate("Unknown Placeholder Template", "{headline}\n{body}\nContact: {contact}\n{name}\n{unknown}");
        String releaseIdUnknownPlaceholder = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFields, templateIdUnknownPlaceholder, tags);
        String renderedTextUnknownPlaceholder = Main.apiRenderPlainText(releaseIdUnknownPlaceholder);
        assertEquals("Happy Anniversary!\nOur team is celebrating another year of success.\nContact: janedoe@example.com\nJane Doe\n{unknown}", renderedTextUnknownPlaceholder);
    }
}