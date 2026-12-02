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

        String releaseId = Main.apiCreateRelease("Breaking News", "Important update available now.", "contact@example.com", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Breaking News\nImportant update available now.\nContact: contact@example.com", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholders = "${unknown}\n${headline}\n${body}\nContact: ${contact}";
        String templateIdWithUnknownPlaceholders = Main.apiCreateTemplate("Template with Unknown Placeholders", templateWithUnknownPlaceholders);
        String renderedTextWithUnknownPlaceholders = Main.apiRenderPlainText(releaseId);
        assertEquals("Breaking News\nImportant update available now.\nContact: contact@example.com", renderedTextWithUnknownPlaceholders);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Sample Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_0", templateId);

        // Create a release
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", new HashMap<>(), templateId, tags);
        assertEquals("release_0", releaseId);

        // Update headline and body
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify state transition
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Attempt to update in non-DRAFT/REVIEW state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertEquals(2, versionNumbers.size());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "${headline}\n${body}\nContact: ${contact}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "${headline}\n${body}\nContact: ${contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");

        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("news");

        String releaseId1 = Main.apiCreateRelease("Tech News", "Latest tech update.", "contact1@example.com", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Sports News", "Latest sports update.", "contact2@example.com", new HashMap<>(), templateId2, tags2);

        // Search with matchAll=false (OR semantics)
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId2));
        assertEquals(2, matchingReleaseIdsOr.size());

        // Search with matchAll=true (AND semantics)
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(matchingReleaseIdsAnd.contains(releaseId1));
        assertEquals(1, matchingReleaseIdsAnd.size());
    }
}