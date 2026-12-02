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
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${headline}! This is a ${body} from ${contact}. Custom: ${customKey}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customKey", "customValue");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, new HashSet<>(Set.of("tag1", "tag2")));
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Test Headline! This is a Test Body from Test Contact. Custom: customValue", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${headline}! This is a ${body} from ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, new HashSet<>(Set.of("tag1")));
        assertNotNull(releaseId);

        // Initial version
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Check versioning after updates
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update after publish should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });

        // Attempt to submit a non-draft should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });

        // Attempt to publish a non-review should fail
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${headline}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, templateId, new HashSet<>(Set.of("tag1", "tag2")));
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, templateId, new HashSet<>(Set.of("tag2", "tag3")));
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields, templateId, new HashSet<>(Set.of("tag1", "tag3", "tag4")));
        assertNotNull(releaseId3);

        // OR Search (matchAll = false)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag4")), false);
        assertEquals(Set.of(releaseId1, releaseId3), new HashSet<>(matchingReleasesOr));

        // AND Search (matchAll = true)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), true);
        assertEquals(Set.of(releaseId3), new HashSet<>(matchingReleasesAnd));
    }
}