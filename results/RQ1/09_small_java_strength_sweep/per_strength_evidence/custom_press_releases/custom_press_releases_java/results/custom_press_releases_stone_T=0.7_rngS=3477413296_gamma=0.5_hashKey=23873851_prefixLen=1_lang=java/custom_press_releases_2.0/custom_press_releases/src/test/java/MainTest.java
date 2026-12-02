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
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String expectedRenderedText = "Headline: Test Headline, Body: Test Body, Contact: Test Contact";
        String actualRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, actualRenderedText);

        // Verify unknown placeholders remain unchanged
        templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Unknown: {{unknown}}";
        templateId = Main.apiCreateTemplate("Test Template with Unknown", templateText);
        releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        expectedRenderedText = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Unknown: {{unknown}}";
        actualRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, actualRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial + 2 updates
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit release (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish release (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Rejected Update"));

        // Verify invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId)); // Already PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already PUBLISHED
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("test", "example"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("example", "unique"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        String headline3 = "Headline 3";
        String body3 = "Body 3";
        String contact3 = "Contact 3";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("test", "unique"));
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("test"));
        List<String> matchedReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(matchedReleasesOr.containsAll(List.of(releaseId1, releaseId3))); // Both have 'test'
        assertEquals(2, matchedReleasesOr.size());

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("test", "unique"));
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertTrue(matchedReleasesAnd.contains(releaseId3)); // Only this one has both 'test' and 'unique'
        assertEquals(1, matchedReleasesAnd.size());

        // No match
        Set<String> searchTagsNoMatch = new HashSet<>(List.of("nonexistent"));
        List<String> matchedReleasesNoMatch = Main.apiSearchByAudience(searchTagsNoMatch, true);
        assertTrue(matchedReleasesNoMatch.isEmpty());
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}