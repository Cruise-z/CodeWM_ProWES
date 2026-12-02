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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is the {body} by {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalField", "value");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("update");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, this is the Test Body by test@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is the {body} by {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalField", "value");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update a field in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline After Publishing"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is the {body} by {contact}");
        assertNotNull(templateId);

        // Create first release
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("additionalField", "value1");
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("update");
        String releaseId1 = Main.apiCreateRelease("First Headline", "First Body", "test1@example.com", customFields1, templateId, tags1);
        assertNotNull(releaseId1);

        // Create second release
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("additionalField", "value2");
        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        String releaseId2 = Main.apiCreateRelease("Second Headline", "Second Body", "test2@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with OR condition
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("news")), false);
        assertEquals(2, matchingReleasesOr.size());

        // Search with AND condition
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("news", "update")), true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId1, matchingReleasesAnd.get(0));
    }
}