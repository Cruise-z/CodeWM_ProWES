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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom: {customField}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom: Custom Value", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", new HashMap<>(), unknownTemplateId, new HashSet<>());
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nUnknown: {unknown}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("lifecycleTest");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Attempt to update in PUBLISHED state
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Verify lifecycle transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "{headline}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "{headline}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tagD");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", new HashMap<>(), templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", new HashMap<>(), templateId1, tags3);

        // Perform OR search (matchAll=false)
        List<String> orSearchResult = Main.apiSearchByAudience(Set.of("tagB", "tagD"), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), orSearchResult);

        // Perform AND search (matchAll=true)
        List<String> andSearchResult = Main.apiSearchByAudience(Set.of("tagA", "tagB"), true);
        assertEquals(List.of(releaseId1), andSearchResult);

        // Perform AND search with no matches
        List<String> noMatchSearchResult = Main.apiSearchByAudience(Set.of("tagA", "tagD"), true);
        assertTrue(noMatchSearchResult.isEmpty());
    }
}