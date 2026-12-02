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

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "John Doe", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plaintext of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: John Doe", renderedText);

        // Verify placeholders that do not exist remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        assertNotNull(templateIdWithUnknownPlaceholder);

        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Example Headline", "Example Body", "John Doe", customFields, templateIdWithUnknownPlaceholder, tags);
        assertNotNull(releaseIdWithUnknownPlaceholder);

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: John Doe\nUnknown: {unknown}", renderedTextWithUnknownPlaceholder);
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

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "John Doe", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the headline (should automatically create a new version)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("DRAFT", Main.apiGetState(releaseId)); // Still DRAFT after update

        // Submit the release (change state to REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release (change state to PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updating in PUBLISHED state throws an exception
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        // Verify cannot transition PUBLISHED state directly to REVIEW
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));        
        // Verify cannot transition PUBLISHED state directly to DRAFT
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));        
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Release with tags "sports" and "fun"
        String releaseId1 = Main.apiCreateRelease("Sports Headline", "Sports Body", "John Doe", new HashMap<>(), templateId, Set.of("sports", "fun"));
        assertNotNull(releaseId1);

        // Release with tags "sports" and "news"
        String releaseId2 = Main.apiCreateRelease("News Headline", "News Body", "Jane Smith", new HashMap<>(), templateId, Set.of("sports", "news"));
        assertNotNull(releaseId2);

        // Release with tags "fun" and "tech"
        String releaseId3 = Main.apiCreateRelease("Tech Headline", "Tech Body", "Alice Johnson", new HashMap<>(), templateId, Set.of("fun", "tech"));
        assertNotNull(releaseId3);

        // Verify OR (matchAll=false) search: Any overlapping tags return matching releases
        List<String> orMatchResults = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        assertNotNull(orMatchResults);
        assertTrue(orMatchResults.contains(releaseId1));
        assertTrue(orMatchResults.contains(releaseId2));
        assertTrue(orMatchResults.contains(releaseId3));

        // Verify AND (matchAll=true) search: Only exact tag match return matching releases
        List<String> andMatchResults = Main.apiSearchByAudience(Set.of("tech", "sports"), true);
        assertNotNull(andMatchResults);
        assertFalse(andMatchResults.contains(releaseId1));
        assertFalse(andMatchResults.contains(releaseId2));
        assertFalse(andMatchResults.contains(releaseId3));

        // Verify no matches for non-existent tags
        List<String> noMatchResults = Main.apiSearchByAudience(Set.of("fiction", "mystery"), false);
        assertNotNull(noMatchResults);
        assertTrue(noMatchResults.isEmpty());
    }
}