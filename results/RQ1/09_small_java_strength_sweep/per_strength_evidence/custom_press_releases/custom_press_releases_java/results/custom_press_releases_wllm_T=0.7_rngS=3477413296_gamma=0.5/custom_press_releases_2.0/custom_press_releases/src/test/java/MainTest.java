import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        // Initialize and reset in-memory store before each test
        Main.main(new String[0]);
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "Some additional information");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: test@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "Some additional information");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit and Publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify version numbers again after state transition
        List<Integer> finalVersionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, finalVersionNumbers.size());

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", "Another Body"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFieldsRelease1 = new HashMap<>();
        customFieldsRelease1.put("additionalInfo", "Info for Release 1");

        Set<String> tagsRelease1 = new HashSet<>();
        tagsRelease1.add("audienceA");
        tagsRelease1.add("audienceB");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFieldsRelease1, templateId, tagsRelease1);

        Map<String, String> customFieldsRelease2 = new HashMap<>();
        customFieldsRelease2.put("additionalInfo", "Info for Release 2");

        Set<String> tagsRelease2 = new HashSet<>();
        tagsRelease2.add("audienceB");
        tagsRelease2.add("audienceC");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFieldsRelease2, templateId, tagsRelease2);

        Map<String, String> customFieldsRelease3 = new HashMap<>();
        customFieldsRelease3.put("additionalInfo", "Info for Release 3");

        Set<String> tagsRelease3 = new HashSet<>();
        tagsRelease3.add("audienceD");

        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFieldsRelease3, templateId, tagsRelease3);

        // Search with OR semantics (matchAll=false)
        Set<String> queryTagsOr = new HashSet<>();
        queryTagsOr.add("audienceB");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(queryTagsOr, false);
        assertEquals(2, matchingReleasesOr.size());

        // Search with AND semantics (matchAll=true)
        Set<String> queryTagsAnd = new HashSet<>();
        queryTagsAnd.add("audienceB");
        queryTagsAnd.add("audienceC");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(queryTagsAnd, true);
        assertEquals(1, matchingReleasesAnd.size());

        // Ensure deterministic ordering
        assertEquals(releaseId2, matchingReleasesAnd.get(0));
    }
}