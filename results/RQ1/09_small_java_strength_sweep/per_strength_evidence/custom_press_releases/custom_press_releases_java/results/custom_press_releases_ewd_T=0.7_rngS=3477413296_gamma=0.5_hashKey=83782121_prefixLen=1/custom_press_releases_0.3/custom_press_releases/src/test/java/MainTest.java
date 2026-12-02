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
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body. Contact us at contact@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "Headline: ${headline}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update in published state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases
        String templateId = Main.apiCreateTemplate("Search Template", "Template Text");

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");
        String releaseId1 = Main.apiCreateRelease("Headline A", "Body A", "contactA@example.com", customFields, templateId, tags1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");
        String releaseId2 = Main.apiCreateRelease("Headline B", "Body B", "contactB@example.com", customFields, templateId, tags2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tagA");
        tags3.add("tagC");
        String releaseId3 = Main.apiCreateRelease("Headline C", "Body C", "contactC@example.com", customFields, templateId, tags3);

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tagA");
        searchTagsOr.add("tagC");
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), searchResultsOr);

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tagA");
        searchTagsAnd.add("tagC");
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId3), searchResultsAnd);
    }
}