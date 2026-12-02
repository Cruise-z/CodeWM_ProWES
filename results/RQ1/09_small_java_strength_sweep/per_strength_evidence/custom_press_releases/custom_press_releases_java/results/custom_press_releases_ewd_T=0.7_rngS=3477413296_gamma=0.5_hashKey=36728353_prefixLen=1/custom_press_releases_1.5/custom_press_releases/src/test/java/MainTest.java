import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>(Arrays.asList("audience1", "audience2"));
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Contact Info", customFields, templateId, tags);
        assertEquals("release-1", releaseId);
    }

    @Test
    public void testRenderPlainText() {
        // Create template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>(Arrays.asList("audience1", "audience2"));
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Contact Info", customFields, templateId, tags);
        assertEquals("release-1", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: Example Headline\nBody: Example Body\nContact: Contact Info";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>(Arrays.asList("audience1", "audience2"));
        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Contact Info", customFields, templateId, tags);
        assertEquals("release-1", releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check versions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Arrays.asList(1, 2), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to publish in incorrect state
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("template-1", templateId);

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(Arrays.asList("audience1", "audience2"));
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId, tags1);
        assertEquals("release-1", releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(Arrays.asList("audience2", "audience3"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId, tags2);
        assertEquals("release-2", releaseId2);

        // Search for releases with audience1
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audience1")), false);
        assertEquals(Arrays.asList("release-1"), searchResultsOr);

        // Search for releases with audience2 and audience3
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audience2", "audience3")), true);
        assertEquals(Arrays.asList("release-2"), searchResultsAnd);
    }
}