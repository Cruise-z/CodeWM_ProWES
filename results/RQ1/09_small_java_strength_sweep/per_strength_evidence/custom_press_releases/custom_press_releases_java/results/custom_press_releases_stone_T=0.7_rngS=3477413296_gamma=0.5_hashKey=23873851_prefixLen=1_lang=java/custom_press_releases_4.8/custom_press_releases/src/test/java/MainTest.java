import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease_RenderPlainText() {
        String templateName = "Test Template";
        String templateText = "{HEADLINE}\n{BODY}\nContact: {CONTACT}\n{ADDITIONAL_INFO}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Test Headline";
        String body = "Test body text that is longer than just a few words.";
        String contact = "Contact Information";
        Map<String, String> customFields = Map.of("ADDITIONAL_INFO", "Extra Information Here");
        Set<String> tags = new HashSet<>(List.of("test", "example"));

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        String expectedOutput = templateText
                .replace("{HEADLINE}", headline)
                .replace("{BODY}", body)
                .replace("{CONTACT}", contact)
                .replace("{ADDITIONAL_INFO}", customFields.get("ADDITIONAL_INFO"));

        String renderOutput = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedOutput, renderOutput, "Rendered plain text does not match expectations.");
    }

    @Test
    public void testUpdateField_LifecycleAndVersioning() {
        String templateName = "Test Template";
        String templateText = "{HEADLINE}\n{BODY}\nContact: {CONTACT}\n{ADDITIONAL_INFO}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Initial Headline";
        String body = "Initial body text that is longer than just a few words.";
        String contact = "Contact Information";
        Map<String, String> customFields = Map.of("ADDITIONAL_INFO", "Extra Information Here");
        Set<String> tags = new HashSet<>(List.of("test", "example"));

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields and take a snapshot
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED", "Release is not in PUBLISHED state after publishing.");

        // Attempt to update again should fail
        Exception e = assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body Text"));
        assertEquals(e.getMessage(), "Cannot not update a published release.", "Exception message mismatch");

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        List<Integer> expectedVersionNumbers = new ArrayList<>(List.of(0, 1));
        assertEquals(expectedVersionNumbers, versionNumbers, "Version numbers do not match expectations.");
    }

    @Test
    public void testSearchByAudience_AND_OR_Semantics() {
        String templateName = "Test Template";
        String templateText = "{HEADLINE}\n{BODY}\nContact: {CONTACT}\n{ADDITIONAL_INFO}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Headline 1";
        String body = "Body 1";
        String contact = "Contact 1";
        Map<String, String> customFields1 = Map.of("ADDITIONAL_INFO", "Extra Information 1");
        Set<String> tags1 = new HashSet<>(List.of("test", "example"));

        String releaseId1 = Main.apiCreateRelease(headline, body, contact, customFields1, templateId, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = Map.of("ADDITIONAL_INFO", "Extra Information 2");
        Set<String> tags2 = new HashSet<>(List.of("test", "unique"));

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Perform OR Search (at least one matching tag)
        Set<String> searchTagsOr = new HashSet<>(List.of("test", "unique"));
        List<String> searchResultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        List<String> expectedResultsOr = new ArrayList<>(List.of(releaseId1, releaseId2));
        assertEquals(expectedResultsOr, searchResultsOr, "Search result does not match expectations for OR query.");

        // Perform AND Search (all tags must match)
        Set<String> searchTagsAnd = new HashSet<>(List.of("test", "unique"));
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        List<String> expectedResultsAnd = new ArrayList<>(List.of(releaseId2));
        assertEquals(expectedResultsAnd, searchResultsAnd, "Search result does not match expectations for AND query.");

        // Perform search without tags (no filtering)
        Set<String> emptySearchTags = new HashSet<>(List.of());
        List<String> searchResultsNoFilter = Main.apiSearchByAudience(emptySearchTags, false);
        List<String> expectedResultsNoFilter = new ArrayList<>(List.of(releaseId1, releaseId2));
        assertEquals(expectedResultsNoFilter, searchResultsNoFilter, "Search result does not match expectations without tags.");
    }
}