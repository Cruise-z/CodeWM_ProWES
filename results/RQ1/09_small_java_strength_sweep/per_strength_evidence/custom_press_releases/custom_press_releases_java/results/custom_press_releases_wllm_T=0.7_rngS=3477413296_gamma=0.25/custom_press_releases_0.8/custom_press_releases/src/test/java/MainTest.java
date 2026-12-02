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
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);

        // Verify placeholder substitution
        String expectedRenderedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\ncustom1: value1\ncustom2: value2";
        String actualRenderedText = renderedText.replace("Test Headline", "${headline}")
                                              .replace("Test Body", "${body}")
                                              .replace("Test Contact", "${contact}");
        for (Map.Entry<String, String> entry : customFields.entrySet()) {
            actualRenderedText = actualRenderedText.replace("${" + entry.getKey() + "}", entry.getValue());
        }
        assertEquals(expectedRenderedText, "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\ncustom1: value1\ncustom2: value2");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify invalid transitions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Rejected Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Template 1 Text");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Template 2 Text");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId2, tags2);

        // Search with OR (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");
        searchTagsOr.add("tag3");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), matchingReleasesOr);

        // Search with AND (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag2");
        searchTagsAnd.add("tag3");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId2), matchingReleasesAnd);
    }
}