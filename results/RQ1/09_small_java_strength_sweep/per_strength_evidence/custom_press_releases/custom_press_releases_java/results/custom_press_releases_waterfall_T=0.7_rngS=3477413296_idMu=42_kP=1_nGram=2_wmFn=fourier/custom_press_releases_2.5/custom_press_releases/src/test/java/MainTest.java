import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline - Test Body - Test Contact", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "custom1", "updatedValue1");

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update published release
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in a PUBLISHED release", exception.getMessage());

        // Attempt to publish from DRAFT
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", new HashMap<>(), templateId, new HashSet<>());
        Main.apiPublish(anotherReleaseId);
        assertEquals("DRAFT", Main.apiGetState(anotherReleaseId));

        // Attempt to publish from REVIEW
        Main.apiSubmit(anotherReleaseId);
        Main.apiPublish(anotherReleaseId);
        assertEquals("PUBLISHED", Main.apiGetState(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");
        assertNotNull(templateId);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag2");
        tags3.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", new HashMap<>(), templateId, tags3);

        // Search with matchAll = false (OR)
        List<String> resultOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1")), false);
        assertEquals(2, resultOr.size());
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));

        // Search with matchAll = true (AND)
        List<String> resultAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), true);
        assertEquals(1, resultAnd.size());
        assertTrue(resultAnd.contains(releaseId1));
    }
}