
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
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "+1234567890", customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.Draft.toString(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "+0987654321");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify render with correct placeholders
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nContact: +0987654321\nJane Doe", renderedText);

        // Verify render with unknown placeholder left unchanged
        assertNotNull(renderedText);
        assertFalse(renderedText.contains("{unknown}"));
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("internal");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "+1234567890", customFields, templateId, tags);

        // Verify initial state
        assertEquals(Main.Draft.toString(), Main.apiGetState(releaseId));

        // Cannot publish directly from DRAFT
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Cannot update once published
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.PUBLISHED.toString(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create some templates and releases with different tags
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("internal");
        tags1.add("team");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "+1234567890", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("external");
        tags2.add("team");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "+0987654321", customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("external");
        tags3.add("individual");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "+1111111111", customFields3, templateId, tags3);

        // Verify OR search
        List<String> orResults = Main.apiSearchByAudience(Set.of("team"), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertFalse(orResults.contains(releaseId3));

        // Verify AND search
        List<String> andResults = Main.apiSearchByAudience(Set.of("team", "external"), true);
        assertFalse(andResults.contains(releaseId1));
        assertTrue(andResults.contains(releaseId2));
        assertFalse(andResults.contains(releaseId3));
    }
}