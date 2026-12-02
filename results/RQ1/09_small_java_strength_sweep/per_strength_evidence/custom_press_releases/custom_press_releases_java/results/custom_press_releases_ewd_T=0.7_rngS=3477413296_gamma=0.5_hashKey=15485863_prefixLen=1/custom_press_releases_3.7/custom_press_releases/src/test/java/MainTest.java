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
        String templateId = Main.apiCreateTemplate("SampleTemplate", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertEquals("template-1", templateId);

        // Create release
        Set<String> tags = new HashSet<>();
        tags.add("finance");
        tags.add("company");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Earnings Report Released");
        customFields.put("body", "We have released the earnings report for Q4 2021.");
        customFields.put("contact", "info@example.com");

        String releaseId = Main.apiCreateRelease(
                customFields.get("headline"),
                customFields.get("body"),
                customFields.get("contact"),
                customFields,
                templateId,
                tags
        );
        assertEquals("release-1", releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Earnings Report Released\nBody: We have released the earnings report for Q4 2021.\nContact: info@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("SampleTemplate", "${headline}\n${body}\nContact us at: ${contact}");
        assertEquals("template-1", templateId);

        // Create release
        Set<String> tags = new HashSet<>();
        tags.add("finance");
        tags.add("company");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Earnings Call Scheduled");
        customFields.put("body", "Join us for an important earnings call.");
        customFields.put("contact", "investorrelations@example.com");

        String releaseId = Main.apiCreateRelease(
                customFields.get("headline"),
                customFields.get("body"),
                customFields.get("contact"),
                customFields,
                templateId,
                tags
        );
        assertEquals("release-1", releaseId);

        // Update headline and body
        Main.apiUpdateField(releaseId, "headline", "Earnings Call Postponed");
        Main.apiUpdateField(releaseId, "body", "Unfortunately, the earnings call has been postponed.");

        // Validate versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Attempt to update after submitting
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Earnings Call Rescheduled"));

        // Publish and validate state
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Earnings Call Moved"));
    }

    @Test
    public void testAudienceTagSearchSemantic() {
        // Create template
        String templateId1 = Main.apiCreateTemplate("SampleTemplate1", "${headline}\n${body}\nContact us at: ${contact}");
        assertEquals("template-1", templateId1);

        Set<String> tags1 = new HashSet<>();
        tags1.add("finance");
        tags1.add("company");
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("headline", "Earnings Call Scheduled");
        customFields1.put("body", "Join us for an important earnings call.");
        customFields1.put("contact", "investorrelations@example.com");

        String releaseId1 = Main.apiCreateRelease(
                customFields1.get("headline"),
                customFields1.get("body"),
                customFields1.get("contact"),
                customFields1,
                templateId1,
                tags1
        );
        assertEquals("release-1", releaseId1);

        // Create another template
        String templateId2 = Main.apiCreateTemplate("SampleTemplate2", "${headline}\n${body}\nContact us at: ${contact}");
        assertEquals("template-2", templateId2);

        Set<String> tags2 = new HashSet<>();
        tags2.add("finance");
        tags2.add("healthcare");
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("headline", "Quarterly Results Announced");
        customFields2.put("body", "We have announced our quarterly results.");
        customFields2.put("contact", "results@example.com");

        String releaseId2 = Main.apiCreateRelease(
                customFields2.get("headline"),
                customFields2.get("body"),
                customFields2.get("contact"),
                customFields2,
                templateId2,
                tags2
        );
        assertEquals("release-2", releaseId2);

        // Search for releases with either finance or company tags
        List<String> releasesWithFinanceOrCompany = Main.apiSearchByAudience(tags1, false);
        assertTrue(releasesWithFinanceOrCompany.containsAll(List.of("release-1")));

        // Search for releases with both finance and company tags
        List<String> releasesWithFinanceAndCompany = Main.apiSearchByAudience(tags1, true);
        assertTrue(releasesWithFinanceAndCompany.containsAll(List.of("release-1")));

        // Search for releases with finance or healthcare tags
        Set<String> tagsFinanceOrHealthcare = new HashSet<>();
        tagsFinanceOrHealthcare.add("finance");
        tagsFinanceOrHealthcare.add("healthcare");

        List<String> releasesWithFinanceOrHealthcare = Main.apiSearchByAudience(tagsFinanceOrHealthcare, false);
        assertTrue(releasesWithFinanceOrHealthcare.containsAll(List.of("release-1", "release-2")));

        // Search for releases with both finance and healthcare tags
        List<String> releasesWithFinanceAndHealthcare = Main.apiSearchByAudience(tagsFinanceOrHealthcare, true);
        assertTrue(releasesWithFinanceAndHealthcare.isEmpty());
    }
}