import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}\n{customField}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nTest Contact\nCustom Value", renderedText);

        // Unknown placeholders should remain unchanged
        String templateWithUnknownPlaceholder = "{unknown}\n{headline}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", new HashMap<>(), unknownTemplateId, new HashSet<>());
        String renderedWithUnknownPlaceholder = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("{unknown}\nTest Headline", renderedWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Ensure invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates and releases
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId, tags2);

        // Search with OR semantics (matchAll = false)
        List<String> orResults = Main.apiSearchByAudience(Set.of("audience1"), false);
        assertEquals(List.of(releaseId1), orResults);

        List<String> orResultsMultipleTags = Main.apiSearchByAudience(Set.of("audience2"), false);
        assertEquals(List.of(releaseId1, releaseId2), orResultsMultipleTags);

        // Search with AND semantics (matchAll = true)
        List<String> andResults = Main.apiSearchByAudience(Set.of("audience1", "audience2"), true);
        assertEquals(List.of(releaseId1), andResults);

        List<String> andResultsNoMatch = Main.apiSearchByAudience(Set.of("audience1", "audience3"), true);
        assertEquals(List.of(), andResultsNoMatch);
    }
}