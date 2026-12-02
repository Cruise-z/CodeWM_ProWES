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
    public void setup() {
        Main.main(new String[]{});
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-0", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("release-0", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: contact@example.com", renderedText);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Initial Body\nContact: contact@example.com", renderedText);

        // Unknown placeholders remain unchanged
        String templateIdWithUnknownPlaceholders = Main.apiCreateTemplate("Template with Unknown Placeholders", "Unknown: ${unknown}");
        String releaseIdWithUnknownPlaceholders = Main.apiCreateRelease("Headline", "Body", "Contact", new HashMap<>(), templateIdWithUnknownPlaceholders, new HashSet<>());
        String renderedTextWithUnknownPlaceholders = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholders);
        assertEquals("Unknown: ${unknown}", renderedTextWithUnknownPlaceholders);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-0", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("release-0", releaseId);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-0", templateId);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", new HashMap<>(), templateId, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceA");
        tags2.add("audienceC");
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", new HashMap<>(), templateId, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("audienceB");
        tags3.add("audienceC");
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", new HashMap<>(), templateId, tags3);

        // Search with matchAll=false (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("audienceA");
        searchTagsOr.add("audienceC");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertTrue(matchingReleasesOr.contains(releaseId3));

        // Search with matchAll=true (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("audienceA");
        searchTagsAnd.add("audienceB");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId1));
    }
}