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
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial snapshot + 2 updates

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates possible
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Press Release Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("Tech");
        tags1.add("Launch");

        Set<String> tags2 = new HashSet<>();
        tags2.add("Tech");

        Set<String> tags3 = new HashSet<>();
        tags3.add("Launch");

        String releaseId1 = Main.apiCreateRelease("Tech Launch", "Tech Launch Description", "techlaunch@example.com", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Tech News", "Tech News Description", "technews@example.com", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Launch Event", "Launch Event Description", "launchevent@example.com", new HashMap<>(), templateId, tags3);

        // AND search
        List<String> andResults = Main.apiSearchByAudience(tags1, true);
        assertTrue(andResults.containsAll(List.of(releaseId1)));

        // OR search
        List<String> orResults = Main.apiSearchByAudience(tags2, false);
        assertTrue(orResults.containsAll(List.of(releaseId1, releaseId2)));

        orResults = Main.apiSearchByAudience(tags3, false);
        assertTrue(orResults.containsAll(List.of(releaseId1, releaseId3)));
    }
}