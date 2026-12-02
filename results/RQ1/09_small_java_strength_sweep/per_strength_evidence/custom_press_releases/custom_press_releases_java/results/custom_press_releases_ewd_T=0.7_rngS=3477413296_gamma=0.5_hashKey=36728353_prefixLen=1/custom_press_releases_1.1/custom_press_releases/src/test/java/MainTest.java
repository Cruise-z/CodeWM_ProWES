import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
        String templateId = Main.apiCreateTemplate("Annual Report", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("year", "2023");

        String releaseId = Main.apiCreateRelease("Annual Report 2023", "Here is the annual report for 2023.", "contact@example.com", customFields, templateId, Set.of("finance", "2023"));
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Annual Report 2023\nBody: Here is the annual report for 2023.\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Annual Report", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("year", "2023");

        String releaseId = Main.apiCreateRelease("Annual Report 2023", "Here is the annual report for 2023.", "contact@example.com", customFields, templateId, Set.of("finance", "2023"));
        assertNotNull(releaseId);

        // Initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline 2023");
        Main.apiUpdateField(releaseId, "body", "Updated body for 2023.");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Cannot update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another update"));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Annual Report", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("year", "2023");

        String releaseId1 = Main.apiCreateRelease("Annual Report 2023", "Here is the annual report for 2023.", "contact@example.com", customFields1, templateId, Set.of("finance", "2023"));
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("year", "2022");

        String releaseId2 = Main.apiCreateRelease("Annual Report 2022", "Here is the annual report for 2022.", "contact@example.com", customFields2, templateId, Set.of("marketing", "2022"));
        assertNotNull(releaseId2);

        // Search with AND semantics
        List<String> andResults = Main.apiSearchByAudience(Set.of("finance", "2023"), true);
        assertEquals(1, andResults.size());
        assertTrue(andResults.contains(releaseId1));

        // Search with OR semantics
        List<String> orResults = Main.apiSearchByAudience(Set.of("2022"), false);
        assertEquals(2, orResults.size());
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));

        // Search with no matches
        List<String> noMatchResults = Main.apiSearchByAudience(Set.of("nonexistent"), true);
        assertTrue(noMatchResults.isEmpty());
    }
}