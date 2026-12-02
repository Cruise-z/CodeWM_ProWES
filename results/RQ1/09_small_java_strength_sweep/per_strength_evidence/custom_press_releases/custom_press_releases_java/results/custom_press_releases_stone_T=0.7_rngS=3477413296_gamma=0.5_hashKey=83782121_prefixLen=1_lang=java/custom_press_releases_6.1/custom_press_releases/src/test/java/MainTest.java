import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

public class MainTest {

    @BeforeAll
    static void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template 1", "This is a ${headline} with ${contact} regarding the ${body}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");
        Set<String> tags = Set.of("Tag1", "Tag2");

        String releaseId = Main.apiCreateRelease(
                "Important Headline", "Detailed Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("Tag1"), false).contains(releaseId));
        assertTrue(Main.apiSearchByAudience(Set.of("Tag1"), true).isEmpty());
        assertTrue(Main.apiSearchByAudience(Set.of("Tag1", "Tag3"), false).isEmpty());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a Important Headline with contact@example.com regarding the Detailed Body.", renderedText);
    }

    @Test
    void testUpdateFieldsWithVersioning() {
        String templateId = Main.apiCreateTemplate("Template 1", "This is a ${headline} with ${contact} regarding the ${customField1} on ${customField2} the ${customField3} event ${customField4} with the ${customField5} body.");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "InitialValue1");
        Set<String> tags = Set.of("Tag1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline", "Initial Body", "initial_contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "customField1", "UpdatedValue1");
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId)); // Can't resubmit from REVIEW state

        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId)); // Can't republish

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline")); // Can't update in PUBLISHED

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a Updated Headline with initial_contact@example.com regarding the InitialValue1 on ${customField2} the ${customField3} event ${customField4} with the Initial Body.", renderedText);
    }

    @Test
    void testTagSearchFunctionality() {
        String templateId = Main.apiCreateTemplate("Template 1", "This is a ${headline} with ${contact} regarding the ${customField1} on ${customField2} the ${customField3} event ${customField4} with the ${customField5} body.");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = Set.of("Tag1", "Tag3");

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = Set.of("Tag1");

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = Set.of("Tag1");

        String releaseId1 = Main.apiCreateRelease(
                "Initial Headline", "Initial Body", "initial_contact@example.com", customFields1, templateId, tags1);
        
        String releaseId2 = Main.apiCreateRelease(
                "Second Headline", "Second Body", "second_contact@example.com", customFields2, templateId, tags2);

        String releaseId3 = Main.apiCreateRelease(
                "Third Headline", "Third Body", "third_contact@example.com", customFields3, templateId, tags3);


        assertEquals(2, Main.apiSearchByAudience(Set.of("Tag1"), false).size()); // releaseId2 and releaseId3
        assertEquals(1, Main.apiSearchByAudience(Set.of("Tag1"), true).size()); // releaseId2 and releaseId3
        assertEquals(1, Main.apiSearchByAudience(Set.of("Tag1", "Tag3"), true).size()); // releaseId1
        assertEquals(2, Main.apiSearchByAudience(Set.of("Tag1"), false).size()); // releaseId2 and releaseId3
        assertEquals(1, Main.apiSearchByAudience(Set.of("Tag3", "Tag1"), true).size()); // releaseId1
    }
}