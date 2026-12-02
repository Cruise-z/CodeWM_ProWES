import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-0", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("release-0", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Sample Headline\nBody: Sample Body\nContact: contact@example.com", renderedText);

        // Update field
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Sample Body\nContact: contact@example.com", renderedText);

        // Unknown placeholders are left unchanged
        customFields.put("unknownField", "unknownValue");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Sample Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-0", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);
        assertEquals("release-0", releaseId);

        // Initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(1));
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(2));

        // Submit
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Update after submit should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Publish again should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Update after publish should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "new_contact@example.com"));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-0", templateId);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tagA");
        tags3.add("tagD");

        Map<String, String> customFields = new HashMap<>();
        Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields, templateId, tags1);
        Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields, templateId, tags2);
        Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields, templateId, tags3);

        // Search for releases with OR semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tagB");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultsOr.size());
        assertTrue(resultsOr.contains("release-0"));
        assertTrue(resultsOr.contains("release-1"));

        // Search for releases with AND semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tagA");
        searchTagsAnd.add("tagB");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains("release-0"));
    }
}