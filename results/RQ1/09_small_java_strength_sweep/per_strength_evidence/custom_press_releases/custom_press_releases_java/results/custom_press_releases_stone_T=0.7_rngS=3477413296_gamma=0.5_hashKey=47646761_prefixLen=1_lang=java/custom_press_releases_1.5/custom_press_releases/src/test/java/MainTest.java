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
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Extra information here");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: contact@example.com\nExtra: Extra information here", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{unknown} {headline}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Test Headline", "", "", new HashMap<>(), unknownTemplateId, new HashSet<>());
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("{unknown} Test Headline", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields and verify version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("gaming");
        String releaseId1 = Main.apiCreateRelease("Tech Gaming News", "", "", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        String releaseId2 = Main.apiCreateRelease("Sports Event", "", "", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("tech");
        tags3.add("music");
        String releaseId3 = Main.apiCreateRelease("Tech Music Conference", "", "", customFields3, templateId, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tech");
        searchTagsOr.add("sports");
        List<String> matchingIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, matchingIdsOr.size());
        assertTrue(matchingIdsOr.contains(releaseId1));
        assertTrue(matchingIdsOr.contains(releaseId2));
        assertTrue(matchingIdsOr.contains(releaseId3));

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tech");
        searchTagsAnd.add("music");
        List<String> matchingIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingIdsAnd.size());
        assertEquals(releaseId3, matchingIdsAnd.get(0));
    }
}