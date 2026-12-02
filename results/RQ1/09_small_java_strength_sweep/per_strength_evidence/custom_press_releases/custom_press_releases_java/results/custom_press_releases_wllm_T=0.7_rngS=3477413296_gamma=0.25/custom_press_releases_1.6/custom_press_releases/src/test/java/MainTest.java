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
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Render the release and check the output
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify that further updates are not allowed
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceB");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("audienceA");
        tags3.add("audienceB");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields, templateId, tags3);

        // Search with OR semantics (matchAll=false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId3));
        assertFalse(matchingReleasesOr.contains(releaseId2));

        // Search with AND semantics (matchAll=true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags3, true);
        assertTrue(matchingReleasesAnd.contains(releaseId3));
        assertFalse(matchingReleasesAnd.contains(releaseId1));
        assertFalse(matchingReleasesAnd.contains(releaseId2));
    }

    @Test
    public void testVersionHistory() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update the release fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }
}