import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Extra information");
        String releaseId = Main.apiCreateRelease(
            "Test Headline",
            "Test Body",
            "Test Contact",
            customFields,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag2"))
        );

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nExtra: Extra information", renderedText);

        // Verify unknown placeholders remain unchanged
        String unchangedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nExtra: Extra information", unchangedRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease(
            "Test Headline",
            "Test Body",
            "Test Contact",
            customFields,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag2"))
        );

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(Integer.valueOf(1), versionNumbers.get(0));
        assertEquals(Integer.valueOf(2), versionNumbers.get(1));

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update release in PUBLISHED state", exception.getMessage());

        // Verify invalid transitions throw exceptions
        Exception invalidTransitionException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Cannot transition from PUBLISHED to REVIEW", invalidTransitionException.getMessage());

        Exception invalidSubmitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot transition from PUBLISHED to PUBLISHED", invalidSubmitException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create first release
        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease(
            "Test Headline 1",
            "Test Body 1",
            "Test Contact 1",
            customFields1,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag2"))
        );

        // Create second release
        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease(
            "Test Headline 2",
            "Test Body 2",
            "Test Contact 2",
            customFields2,
            templateId,
            new HashSet<>(Arrays.asList("tag2", "tag3"))
        );

        // Create third release
        Map<String, String> customFields3 = new HashMap<>();
        String releaseId3 = Main.apiCreateRelease(
            "Test Headline 3",
            "Test Body 3",
            "Test Contact 3",
            customFields3,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag4"))
        );

        // Test OR search (any matching tag)
        List<String> orSearchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag3")), false);
        assertEquals(3, orSearchResults.size());
        assertTrue(orSearchResults.contains(releaseId1));
        assertTrue(orSearchResults.contains(releaseId2));
        assertTrue(orSearchResults.contains(releaseId3));

        // Test AND search (all tags must match)
        List<String> andSearchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertEquals(1, andSearchResults.size());
        assertEquals(releaseId1, andSearchResults.get(0));

        andSearchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag2", "tag3")), true);
        assertEquals(1, andSearchResults.size());
        assertEquals(releaseId2, andSearchResults.get(0));

        andSearchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag4")), true);
        assertEquals(1, andSearchResults.size());
        assertEquals(releaseId3, andSearchResults.get(0));

        andSearchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2", "tag4")), true);
        assertEquals(0, andSearchResults.size());
    }
}