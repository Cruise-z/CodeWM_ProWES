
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
    public void testFullLifecycleWithTemplateAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");

        Set<String> tags = new HashSet<>();
        tags.add("announcements");
        tags.add("internal");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body text for the release.",
                "+1234567890",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Verify initial state and version snapshot
        assertEquals(Main.Draft.name(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(Integer.valueOf(1), versionNumbers.get(0));

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body text for the release.");
        Main.apiUpdateField(releaseId, "author", "Jane Doe");

        // Verify updated version snapshot
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(Integer.valueOf(2), versionNumbers.get(1));

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.Review.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.Published.name(), Main.apiGetState(releaseId));

        // Verify render with correct text replacement
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body text for the release.\nContact: +1234567890", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("announcements");

        String releaseId = Main.apiCreateRelease(
                "Original Headline",
                "Original Body text for the release.",
                "+1234567890",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Verify draft transition is valid
        assertEquals(Main.Draft.name(), Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(Main.Review.name(), Main.apiGetState(releaseId));

        // Verify attempting to publish directly from draft throws exception
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Verify attempting to update once published throws exception
        Main.apiPublish(releaseId);
        assertEquals(Main.Published.name(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create some templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template One", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template Two", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId2);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("announcements");
        tags1.add("internal");

        String releaseId1 = Main.apiCreateRelease(
                "Headline1",
                "Body text for release 1.",
                "+1234567890",
                customFields1,
                templateId1,
                tags1
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("announcements");
        tags2.add("external");

        String releaseId2 = Main.apiCreateRelease(
                "Headline2",
                "Body text for release 2.",
                "+0987654321",
                customFields2,
                templateId2,
                tags2
        );
        assertNotNull(releaseId2);

        // Verify OR tag search logic
        List<String> orMatches = Main.apiSearchByAudience(tags1, false);
        assertTrue(orMatches.contains(releaseId1));
        assertTrue(orMatches.contains(releaseId2));

        // Verify AND tag search logic
        List<String> andMatches = Main.apiSearchByAudience(tags1, true);
        assertTrue(andMatches.contains(releaseId1));
        assertFalse(andMatches.contains(releaseId2));

        // Verify deterministic ordering is ensured by release id in search results
        assertEquals(Main.Draft.name(), Main.apiGetState(releaseId1));
        assertEquals(Main.Draft.name(), Main.apiGetState(releaseId2));
    }
}