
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
        assertEquals(Main.Draft.toString(), Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
        
        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "janedoe@company.com");
        Main.apiUpdateField(releaseId, "name", "Jane");

        // Verify updated state and versioning
        assertEquals(Main.Draft.toString(), Main.apiGetState(releaseId));
        assertEquals(List.of(1, 2, 3, 4), Main.apiGetVersionNumbers(releaseId));
        
        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.Review.toString(), Main.apiGetState(releaseId));
        
        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.Published.toString(), Main.apiGetState(releaseId));

        // Verify render with correct replacement
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nContact: janedoe@company.com\nJane", renderedText);
    }

    @Test
    public void testErrorHandlingOnInvalidTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "janedoe@company.com", customFields, templateId, tags);

        // Cannot publish directly from DRAFT
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals(Main.Draft.toString(), Main.apiGetState(releaseId));

        // Cannot update once published
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testSearchByAudienceTags() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();

        // Create some releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("internal");
        tags1.add("team");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "alice@example.com", customFields, templateId, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("external");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "bob@example.com", customFields, templateId, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("internal");
        tags3.add("team");
        tags3.add("external");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "charlie@example.com", customFields, templateId, tags3);

        // Verify OR tag search (default: matchAll=false)
        List<String> orResults = Main.apiSearchByAudience(Set.of("internal", "external"), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));

        // Verify AND tag search (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(Set.of("internal", "external"), true);
        assertFalse(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId2));
        assertTrue(andResults.contains(releaseId3));
    }
}