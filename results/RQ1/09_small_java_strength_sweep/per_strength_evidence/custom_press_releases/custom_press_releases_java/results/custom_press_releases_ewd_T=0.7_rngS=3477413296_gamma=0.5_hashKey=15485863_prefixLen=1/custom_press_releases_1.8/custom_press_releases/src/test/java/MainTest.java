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
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${name}, this is a ${description}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("description", "test release");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertEquals(1, versionNumbers.size());
    }

    @Test
    public void testUpdateField() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${name}, this is a ${description}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("description", "initial description");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Update a field
        Main.apiUpdateField(releaseId, "description", "updated description");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(2));
        assertEquals(2, versionNumbers.size());

        // Render the plain text to verify the changes
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertTrue(renderedText.contains("updated description"));
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${name}, this is a ${description}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("description", "test release");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Transition from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Transition from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempting to update after publishing should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "description", "should not work"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${name}, this is a ${description}.");

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("description", "first release");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        String releaseId1 = Main.apiCreateRelease(
                "First Release",
                "First Body",
                "contact@example.com",
                customFields,
                templateId,
                tags1
        );

        customFields.put("description", "second release");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        String releaseId2 = Main.apiCreateRelease(
                "Second Release",
                "Second Body",
                "contact@example.com",
                customFields,
                templateId,
                tags2
        );

        // Search for releases with tagB (OR semantics)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("tagB")), false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertEquals(2, matchingReleasesOr.size());

        // Search for releases with both tagA and tagB (AND semantics)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tagA", "tagB")), true);
        assertTrue(matchingReleasesAnd.contains(releaseId1));
        assertEquals(1, matchingReleasesAnd.size());
    }
}