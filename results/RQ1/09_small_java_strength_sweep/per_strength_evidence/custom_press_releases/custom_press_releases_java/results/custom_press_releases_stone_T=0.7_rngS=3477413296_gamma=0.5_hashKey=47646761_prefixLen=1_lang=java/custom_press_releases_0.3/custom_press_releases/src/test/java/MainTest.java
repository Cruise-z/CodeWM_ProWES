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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, {{headline}}: {{body}}. Contact us at {{contact}}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        String releaseId = Main.apiCreateRelease("Welcome to Our Service", "We are excited to announce our new service.", "support@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, Welcome to Our Service: We are excited to announce our new service. Contact us at support@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{{headline}}: {{body}}. Contact us at {{contact}}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update a PUBLISHED release", exception.getMessage());

        // Attempt to publish again
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot publish a non-REVIEW release", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "{{headline}}: {{body}}. Contact us at {{contact}}.");
        String templateId2 = Main.apiCreateTemplate("Template 2", "{{headline}}: {{body}}. Contact us at {{contact}}.");

        Set<String> tags1 = new HashSet<>(Set.of("news", "important"));
        Set<String> tags2 = new HashSet<>(Set.of("news", "update"));
        Set<String> tags3 = new HashSet<>(Set.of("event"));

        Map<String, String> customFields1 = new HashMap<>();
        Map<String, String> customFields2 = new HashMap<>();
        Map<String, String> customFields3 = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields3, templateId2, tags3);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Set.of("news", "important")), true);
        assertEquals(List.of(releaseId1), andResults);

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Set.of("news", "update")), false);
        assertEquals(List.of(releaseId1, releaseId2), orResults);
    }
}