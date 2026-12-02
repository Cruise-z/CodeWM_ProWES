import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateAndReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, ${headline}!\n${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease(
                "Welcome to Our Service",
                "We are excited to announce our new service!",
                "support@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);
    }

    @Test
    public void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, ${headline}!\n${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Smith");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Important Update",
                "Please find details about the upcoming update.",
                "info@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Jane Smith, Important Update!\nPlease find details about the upcoming update.\nContact: info@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, ${headline}!\n${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");

        Set<String> tags = new HashSet<>();
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease(
                "Initial Release",
                "This is the initial release.",
                "support@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Release");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no updates allowed after publish
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${name}, ${headline}!\n${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Bob");

        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        String releaseId1 = Main.apiCreateRelease(
                "Release 1",
                "Details for release 1.",
                "info@example.com",
                customFields1,
                templateId,
                tags1
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Charlie");

        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");

        String releaseId2 = Main.apiCreateRelease(
                "Release 2",
                "Details for release 2.",
                "support@example.com",
                customFields2,
                templateId,
                tags2
        );
        assertNotNull(releaseId2);

        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId1));

        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
    }
}