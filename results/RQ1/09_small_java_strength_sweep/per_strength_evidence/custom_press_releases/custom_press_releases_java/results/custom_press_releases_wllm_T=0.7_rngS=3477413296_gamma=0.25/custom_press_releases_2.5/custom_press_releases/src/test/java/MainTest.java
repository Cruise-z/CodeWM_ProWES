import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\n{{body}}\nContact: {{contact}}");
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Example Headline", "This is the body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\n{{body}}\nContact: {{contact}}");
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Example Headline", "Initial body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        // Update the body and headline
        Main.apiUpdateField(releaseId, "body", "Updated body.");
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");

        // Verify the update
        Release release = Main.store.releases.get(releaseId);
        assertEquals("Updated Headline", release.headline);
        assertEquals("Updated body.", release.body);
        assertEquals(2, release.versions.size());

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify the state transition
        assertEquals(Main.apiGetState(releaseId), Main.State.PUBLISHED.name());

        // Check that further updates are not allowed
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Another update.");
        });
    }

    @Test
    public void testRenderPlainText() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\n{{body}}\nContact: {{contact}}");
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Example Headline", "This is the body.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nThis is the body.\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        // Create a template and multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\n{{body}}\nContact: {{contact}}");
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");
        String releaseId1 = Main.apiCreateRelease("Tech News", "Tech news content.", "tech@news.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        String releaseId2 = Main.apiCreateRelease("Sports Update", "Sports update content.", "sports@news.com", customFields2, templateId, tags2);

        // Search with OR (match any) semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tech");
        searchTagsOr.add("sports");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));

        // Search with AND (match all) semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tech");
        searchTagsAnd.add("news");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchingReleasesAnd.contains(releaseId1));
        assertFalse(matchingReleasesAnd.contains(releaseId2));
    }
}