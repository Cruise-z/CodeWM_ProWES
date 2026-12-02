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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialField", "Special Value");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, this is Test Body. Contact us at test@example.com.", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Try to publish again
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");
        tags3.add("tag4");
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields3, templateId, tags3);

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag3")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag3")), true);
        assertTrue(andResults.isEmpty());

        // Search with AND semantics matching
        andResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag2", "tag3")), true);
        assertTrue(andResults.contains(releaseId2));
        assertFalse(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId3));
    }

    @Test
    public void testValidation() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is ${body}. Contact us at ${contact}.");
        assertNotNull(templateId);

        // Invalid fields
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Valid Body", "valid@example.com", new HashMap<>(), templateId, new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "", "valid@example.com", new HashMap<>(), templateId, new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid Body", "", new HashMap<>(), templateId, new HashSet<>()));

        // Valid fields
        String releaseId = Main.apiCreateRelease("Valid Headline", "Valid Body", "valid@example.com", new HashMap<>(), templateId, new HashSet<>());
        assertNotNull(releaseId);
    }
}