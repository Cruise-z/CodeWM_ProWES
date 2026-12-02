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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Validate template creation
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                tags
        );

        // Validate release creation
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderingPlainText() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustom: {field1}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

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

        // Validate rendering
        assertEquals("Test Headline\nTest Body\nContact: Test Contact\nCustom: value1", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                tags
        );

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Validate version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update fields after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });

        assertEquals("Cannot update fields in a PUBLISHED release.", exception.getMessage());
    }

    @Test
    public void testTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        tags2.add("tag2");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag2");

        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Main.apiCreateRelease(
                "Headline1",
                "Body1",
                "Contact1",
                customFields,
                templateId,
                tags1
        );

        Main.apiCreateRelease(
                "Headline2",
                "Body2",
                "Contact2",
                customFields,
                templateId,
                tags2
        );

        Main.apiCreateRelease(
                "Headline3",
                "Body3",
                "Contact3",
                customFields,
                templateId,
                tags3
        );

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(1, andResults.size());

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("tag1", "tag2"), false);
        assertEquals(3, orResults.size());
    }
}