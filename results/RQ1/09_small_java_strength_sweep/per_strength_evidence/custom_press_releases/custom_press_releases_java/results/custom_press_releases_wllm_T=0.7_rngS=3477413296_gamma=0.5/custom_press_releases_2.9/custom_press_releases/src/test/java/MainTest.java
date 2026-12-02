import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Initialize the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertEquals("T1", templateId, "First template ID should be T1");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertEquals("R1", releaseId, "First release ID should be R1");

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: test@example.com", renderedText,
                "Rendered text does not match expected output");

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(0), versionNumbers, "Initial version number should be 0");
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "customValue");

        // Check version history after updates
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(0, 1, 2, 3), versionNumbers, "Version numbers do not match expected output");

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId), "State should be REVIEW after submitting");

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId), "State should be PUBLISHED after publishing");

        // Ensure updates are rejected when state is PUBLISHED
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId), "State should remain PUBLISHED");
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();

        // Release 1: tag1, tag2
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        Main.apiCreateRelease("Headline1", "Body1", "test1@example.com", customFields, templateId, tags1);

        // Release 2: tag2, tag3
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        Main.apiCreateRelease("Headline2", "Body2", "test2@example.com", customFields, templateId, tags2);

        // Release 3: tag3, tag4
        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");
        tags3.add("tag4");
        Main.apiCreateRelease("Headline3", "Body3", "test3@example.com", customFields, templateId, tags3);

        // Search with OR (matchAll=false)
        List<String> matchingIdsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag3")), false);
        assertEquals(List.of("R1", "R2", "R3"), matchingIdsOr, "Search with OR should return all releases with matching tags");

        // Search with AND (matchAll=true)
        List<String> matchingIdsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertEquals(List.of("R1"), matchingIdsAnd, "Search with AND should return only releases with all specified tags");
    }
}