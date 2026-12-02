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

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "More details here.");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "More details here.");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Submit and publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions and versioning
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 3); // Initial, updated, published
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId1);
        assertNotNull(templateId2);

        // Create releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId1, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId2, tags2);
        assertNotNull(releaseId2);

        // Search with OR (matchAll=false)
        List<String> orResults = Main.apiSearchByAudience(tags2, false);
        assertTrue(orResults.contains(releaseId1)); // tag2
        assertTrue(orResults.contains(releaseId2)); // tag2 and tag3

        // Search with AND (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(tags2, true);
        assertFalse(andResults.contains(releaseId1)); // does not contain tag3
        assertTrue(andResults.contains(releaseId2)); // contains tag2 and tag3
    }
}