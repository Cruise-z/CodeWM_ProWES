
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
        
        // Verify updated state and version
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertTrue(versions.contains(1));
        assertTrue(versions.contains(2));
        
        // Submit the release for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        
        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        // Verify render with correct placeholders
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body text for anniversary celebration.\nContact: janedoe-contact@example.com\nJane Doe", renderedText);
        
        // Verify render with unknown placeholder left unchanged
        String templateWithUnknownPlaceholder = "{headline}\n{body}\nContact: {contact}\n{name}\n{unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Example Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Happy Anniversary!\nOur team is celebrating another year of success.\nContact: janedoe@example.com\nJane Doe\n{unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        
        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("team");
        tags.add("anniversary");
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
        
        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        
        // Cannot update once PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create some templates and releases
        Map<String, String> customFieldsTeam1 = new HashMap<>();
        Set<String> tagsTeam1 = new HashSet<>();
        tagsTeam1.add("team");
        tagsTeam1.add("anniversary");
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId1 = Main.apiCreateRelease("Happy Anniversary!", "Our team is celebrating another year of success.", "janedoe@example.com", customFieldsTeam1, templateId, tagsTeam1);
        
        Map<String, String> customFieldsTeam2 = new HashMap<>();
        Set<String> tagsTeam2 = new HashSet<>();
        tagsTeam2.add("team");
        tagsTeam2.add("milestone");
        String releaseId2 = Main.apiCreateRelease("Reached Milestone!", "Our team just reached a significant milestone.", "janedoe@example.com", customFieldsTeam2, templateId, tagsTeam2);
        
        Map<String, String> customFieldsTeam3 = new HashMap<>();
        Set<String> tagsTeam3 = new HashSet<>();
        tagsTeam3.add("individual");
        tagsTeam3.add("promotion");
        String releaseId3 = Main.apiCreateRelease("Congratulations John!", "John is promoted!", "janedoe@example.com", customFieldsTeam3, templateId, tagsTeam3);
        
        // Team AND tags match
        Set<String> queryBothTags = new HashSet<>();
        queryBothTags.add("team");
        queryBothTags.add("anniversary");
        List<String> matchesBothTags = Main.apiSearchByAudience(queryBothTags, true);
        assertEquals(1, matchesBothTags.size());
        assertTrue(matchesBothTags.contains(releaseId1));
        
        // Team OR tags match
        Set<String> queryEitherTag = new HashSet<>();
        queryEitherTag.add("team");
        queryEitherTag.add("promotion");
        List<String> matchesEitherTag = Main.apiSearchByAudience(queryEitherTag, false);
        assertEquals(3, matchesEitherTag.size());
        assertTrue(matchesEitherTag.contains(releaseId1));
        assertTrue(matchesEitherTag.contains(releaseId2));
        assertTrue(matchesEitherTag.contains(releaseId3));
        
        // Tag missing no matches
        Set<String> queryMissingTag = new HashSet<>();
        queryMissingTag.add("team");
        queryMissingTag.add("promotion");
        queryMissingTag.add("anniversary");
        List<String> matchesNoMatch = Main.apiSearchByAudience(queryMissingTag, true);
        assertEquals(0, matchesNoMatch.size());
    }
}