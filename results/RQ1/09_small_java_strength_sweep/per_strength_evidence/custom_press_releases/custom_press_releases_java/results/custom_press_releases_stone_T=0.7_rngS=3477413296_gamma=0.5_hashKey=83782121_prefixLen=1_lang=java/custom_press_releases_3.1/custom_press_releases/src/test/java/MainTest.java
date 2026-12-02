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
        String templateId = Main.apiCreateTemplate("Annual Report", "Dear {{audience}}, {{body}} Contact us at {{contact}}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("audience", "Investors");

        String releaseId = Main.apiCreateRelease(
                "Earnings Report Released",
                "We reported earnings for Q4.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("Finance", "Investor Relations")
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Dear Investors, We reported earnings for Q4. Contact us at contact@example.com.", renderedText);
    }

    @Test
    public void testUpdateFieldsWithVersioning() {
        String templateId = Main.apiCreateTemplate("Quarterly Update", "This quarter, {{body}}. Contact us at {{contact}}.");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("audience", "Employees");

        String releaseId = Main.apiCreateRelease(
                "Q3 Highlights",
                "Revenue up by 10%",
                "hr@example.com",
                customFields,
                templateId,
                Set.of("Human Resources", "Financials")
        );

        Main.apiUpdateField(releaseId, "body", "Revenue up by 12%");
        Main.apiUpdateField(releaseId, "contact", "investor-relations@example.com");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This quarter, Revenue up by 12%. Contact us at investor-relations@example.com.", renderedText);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated body"));
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated body"));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("News Announcement", "Important announcement: {{body}}.");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("audience", "Public");

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("audience", "Internal Team");

        String releaseId1 = Main.apiCreateRelease(
                "New Feature Launch",
                "Exciting new feature coming!",
                "product-team@example.com",
                customFields1,
                templateId,
                Set.of("Product", "Announcements")
        );

        String releaseId2 = Main.apiCreateRelease(
                "Team Meeting Notes",
                "Notes from last week's team meeting.",
                "hr@example.com",
                customFields2,
                templateId,
                Set.of("Human Resources", "Internal")
        );

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("Product", "Internal"), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("Product", "Internal"), true);
        assertTrue(resultsAnd.isEmpty());
    }
}