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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertEquals("template_0", templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Render the plain text and check the result
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testUpdateFieldsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertEquals("template_0", templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Update the headline and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Render the plain text and check the result
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nInitial Body\nContact: initial@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertEquals("template_0", templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Transition from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Transition from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Trying to update in PUBLISHED state should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Not Work"));

        // Trying to invalid transition should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.transitionState(releaseId, State.DRAFT, State.PUBLISHED));
    }

    @Test
    public void testSearchByAudience() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertEquals("template_0", templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Release 1 Headline", "Release 1 Body", "contact1@example.com", customFields1, templateId, tags1);
        assertEquals("release_0", releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Release 2 Headline", "Release 2 Body", "contact2@example.com", customFields2, templateId, tags2);
        assertEquals("release_1", releaseId2);

        // Search for releases with tag2
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(matchingReleaseIdsOr.containsAll(List.of("release_0", "release_1")));

        // Search for releases with both tag1 and tag2
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(List.of("release_0"), matchingReleaseIdsAnd);
    }

    @Test
    public void testValidation() {
        // Trying to create a release with null headline should throw an exception
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease(null, "Test Body", "contact@example.com", new HashMap<>(), "template_0", new HashSet<>()));

        // Trying to create a release with empty body should throw an exception
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Test Headline", "", "contact@example.com", new HashMap<>(), "template_0", new HashSet<>()));

        // Trying to create a release with null contact should throw an exception
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Test Headline", "Test Body", null, new HashMap<>(), "template_0", new HashSet<>()));
    }
}