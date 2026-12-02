import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.main(new String[]{});
    }

    @Test
    public void testCreateTemplateAndRelease_RenderPlainText() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{{headline}} - {{body}} - Contact: {{contact}} - Extra: {{customField}}";
        
        String headline = "Important Announcement";
        String body = "This is a body of an announcement";
        String contact = "contact@example.com";
        
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Extra Information");

        Set<String> tags = new HashSet<>(List.of("test", "announcement"));
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Act
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        String plainText = Main.apiRenderPlainText(releaseId);

        // Assert
        String expectedText = "Important Announcement - This is a body of an announcement - Contact: contact@example.com - Extra: Extra Information";
        assertEquals(expectedText, plainText);

        // Verify state
        String state = Main.apiGetState(releaseId);
        assertEquals(State.DRAFT.name(), state);
    }

    @Test
    public void testUpdateField_LifecycleTransition_RejectInvalidTransition() {
        // Arrange
        String templateName = "Test Update";
        String templateText = "{{headline}} - {{body}} - Contact: {{contact}} - Version: {{customField}}";

        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "contact@initial.com";

        Map<String, String> initialCustomFields = new HashMap<>();
        initialCustomFields.put("customField", "Version 0");

        Set<String> initialTags = new HashSet<>(List.of("update"));
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String releaseId = Main.apiCreateRelease(headline, body, contact, initialCustomFields, templateId, initialTags);

        // Update fields
        Main.apiUpdateField(releaseId, "customField", "Version 1");
        
        // Verify version
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        List<Integer> expectedVersionNumbers = new ArrayList<>(List.of(1, 2));
        assertEquals(expectedVersionNumbers, versionNumbers);

        // Attempt to publish from draft directly
        Exception e = assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        String expectedMessage = "Cannot only publish from review state";
        assertEquals(expectedMessage, e.getMessage());

        // Valid transition
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state
        String state = Main.apiGetState(releaseId);
        assertEquals(State.PUBLISHED.name(), state);

        // Attempt to update after publishing
        Exception ePublished = assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "customField", "Version 2"));
        String expectedMessagePublished = "Cannot update a published release";
        assertEquals(expectedMessagePublished, ePublished.getMessage());

    }

    @Test
    public void testSearchByAudience_AND_OR_Semantics() {
        // Arrange
        String templateName = "Test Search";
        String templateText = "{{headline}} - {{body}} - Contact: {{contact}} - Tag1: {{tag1}} - Tag2: {{tag2}";

        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "contact1@example.com";

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "contact2@example.com";

        String headline3 = "Headline 3";
        String body3 = "Body 3";
        String contact3 = "contact3@example.com";

        Map<String, String> emptyCustomField = new HashMap<>();

        Set<String> initialTags1 = new HashSet<>(List.of("test1", "common"));
        Set<String> initialTags2 = new HashSet<>(List.of("test2", "common"));
        Set<String> initialTags3 = new HashSet<>(List.of("test3"));

        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, emptyCustomField, templateId, initialTags1);
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, emptyCustomField, templateId, initialTags2);
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, emptyCustomField, templateId, initialTags3);

        // Act and assert for AND
        List<String> resultAnd = Main.apiSearchByAudience(new HashSet<>(List.of("test1", "common")), true);

        // Verify result for AND
        List<String> expectedAndResult = new ArrayList<>(List.of(releaseId1));
        assertEquals(expectedAndResult, resultAnd);

        // Act and assert for OR
        List<String> resultOr = Main.apiSearchByAudience(new HashSet<>(List.of("test1", "common")), false);

        // Verify result for OR
        List<String> expectedOrResult = new ArrayList<>(List.of(releaseId1, releaseId2));
        assertEquals(expectedOrResult, resultOr);

        // Additional check for non-existing tag
        List<String> resultNone = Main.apiSearchByAudience(new HashSet<>(List.of("nonexistent")), false);
        List<String> expectedNoneResult = new ArrayList<>();
        assertEquals(expectedNoneResult, resultNone);
    }
}