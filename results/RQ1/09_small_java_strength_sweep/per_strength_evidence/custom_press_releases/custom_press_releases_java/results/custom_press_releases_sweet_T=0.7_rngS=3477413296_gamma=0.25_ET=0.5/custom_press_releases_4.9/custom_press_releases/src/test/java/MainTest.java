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
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("exampleField", "exampleValue");

        Set<String> tags = new HashSet<>();
        tags.add("exampleTag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: contact@example.com", renderedText);

        // Check that unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        assertNotNull(templateIdWithUnknownPlaceholder);

        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateIdWithUnknownPlaceholder, tags);
        assertNotNull(releaseIdWithUnknownPlaceholder);

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: contact@example.com\nUnknown: {unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("exampleField", "exampleValue");

        Set<String> tags = new HashSet<>();
        tags.add("exampleTag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial state
        assertEquals(Main.apiGetState(releaseId), Main.State.DRAFT.name());

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.REVIEW.name());

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.PUBLISHED.name());

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Check that further updates are not possible after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId2);

        // Create some releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("exampleField", "exampleValue1");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("exampleField", "exampleValue2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);
        assertNotNull(releaseId2);

        // Search with OR semantics (matchAll=false)
        List<String> orMatchResults = Main.apiSearchByAudience(Set.of("tagA"), false);
        assertTrue(orMatchResults.contains(releaseId1));
        assertFalse(orMatchResults.contains(releaseId2));

        // Search with OR semantics (matchAll=false)
        List<String> orMatchResults2 = Main.apiSearchByAudience(Set.of("tagB"), false);
        assertTrue(orMatchResults2.contains(releaseId1));
        assertTrue(orMatchResults2.contains(releaseId2));

        // Search with AND semantics (matchAll=true)
        List<String> andMatchResults = Main.apiSearchByAudience(Set.of("tagA", "tagB"), true);
        assertTrue(andMatchResults.contains(releaseId1));
        assertFalse(andMatchResults.contains(releaseId2));

        // Search with AND semantics (matchAll=true)
        List<String> andMatchResults2 = Main.apiSearchByAudience(Set.of("tagB", "tagC"), true);
        assertFalse(andMatchResults2.contains(releaseId1));
        assertTrue(andMatchResults2.contains(releaseId2));

        // Search with empty tags (no matches)
        List<String> emptyMatchResults = Main.apiSearchByAudience(Set.of(), false);
        assertTrue(emptyMatchResults.isEmpty());
    }
}