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
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("exampleField", "exampleValue");

        Set<String> tags = new HashSet<>();
        tags.add("exampleTag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plaintext of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initialContact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updatedContact@example.com");

        // Check version snapshotting
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection on PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create some templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");

        // Create some releases with tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);

        // Tag search: matchAll=false
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tagB");
        List<String> matchedIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchedIdsOr.containsAll(List.of(releaseId1, releaseId2)));

        // Tag search: matchAll=true
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tagA");
        searchTagsAnd.add("tagB");
        List<String> matchedIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId1), matchedIdsAnd);
    }
}