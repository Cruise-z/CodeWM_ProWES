import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template_0", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);
        assertEquals("release_0", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: Initial Contact", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create release
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", null, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Validate versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Transition states
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Release 1", "Body 1", "Contact 1", null, templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Release 2", "Body 2", "Contact 2", null, templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Release 3", "Body 3", "Contact 3", null, templateId, tags3);

        // Search for releases with AND condition
        List<String> andResults = Main.apiSearchByAudience(tags1, true);
        assertTrue(andResults.contains(releaseId1));
        assertEquals(1, andResults.size());

        // Search for releases with OR condition
        Set<String> orTags = new HashSet<>();
        orTags.add("tag2");
        orTags.add("tag4");

        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));
        assertEquals(3, orResults.size());
    }

    @Test
    public void testValidation() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Validate correct creation
        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease("Valid Headline", "Valid Body", "Valid Contact", null, templateId, tags);
        assertEquals("release_0", releaseId);

        // Validate incorrect creation
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Valid Body", "Valid Contact", null, templateId, tags));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "", "Valid Contact", null, templateId, tags));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid Body", "", null, templateId, tags));

        // Validate incorrect update
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", ""));
    }
}