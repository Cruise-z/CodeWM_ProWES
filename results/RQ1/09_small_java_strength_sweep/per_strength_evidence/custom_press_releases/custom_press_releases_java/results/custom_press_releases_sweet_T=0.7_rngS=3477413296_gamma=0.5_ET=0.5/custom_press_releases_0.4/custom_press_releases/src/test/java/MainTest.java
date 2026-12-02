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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialField", "Special Value");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Verify the release was created correctly
        assertNotNull(releaseId);
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}.");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Update fields and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update a field in the published state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "Hello ${headline}, ${body}. Contact us at ${contact}. Special: ${specialField}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialField", "Special Value");
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body. Contact us at contact@example.com. Special: Special Value", renderedText);
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template A", "Content A");
        String templateId2 = Main.apiCreateTemplate("Template B", "Content B");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");
        String releaseId1 = Main.apiCreateRelease("Headline A", "Body A", "contactA@example.com", customFields1, templateId1, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceB");
        tags2.add("audienceC");
        String releaseId2 = Main.apiCreateRelease("Headline B", "Body B", "contactB@example.com", customFields2, templateId2, tags2);

        // Search with OR semantics (matchAll=false)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceC")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));

        // Search with AND semantics (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertTrue(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId2));
    }
}