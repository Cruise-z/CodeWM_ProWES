import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Initialize the store by resetting it
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_0", templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Breaking News", "This is a breaking news story.", "contact@example.com", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Breaking News\nThis is a breaking news story.\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_0", templateId);

        // Create a release
        Set<String> tags = new HashSet<>();
        tags.add("tech");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", null, templateId, tags);
        assertEquals("release_0", releaseId);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Tech News", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_0", templateId1);

        String templateId2 = Main.apiCreateTemplate("Entertainment", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_1", templateId2);

        // Create releases
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");

        String releaseId1 = Main.apiCreateRelease("Tech Headline", "Tech Story", "tech@example.com", null, templateId1, tags1);
        assertEquals("release_0", releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("movies");
        tags2.add("news");

        String releaseId2 = Main.apiCreateRelease("Movie Headline", "Movie Story", "movie@example.com", null, templateId2, tags2);
        assertEquals("release_1", releaseId2);

        // Search for releases with AND semantics
        Set<String> andTags = new HashSet<>();
        andTags.add("tech");
        andTags.add("news");
        List<String> andMatchingReleases = Main.apiSearchByAudience(andTags, true);
        assertEquals(1, andMatchingReleases.size());
        assertTrue(andMatchingReleases.contains(releaseId1));

        // Search for releases with OR semantics
        Set<String> orTags = new HashSet<>();
        orTags.add("tech");
        orTags.add("movies");
        List<String> orMatchingReleases = Main.apiSearchByAudience(orTags, false);
        assertEquals(2, orMatchingReleases.size());
        assertTrue(orMatchingReleases.contains(releaseId1));
        assertTrue(orMatchingReleases.contains(releaseId2));
    }

    @Test
    public void testValidation() {
        // Attempt to create a release with invalid fields
        Set<String> tags = new HashSet<>();
        tags.add("invalid");

        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(null, "Body", "contact@example.com", null, "template_0", tags));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Headline", null, "contact@example.com", null, "template_0", tags));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Headline", "Body", null, null, "template_0", tags));

        // Create a valid release
        String releaseId = Main.apiCreateRelease("Valid Headline", "Valid Body", "valid@example.com", null, "template_0", tags);
        assertEquals("release_0", releaseId);

        // Update fields with invalid values
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", ""));
    }
}