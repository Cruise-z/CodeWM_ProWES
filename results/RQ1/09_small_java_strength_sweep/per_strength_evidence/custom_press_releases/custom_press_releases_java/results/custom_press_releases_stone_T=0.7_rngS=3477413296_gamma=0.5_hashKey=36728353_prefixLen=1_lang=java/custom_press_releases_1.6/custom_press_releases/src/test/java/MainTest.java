import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateAndReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Launch");

        String releaseId = Main.apiCreateRelease("Product Launch", "We are excited to announce the launch of our new product!", "contact@example.com", customFields, templateId, tags);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Product Launch\nBody: We are excited to announce the launch of our new product!\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", new HashMap<>(), templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Transition states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure further updates are rejected
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("Tech");
        tags1.add("Launch");

        Set<String> tags2 = new HashSet<>();
        tags2.add("Tech");

        Set<String> tags3 = new HashSet<>();
        tags3.add("Finance");

        String releaseId1 = Main.apiCreateRelease("Tech Product Launch", "Launch of tech product.", "tech@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Tech Product Update", "Update on tech product.", "tech@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Finance Report", "Financial report for Q1.", "finance@example.com", new HashMap<>(), templateId, tags3);

        // OR Search
        List<String> orSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("Tech")), false);
        assertTrue(orSearchResults.contains(releaseId1));
        assertTrue(orSearchResults.contains(releaseId2));
        assertTrue(!orSearchResults.contains(releaseId3));

        // AND Search
        List<String> andSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("Tech", "Launch")), true);
        assertTrue(andSearchResults.contains(releaseId1));
        assertTrue(!andSearchResults.contains(releaseId2));
        assertTrue(!andSearchResults.contains(releaseId3));
    }

    @Test
    public void testValidationRules() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        // Valid creation
        Set<String> tags = new HashSet<>();
        tags.add("Tech");

        Main.apiCreateRelease("Valid Headline", "Valid Body", "valid@example.com", new HashMap<>(), templateId, tags);

        // Invalid creation due to empty headline
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Valid Body", "valid@example.com", new HashMap<>(), templateId, tags));

        // Invalid creation due to empty body
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "", "valid@example.com", new HashMap<>(), templateId, tags));

        // Invalid creation due to empty contact
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Valid Headline", "Valid Body", "", new HashMap<>(), templateId, tags));
    }
}