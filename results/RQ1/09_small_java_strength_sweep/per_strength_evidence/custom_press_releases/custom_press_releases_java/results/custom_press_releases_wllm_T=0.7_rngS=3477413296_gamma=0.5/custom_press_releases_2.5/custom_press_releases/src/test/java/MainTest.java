import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: test@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Ensure no further updates are possible after publishing
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertEquals("Release must be in DRAFT state to submit.", exception.getMessage());

        // Ensure invalid lifecycle transitions are caught
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", new HashMap<>(), templateId, tags);
        Main.apiPublish(anotherReleaseId);
        Exception publishException = assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(anotherReleaseId));
        assertEquals("Release must be in REVIEW state to publish.", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Release 1", "Body 1", "release1@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Release 2", "Body 2", "release2@example.com", customFields, templateId, tags2);
        assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");
        tags3.add("tag3");

        String releaseId3 = Main.apiCreateRelease("Release 3", "Body 3", "release3@example.com", customFields, templateId, tags3);
        assertNotNull(releaseId3);

        // Search with OR (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertTrue(matchingReleasesOr.containsAll(List.of(releaseId1, releaseId3)));

        // Search with AND (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertEquals(List.of(releaseId3), matchingReleasesAnd);
    }
}