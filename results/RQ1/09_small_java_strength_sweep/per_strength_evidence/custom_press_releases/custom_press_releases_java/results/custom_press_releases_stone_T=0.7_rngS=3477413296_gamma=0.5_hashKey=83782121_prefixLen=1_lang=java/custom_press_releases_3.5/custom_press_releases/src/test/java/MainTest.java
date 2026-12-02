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
        String templateId = Main.apiCreateTemplate("Annual Report", "Dear ${AUDIENCE},\n${HEADLINE}\n${BODY}\nContact: ${CONTACT}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("AUDIENCE", "Investors");

        String releaseId = Main.apiCreateRelease(
                "Fiscal Year 2023 Report Released",
                "We are excited to announce the publication of our annual report for fiscal year 2023.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("investors", "finance")
        );
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Dear Investors,\nFiscal Year 2023 Report Released\nWe are excited to announce the publication of our annual report for fiscal year 2023.\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testUpdateFieldLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Quarterly Update", "Dear ${AUDIENCE},\n${HEADLINE}\n${BODY}\nContact: ${CONTACT}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("AUDIENCE", "Clients");

        String releaseId = Main.apiCreateRelease(
                "Q4 2023 Update",
                "Here are the highlights from Q4 2023.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("clients", "q4")
        );
        assertNotNull(releaseId);

        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated Q4 2023 Report");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Event Invitation", "Dear ${AUDIENCE},\n${HEADLINE}\n${BODY}\nContact: ${CONTACT}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("AUDIENCE", "Friends");
        String releaseId1 = Main.apiCreateRelease(
                "Friend Gathering Invitation",
                "Join us for a fun gathering with friends!",
                "contact@example.com",
                customFields1,
                templateId,
                Set.of("friends", "event")
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("AUDIENCE", "Colleagues");
        String releaseId2 = Main.apiCreateRelease(
                "Workshop Invitation",
                "Come join us for an insightful workshop session.",
                "contact@example.com",
                customFields2,
                templateId,
                Set.of("colleagues", "event", "training")
        );
        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("AUDIENCE", "Clients");
        String releaseId3 = Main.apiCreateRelease(
                "Business Seminar Invitation",
                "Discover new business opportunities with us!",
                "contact@example.com",
                customFields3,
                templateId,
                Set.of("clients", "event", "seminar")
        );
        assertNotNull(releaseId3);

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("event", "training"), true);
        assertEquals(1, resultsAnd.size());
        assertTrue(resultsAnd.contains(releaseId2));

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("event", "clients"), false);
        assertEquals(3, resultsOr.size());
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
        assertTrue(resultsOr.contains(releaseId3));

    }
}