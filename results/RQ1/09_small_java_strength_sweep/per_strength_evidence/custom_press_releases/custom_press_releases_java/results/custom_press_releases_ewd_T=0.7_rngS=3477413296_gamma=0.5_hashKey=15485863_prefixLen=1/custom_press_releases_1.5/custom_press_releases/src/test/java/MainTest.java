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
        // Initialize the store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_0", templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Render the plain text of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_0", templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Update a field in the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(2)); // Initial version + updated version
        assertEquals(2, versionNumbers.size());

        // Render the plain text after update
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nInitial Body\nContact: Initial Contact", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_0", templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempting to update in PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Attempting to submit from PUBLISHED state should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempting to publish from DRAFT state should fail
        Main.apiResetInMemoryStore();
        releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template_0", templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", customFields, templateId, tags1);
        assertEquals("release_0", releaseId1);

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", customFields, templateId, tags2);
        assertEquals("release_1", releaseId2);

        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", customFields, templateId, tags3);
        assertEquals("release_2", releaseId3);

        // Search for releases with tag2
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), false);
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId2));
        assertEquals(2, matchingReleaseIdsOr.size());

        // Search for releases with both tag1 and tag2
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag2")), true);
        assertTrue(matchingReleaseIdsAnd.contains(releaseId1));
        assertEquals(1, matchingReleaseIdsAnd.size());
    }
}