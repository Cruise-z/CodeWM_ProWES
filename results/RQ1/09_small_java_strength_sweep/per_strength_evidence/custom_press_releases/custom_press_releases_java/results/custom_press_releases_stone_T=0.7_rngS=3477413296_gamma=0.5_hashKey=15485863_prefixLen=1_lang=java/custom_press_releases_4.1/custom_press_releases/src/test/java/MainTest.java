// src/test/java/MainTest.java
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
    public void setup() {
        // Initialize the store by resetting it
        Main.main(new String[]{});
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "San Francisco");
        Set<String> tags = new HashSet<>();
        tags.add("tech");

        String releaseId = Main.apiCreateRelease("Tech Update", "Latest tech trends discussed", "info@tech.com", customFields, templateId, tags);
        assertEquals("release-1", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Tech Update\nLatest tech trends discussed\nContact: info@tech.com", renderedText);

        // Unknown placeholders are left unchanged
        String customTemplateText = "${headline}\n${body}\nContact: ${contact}\nLocation: ${location}\nEvent: ${event}";
        String customTemplateId = Main.apiCreateTemplate("Custom Event Template", customTemplateText);
        assertEquals("template-2", customTemplateId);

        String customReleaseId = Main.apiCreateRelease("Tech Event", "Event details here", "events@tech.com", customFields, customTemplateId, tags);
        assertEquals("release-2", customReleaseId);

        String customRenderedText = Main.apiRenderPlainText(customReleaseId);
        assertEquals("Tech Event\nEvent details here\nContact: events@tech.com\nLocation: San Francisco\nEvent: ${event}", customRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("tech");

        String releaseId = Main.apiCreateRelease("Tech Update", "Latest tech trends discussed", "info@tech.com", customFields, templateId, tags);
        assertEquals("release-1", releaseId);

        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Tech Update 2");
        assertEquals("TECH UPDATE 2", Main.apiRenderPlainText(releaseId).split("\n")[0]);

        // Versioning check
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Update body
        Main.apiUpdateField(releaseId, "body", "Latest tech trends discussed again");
        assertEquals("LATEST TECH TRENDs DISCUSSED AGAIN", Main.apiRenderPlainText(releaseId).split("\n")[1]);

        // Versioning check
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Update contact
        Main.apiUpdateField(releaseId, "contact", "support@tech.com");
        assertEquals("CONTACT: SUPPORT@TECH.COM", Main.apiRenderPlainText(releaseId).split("\n")[2]);

        // Versioning check
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Attempt update after submit
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Tech Update 3"));

        // Publish and check state
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Tech Update 4"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Default Template", "${headline}\n${body}\nContact: ${contact}");
        assertEquals("template-1", templateId);

        // Create releases with various tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tech");
        tags2.add("finance");

        Set<String> tags3 = new HashSet<>();
        tags3.add("finance");
        tags3.add("healthcare");

        Set<String> tags4 = new HashSet<>();
        tags4.add("sports");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "San Francisco");

        String releaseId1 = Main.apiCreateRelease("Tech Update", "Latest tech trends discussed", "info@tech.com", customFields, templateId, tags1);
        assertEquals("release-1", releaseId1);

        String releaseId2 = Main.apiCreateRelease("Tech Finance News", "Tech finance update", "info@tech.com", customFields, templateId, tags2);
        assertEquals("release-2", releaseId2);

        String releaseId3 = Main.apiCreateRelease("Healthcare Finance News", "Finance in healthcare", "info@healthcare.com", customFields, templateId, tags3);
        assertEquals("release-3", releaseId3);

        String releaseId4 = Main.apiCreateRelease("Sports News", "Sports update", "info@sports.com", customFields, templateId, tags4);
        assertEquals("release-4", releaseId4);

        // Search for tech or finance
        List<String> matchingReleaseIdsOR = Main.apiSearchByAudience(Set.of("tech", "finance"), false);
        assertTrue(matchingReleaseIdsOR.containsAll(List.of("release-1", "release-2", "release-3")));

        // Search for tech and finance
        List<String> matchingReleaseIdsAND = Main.apiSearchByAudience(Set.of("tech", "finance"), true);
        assertTrue(matchingReleaseIdsAND.containsAll(List.of("release-2")));

        // Search for tech and sports (no match)
        List<String> matchingReleaseIdsNoMatch = Main.apiSearchByAudience(Set.of("tech", "sports"), true);
        assertTrue(matchingReleaseIdsNoMatch.isEmpty());

        // Search for tech or healthcare
        List<String> matchingReleaseIdsTechOrHealthcare = Main.apiSearchByAudience(Set.of("tech", "healthcare"), false);
        assertTrue(matchingReleaseIdsTechOrHealthcare.containsAll(List.of("release-1", "release-3")));
    }
}