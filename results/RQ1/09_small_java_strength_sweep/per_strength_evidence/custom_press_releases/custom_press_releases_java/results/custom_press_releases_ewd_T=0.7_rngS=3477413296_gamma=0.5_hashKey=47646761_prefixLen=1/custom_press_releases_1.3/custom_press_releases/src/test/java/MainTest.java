import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, this is a ${purpose}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("purpose", "test");

        Set<String> tags = new HashSet<>();
        tags.add("test");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, this is a test.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${name}, this is a ${unknown}.";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template With Unknown", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateIdWithUnknown, tags);
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Hello Alice, this is a ${unknown}.", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Update fields (should create a new version)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Arrays.asList(1, 2, 3), versionNumbers);

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Invalid transitions should throw exceptions
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId); // Already in PUBLISHED state
        });
        assertEquals("Cannot transition to REVIEW from PUBLISHED", exception.getMessage());

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId); // Already in PUBLISHED state
        });
        assertEquals("Cannot transition to PUBLISHED from PUBLISHED", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}.");

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice");
        Set<String> tags1 = new HashSet<>(Arrays.asList("tag1", "tag2"));
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob");
        Set<String> tags2 = new HashSet<>(Arrays.asList("tag2", "tag3"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact@example.com", customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Charlie");
        Set<String> tags3 = new HashSet<>(Arrays.asList("tag4"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact@example.com", customFields3, templateId, tags3);

        // Search with AND (matchAll=true) semantics
        List<String> matchingIdsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1", "tag2")), true);
        assertEquals(Arrays.asList(releaseId1), matchingIdsAnd);

        // Search with OR (matchAll=false) semantics
        List<String> matchingIdsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag2", "tag4")), false);
        assertEquals(Arrays.asList(releaseId1, releaseId2, releaseId3), matchingIdsOr);

        // Search with no matching tags
        List<String> matchingIdsNone = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("nonexistent")), false);
        assertEquals(Collections.emptyList(), matchingIdsNone);
    }
}