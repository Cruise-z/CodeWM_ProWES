import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreationAndReleaseCreation() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a ${type} message: ${message}");
        assertNotNull(templateId);
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "test");
        customFields.put("message", "Hello World");

        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                tags
        );
        
        assertNotNull(releaseId);
        
        // Verify initial state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Setup template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("test");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                tags
        );

        // Verify initial state and version
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 1);
        
        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 4);  // 1 initial + 3 updates
        
        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        
        // Verify that publishing directly from DRAFT fails
        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "Another Contact",
                customFields,
                templateId,
                tags
        );
        
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        
        // Verify that submitting from PUBLISHED fails
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
    }

    @Test
    public void testPlaceholderRendering() {
        // Setup template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${name}! This is a ${type} message: ${message}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "test");
        customFields.put("message", "Hello World");

        Set<String> tags = new HashSet<>();
        tags.add("test");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                tags
        );
        
        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello, Alice! This is a test message: Hello World");
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Setup multiple releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Sample Template");

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("test");
        tags1.add("example");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "Test Contact 1",
                customFields,
                templateId,
                tags1
        );
        
        Set<String> tags2 = new HashSet<>();
        tags2.add("test");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "Test Contact 2",
                customFields,
                templateId,
                tags2
        );
        
        Set<String> tags3 = new HashSet<>();
        tags3.add("example");

        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "Test Body 3",
                "Test Contact 3",
                customFields,
                templateId,
                tags3
        );
        
        // Search with AND semantics (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("test");
        searchTagsAnd.add("example");

        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(resultsAnd.size(), 1);
        assertTrue(resultsAnd.contains(releaseId1));

        // Search with OR semantics (matchAll = false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("test");

        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(resultsOr.size(), 2);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}