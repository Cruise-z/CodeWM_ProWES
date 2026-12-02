
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Template Name", "{{headline}}\n{{body}}\n{{contact}}\n{{custom_field}}");
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");
        String releaseId = Main.apiCreateRelease(
            "Headline Example",
            "Body Example",
            "Contact Info",
            customFields,
            templateId,
            Set.of("audience1", "audience2")
        );
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());
    }

    @Test
    public void testUpdateFieldWithVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "{{headline}}\n{{body}}\n{{contact}}\n{{custom_field}}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");
        String releaseId = Main.apiCreateRelease(
            "Initial Headline",
            "Initial Body",
            "Initial Contact",
            customFields,
            templateId,
            Set.of("audience1")
        );

        // Update the headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");

        // Verify versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Verify updated content
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertTrue(renderedText.contains("Updated Headline"));
        assertTrue(renderedText.contains("Initial Body"));
        assertTrue(renderedText.contains("Initial Contact"));
        assertTrue(renderedText.contains("Custom Value"));
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "{{headline}}\n{{body}}\n{{contact}}\n{{custom_field}}");
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease(
            "Headline Example",
            "Body Example",
            "Contact Info",
            customFields,
            templateId,
            Set.of("audience1")
        );

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify that further updates are not allowed
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
    }

    @Test
    public void testTagSearch() {
        // Create some releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");
        String templateId3 = Main.apiCreateTemplate("Template 3", "Content 3");

        Main.apiCreateRelease(
            "Headline 1",
            "Body 1",
            "Contact 1",
            Map.of(),
            templateId1,
            Set.of("tagA", "tagB")
        );

        Main.apiCreateRelease(
            "Headline 2",
            "Body 2",
            "Contact 2",
            Map.of(),
            templateId2,
            Set.of("tagB", "tagC")
        );

        Main.apiCreateRelease(
            "Headline 3",
            "Body 3",
            "Contact 3",
            Map.of(),
            templateId3,
            Set.of("tagA", "tagC", "tagD")
        );

        // Search with OR semantics (matchAll=false)
        List<String> orResults = Main.apiSearchByAudience(Set.of("tagA", "tagC"), false);
        assertEquals(3, orResults.size());

        // Search with AND semantics (matchAll=true)
        List<String> andResults = Main.apiSearchByAudience(Set.of("tagA", "tagC"), true);
        assertEquals(1, andResults.size());

        // Verify results
        for (String releaseId : orResults) {
            Set<String> tags = Main.store.releases.get(releaseId).tags;
            assertTrue(tags.contains("tagA") || tags.contains("tagC"));
        }

        for (String releaseId : andResults) {
            Set<String> tags = Main.store.releases.get(releaseId).tags;
            assertTrue(tags.containsAll(Set.of("tagA", "tagC")));
        }
    }
}