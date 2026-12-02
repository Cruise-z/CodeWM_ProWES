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
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        assertEquals("template-1", templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Important Announcement");
        customFields.put("body", "Details of the announcement.");
        customFields.put("contact", "info@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("announcement");
        tags.add("company");

        String releaseId = Main.apiCreateRelease(
                "Important Announcement",
                "Details of the announcement.",
                "info@example.com",
                customFields,
                templateId,
                tags
        );
        assertEquals("release-1", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Important Announcement, Body: Details of the announcement., Contact: info@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "First Draft");
        customFields.put("body", "First version content.");
        customFields.put("contact", "info@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("draft");
        tags.add("initial");

        String releaseId = Main.apiCreateRelease(
                "First Draft",
                "First version content.",
                "info@example.com",
                customFields,
                templateId,
                tags
        );

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Second Draft");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Attempt to update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Error"));

        // Attempt to publish without review
        String releaseId2 = Main.apiCreateRelease(
                "Second Draft",
                "Second version content.",
                "info@example.com",
                customFields,
                templateId,
                tags
        );
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId2));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");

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
        customFields.put("headline", "First Draft");
        customFields.put("body", "First version content.");
        customFields.put("contact", "info@example.com");

        String releaseId1 = Main.apiCreateRelease(
                "First Draft",
                "First version content.",
                "info@example.com",
                customFields,
                templateId,
                tags1
        );

        customFields.put("headline", "Second Draft");
        customFields.put("body", "Second version content.");

        String releaseId2 = Main.apiCreateRelease(
                "Second Draft",
                "Second version content.",
                "info@example.com",
                customFields,
                templateId,
                tags2
        );

        customFields.put("headline", "Third Draft");
        customFields.put("body", "Third version content.");

        String releaseId3 = Main.apiCreateRelease(
                "Third Draft",
                "Third version content.",
                "info@example.com",
                customFields,
                templateId,
                tags3
        );

        // Search for tags with AND semantics
        Set<String> andSearchTags = new HashSet<>();
        andSearchTags.add("tagA");
        andSearchTags.add("tagB");
        List<String> andResult = Main.apiSearchByAudience(andSearchTags, true);
        assertTrue(andResult.contains(releaseId1));
        assertEquals(1, andResult.size());

        // Search for tags with OR semantics
        Set<String> orSearchTags = new HashSet<>();
        orSearchTags.add("tagB");
        orSearchTags.add("tagC");
        List<String> orResult = Main.apiSearchByAudience(orSearchTags, false);
        assertTrue(orResult.contains(releaseId1));
        assertTrue(orResult.contains(releaseId2));
        assertEquals(2, orResult.size());
    }
}