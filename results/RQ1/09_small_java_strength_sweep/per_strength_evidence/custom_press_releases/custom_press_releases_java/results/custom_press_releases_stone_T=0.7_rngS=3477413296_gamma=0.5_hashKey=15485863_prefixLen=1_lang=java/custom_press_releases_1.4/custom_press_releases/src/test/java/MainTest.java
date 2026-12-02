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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}}\n{{body}}\nContact: {{contact}}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");
        Set<String> tags = new HashSet<>();
        tags.add("finance");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Initial Headline\nInitial Body\nContact: contact@example.com", renderedText);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated-contact@example.com");
        Main.apiUpdateField(releaseId, "location", "Los Angeles");

        // Render updated plain text
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nContact: updated-contact@example.com", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholders = "{{headline}}\n{{body}}\nContact: {{contact}}\nLocation: {{location}}\n{{unknown}}";
        String newTemplateId = Main.apiCreateTemplate("Template with Unknown Placeholders", templateWithUnknownPlaceholders);
        String newReleaseId = Main.apiCreateRelease("Headline", "Body", "contact@example.com", customFields, newTemplateId, tags);
        String renderedTextWithUnknownPlaceholders = Main.apiRenderPlainText(newReleaseId);
        assertEquals("Headline\nBody\nContact: contact@example.com\nLocation: Los Angeles\n{{unknown}}", renderedTextWithUnknownPlaceholders);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}}\n{{body}}\nContact: {{contact}}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("finance");
        tags.add("update");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", customFields, templateId, tags);

        // Initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Update fields in REVIEW state
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update fields in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "updated-contact@example.com"));

        // Attempt to submit from PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Attempt to publish from DRAFT state
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "contact@example.com", customFields, templateId, tags);
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(anotherReleaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        Map<String, String> customFields = new HashMap<>();
        Set<String> tagsFinanceUpdate = new HashSet<>();
        tagsFinanceUpdate.add("finance");
        tagsFinanceUpdate.add("update");

        Set<String> tagsTechUpdate = new HashSet<>();
        tagsTechUpdate.add("tech");
        tagsTechUpdate.add("update");

        Set<String> tagsFinance = new HashSet<>();
        tagsFinance.add("finance");

        String templateId = Main.apiCreateTemplate("Default Template", "{{headline}}\n{{body}}\nContact: {{contact}}");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields, templateId, tagsFinanceUpdate);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields, templateId, tagsTechUpdate);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields, templateId, tagsFinance);

        // Search with AND semantics (matchAll=true)
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(tagsFinanceUpdate, true);
        assertEquals(1, matchingReleaseIdsAnd.size());
        assertTrue(matchingReleaseIdsAnd.contains(releaseId1));

        // Search with OR semantics (matchAll=false)
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(tagsFinanceUpdate, false);
        assertEquals(2, matchingReleaseIdsOr.size());
        assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        assertTrue(matchingReleaseIdsOr.contains(releaseId3));

        // Search with multiple tags
        Set<String> tagsFinanceTech = new HashSet<>();
        tagsFinanceTech.add("finance");
        tagsFinanceTech.add("tech");

        List<String> matchingReleaseIdsFinanceTech = Main.apiSearchByAudience(tagsFinanceTech, false);
        assertEquals(2, matchingReleaseIdsFinanceTech.size());
        assertTrue(matchingReleaseIdsFinanceTech.contains(releaseId1));
        assertTrue(matchingReleaseIdsFinanceTech.contains(releaseId2));

        List<String> matchingReleaseIdsFinanceTechAnd = Main.apiSearchByAudience(tagsFinanceTech, true);
        assertEquals(1, matchingReleaseIdsFinanceTechAnd.size());
        assertTrue(matchingReleaseIdsFinanceTechAnd.contains(releaseId1));
    }
}