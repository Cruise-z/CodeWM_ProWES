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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} release. Contact us at {{contact}}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("type", "major");

        Set<String> tags = new HashSet<>();
        tags.add("development");
        tags.add("major");

        String releaseId = Main.apiCreateRelease("New Major Release", "Details of the major release.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, this is a major release. Contact us at contact@example.com.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {{unknown}}, this is a {{type}} release. Contact us at {{contact}}.";
        Main.apiUpdateField(templateId, "text", templateWithUnknownPlaceholder);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello {{unknown}}, this is a major release. Contact us at contact@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} release. Contact us at {{contact}}.");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");
        customFields.put("type", "major");

        Set<String> tags = new HashSet<>();
        tags.add("development");
        tags.add("major");

        String releaseId = Main.apiCreateRelease("Initial Release", "Initial details.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated details.");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Invalid transitions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");
        assertNotNull(templateId2);

        // Create releases with tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("dev");
        tags1.add("beta");

        String releaseId1 = Main.apiCreateRelease("Release 1", "Details 1", "contact1@example.com", customFields1, templateId1, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("qa");
        tags2.add("beta");

        String releaseId2 = Main.apiCreateRelease("Release 2", "Details 2", "contact2@example.com", customFields2, templateId2, tags2);
        assertNotNull(releaseId2);

        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("dev")), false);
        assertTrue(resultsOr.contains(releaseId1));

        resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("qa")), false);
        assertTrue(resultsOr.contains(releaseId2));

        resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("beta")), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("dev", "beta")), true);
        assertTrue(resultsAnd.contains(releaseId1));

        resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("qa", "beta")), true);
        assertTrue(resultsAnd.contains(releaseId2));

        resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("dev", "qa")), true);
        assertTrue(resultsAnd.isEmpty());
    }
}