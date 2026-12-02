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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${description}.");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("description", "test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is the body of the test release.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello World");
        assertNotNull(templateId);

        // Create a release using the template
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                new HashMap<>(),
                templateId,
                Set.of("audience1")
        );
        assertNotNull(releaseId);

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transition
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update a published release (should throw exception)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update a PUBLISHED release", exception.getMessage());

        // Attempt to submit a published release (should throw exception)
        Exception submitException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Invalid transition from PUBLISHED", submitException.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");
        assertNotNull(templateId2);

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact@example.com",
                new HashMap<>(),
                templateId1,
                Set.of("tag1", "tag2")
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact@example.com",
                new HashMap<>(),
                templateId1,
                Set.of("tag2", "tag3")
        );
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact@example.com",
                new HashMap<>(),
                templateId2,
                Set.of("tag1", "tag3", "tag4")
        );
        assertNotNull(releaseId3);

        // Search with OR semantics (matchAll=false)
        List<String> searchResultsOr = Main.apiSearchByAudience(Set.of("tag2", "tag4"), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), searchResultsOr);

        // Search with AND semantics (matchAll=true)
        List<String> searchResultsAnd = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(List.of(releaseId2), searchResultsAnd);

        // Search with non-existing tags
        List<String> searchResultsNonExisting = Main.apiSearchByAudience(Set.of("tag5"), false);
        assertTrue(searchResultsNonExisting.isEmpty());
    }
}