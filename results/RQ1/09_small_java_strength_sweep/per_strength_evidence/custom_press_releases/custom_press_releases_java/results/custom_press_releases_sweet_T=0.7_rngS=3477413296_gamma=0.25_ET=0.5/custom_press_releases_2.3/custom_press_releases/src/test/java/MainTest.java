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
        String templateId = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");

        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: contact@example.com", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template2", templateWithUnknownPlaceholder);
        assertNotNull(templateIdWithUnknown);

        String releaseIdWithUnknown = Main.apiCreateRelease("Unknown Headline", "Unknown Body", "unknown@example.com", new HashMap<>(), templateIdWithUnknown, new HashSet<>());
        assertNotNull(releaseIdWithUnknown);

        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Headline: Unknown Headline\nBody: Unknown Body\nContact: unknown@example.com\nUnknown: {unknown}", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");

        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");
        Main.apiUpdateField(releaseId, "author", "Jane Doe");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update a PUBLISHED release", exception.getMessage());

        // Verify invalid transitions
        String invalidReleaseId = Main.apiCreateRelease("Invalid Headline", "Invalid Body", "invalid@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(invalidReleaseId);

        Exception reviewFromPublishedException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiPublish(invalidReleaseId);
        });
        assertEquals("Invalid transition from DRAFT", reviewFromPublishedException.getMessage());

        Main.apiSubmit(invalidReleaseId);

        Exception publishFromReviewException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiPublish(invalidReleaseId);
        });
        assertEquals("Invalid transition from REVIEW", publishFromReviewException.getMessage());

        Main.apiPublish(invalidReleaseId);

        Exception publishFromPublishedException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiPublish(invalidReleaseId);
        });
        assertEquals("Invalid transition from PUBLISHED", publishFromPublishedException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");

        String releaseId1 = Main.apiCreateRelease("Tech News", "Tech Body", "tech_contact@example.com", new HashMap<>(), templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tech");

        String releaseId2 = Main.apiCreateRelease("Tech Article", "Tech Article Body", "tech_article_contact@example.com", new HashMap<>(), templateId, tags2);
        assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("sports");

        String releaseId3 = Main.apiCreateRelease("Sports Event", "Sports Event Body", "sports_contact@example.com", new HashMap<>(), templateId, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics (matchAll=false)
        List<String> orResults = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), orResults);

        // Search with AND semantics (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        assertEquals(List.of(releaseId1), andResults);
    }
}