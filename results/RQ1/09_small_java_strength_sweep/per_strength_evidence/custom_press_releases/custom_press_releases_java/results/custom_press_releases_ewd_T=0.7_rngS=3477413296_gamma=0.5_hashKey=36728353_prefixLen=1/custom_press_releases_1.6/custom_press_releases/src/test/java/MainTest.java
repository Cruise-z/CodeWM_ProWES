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
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{name}}, this is {{company}}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("company", "Tech Corp");

        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("general");

        String releaseId = Main.apiCreateRelease("Meeting Scheduled", "We have scheduled a meeting.", "contact@example.com", customFields, templateId, tags);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is Tech Corp.", renderedText);

        // Check that unknown placeholders remain unchanged
        String unknownPlaceholderTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", "Hello {{unknown}}!");
        String unknownPlaceholderReleaseId = Main.apiCreateRelease("Greeting", "Greetings!", "contact@example.com", customFields, unknownPlaceholderTemplateId, tags);
        String unknownPlaceholderRenderedText = Main.apiRenderPlainText(unknownPlaceholderReleaseId);
        assertEquals("Hello {{unknown}}!", unknownPlaceholderRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "Hello {{name}}!");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Doe");

        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");

        String releaseId = Main.apiCreateRelease("Initial Release", "Initial content.", "contact@example.com", customFields, templateId, tags);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated content.");
        Main.apiUpdateField(releaseId, "name", "Alice Doe");

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Arrays.asList(1, 2, 3), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update in published state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Try to publish again from draft state
        String anotherReleaseId = Main.apiCreateRelease("Another Initial Release", "Another content.", "contact@example.com", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "User 1");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        String releaseId1 = Main.apiCreateRelease("Release 1", "Content 1", "contact@example.com", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "User 2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        String releaseId2 = Main.apiCreateRelease("Release 2", "Content 2", "contact@example.com", customFields2, templateId2, tags2);

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tagA", "tagC")), false);
        assertEquals(Arrays.asList(releaseId1, releaseId2), orResults);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tagA", "tagB")), true);
        assertEquals(Arrays.asList(releaseId1), andResults);

        // Search with no matches
        List<String> noMatchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tagX", "tagY")), false);
        assertEquals(Arrays.asList(), noMatchResults);
    }
}