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
        tags.add("finance");
        tags.add("market");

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
        tags.add("finance");
        tags.add("market");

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

        // Attempt to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempt to publish a draft directly
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another_contact@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(anotherReleaseId);

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template2", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId2);

        // Release with tags "finance", "market"
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("finance");
        tags1.add("market");
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields1, templateId1, tags1);
        assertNotNull(releaseId1);

        // Release with tags "tech", "market"
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tech");
        tags2.add("market");
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields2, templateId2, tags2);
        assertNotNull(releaseId2);

        // Release with tags "finance", "tech"
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("finance");
        tags3.add("tech");
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields3, templateId1, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("finance");
        searchTagsOr.add("tech");

        List<String> orResults = Main.apiSearchByAudience(searchTagsOr, false);
        assertTrue(orResults.containsAll(List.of(releaseId1, releaseId2, releaseId3)));

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("finance");
        searchTagsAnd.add("tech");

        List<String> andResults = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId3), andResults);
    }
}