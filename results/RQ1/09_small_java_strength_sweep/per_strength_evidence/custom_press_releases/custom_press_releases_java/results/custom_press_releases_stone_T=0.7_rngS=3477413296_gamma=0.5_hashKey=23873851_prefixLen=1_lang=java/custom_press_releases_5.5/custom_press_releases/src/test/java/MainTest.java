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
        String templateText = "{headline} - {body} - {contact} - {extraField}";
        
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        Map<String, String> customFields = Map.of("extraField", "Extra Value");
        Set<String> audienceTags = new HashSet<>(List.of("test_tag"));

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                audienceTags
        );

        String expectedOutput = "Test Headline - Test Body - Test Contact - Extra Value";
        String renderOutput = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedOutput, renderOutput, "Rendered plain text does not match expectation");
    }

    @Test
    public void testUpdateField_LifecycleTransition_VersionHistory() {
        String templateName = "Test Update";
        String templateText = "{headline} - {body} - {contact}";

        String templateId = Main.apiCreateTemplate(templateName, templateText);

        Map<String, String> initialCustomFields = new HashSet<>(Map.of("initialCustomField", "Initial Value"));
        Set<String> audienceTags = new HashSet<>(List.of("update_test"));

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                new HashMap<>(initialCustomFields),
                templateId,
                audienceTags
        );

        // Verify version 1
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        List<Integer> expectedVersionNumbers = new ArrayList<>(List.of(1));
        assertEquals(expectedVersionNumbers, versionNumbers, "Version numbers do not match expectation for version 1");

        // Update fields
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "extraField2", "Extra Value 2"); // Custom fields can be added

        // Verify version 2
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        expectedVersionNumbers = new ArrayList<>(List.of(1, 2));
        assertEquals(expectedVersionNumbers, versionNumbers, "Version numbers do not match expectation for version 2");

        // Attempt to publish from draft
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId), "Publishing directly from draft is expected to throw an exception");

        // Submit release
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals(State.REVIEW.name(), stateAfterSubmit, "Release is expected to transition to review state after submission");

        // Attempt to publish from review
        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals(State.PUBLISHED.name(), stateAfterPublish, "Release is expected to transition to published state after publishing");

        // Attempt to publish from already published
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId), "Publishing already published should throw an exception");

        // Attempt to update a published release
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Attempted Update"), "Updating published should throw an exception");
    }

    @Test
    public void testSearchByAudience_AND_OR_Semantics() {
        String templateName = "Test Search";
        String templateText = "{headline} - {body} - {contact}";

        String templateId = Main.apiCreateTemplate(templateName, templateText);

        Set<String> audienceTagsForFirstRelease = new HashSet<>(List.of("finance", "technology", "general"));
        String releaseOneId = Main.apiCreateRelease(
                "Release One Headline",
                "Release One Body",
                "Release One Contact",
                Map.of(),
                templateId,
                audienceTagsForFirstRelease
        );

        Set<String> audienceTagsForSecondRelease = new HashSet<>(List.of("finance", "healthcare", "general"));
        String releaseTwoId = Main.apiCreateRelease(
                "Release Two Headline",
                "Release Two Body",
                "Release Two Contact",
                Map.of(),
                templateId,
                audienceTagsForSecondRelease
        );

        Set<String> audienceTagsForThirdRelease = new HashSet<>(List.of("technology", "healthcare", "general"));
        String releaseThreeId = Main.apiCreateRelease(
                "Release Three Headline",
                "Release Three Body",
                "Release Three Contact",
                Map.of(),
                templateId,
                audienceTagsForThirdRelease
        );

        // Perform OR Search (one or more matches)
        Set<String> searchQueryOr = new HashSet<>(List.of("finance", "technology"));
        List<String> searchResultsOr = Main.apiSearchByAudience(searchQueryOr, false);
        List<String> expectedResultsOr = new ArrayList<>(List.of(releaseOneId, releaseTwoId, releaseThreeId));
        Collections.sort(searchResultsOr); Collections.sort(expectedResultsOr); 
        assertEquals(expectedResultsOr, searchResultsOr, "Search by OR query does not produce correct result");

        // Perform OR Search with empty tags (expect all results)
        Set<String> emptySearchQuery = new HashSet<>();
        List<String> searchResultsOrEmpty = Main.apiSearchByAudience(emptySearchQuery, false);
        List<String> expectedResultsOrEmpty = new ArrayList<>(List.of(releaseOneId, releaseTwoId, releaseThreeId));
        Collections.sort(searchResultsOrEmpty); Collections.sort(expectedResultsOrEmpty); 
        assertEquals(expectedResultsOrEmpty, searchResultsOrEmpty, "Search by OR query with empty tags does not produce correct result");

        // Perform OR Search with non-existing tag (expect empty result)
        Set<String> searchQueryOrNonExisting = new HashSet<>(List.of("nonExistingTag"));
        List<String> searchResultsOrNonExisting = Main.apiSearchByAudience(searchQueryOrNonExisting, false);
        List<String> expectedResultsOrNonExisting = new ArrayList<>();
        Collections.sort(searchResultsOrNonExisting); Collections.sort(expectedResultsOrNonExisting); 
        assertEquals(expectedResultsOrNonExisting, searchResultsOrNonExisting, "Search by OR query with non-existing tag does not produce correct result");

        // Perform AND Search (must have ALL matches)
        Set<String> searchQueryAnd = new HashSet<>(List.of("finance", "general")); 
        List<String> searchResultsAnd = Main.apiSearchByAudience(searchQueryAnd, true); 
        List<String> expectedResultsAnd = new ArrayList<>(List.of(releaseOneId, releaseTwoId));
        Collections.sort(searchResultsAnd); Collections.sort(expectedResultsAnd);
        assertEquals(expectedResultsAnd, searchResultsAnd, "Search by OR query does not produce correct result");

        // Perform AND Search with empty tags (expect all results)
        List<String> searchResultsAndEmpty = Main.apiSearchByAudience(emptySearchQuery, true); 
        List<String> expectedResultsAndEmpty = new ArrayList<>(List.of(releaseOneId, releaseTwoId, releaseThreeId));
        Collections.sort(searchResultsAndEmpty); Collections.sort(expectedResultsAndEmpty); 
        assertEquals(expectedResultsAndEmpty, searchResultsAndEmpty, "Search by OR query with empty tags does not produce correct result");

        // Perform AND Search with non-existing tag (expect empty result)
        Set<String> searchQueryAndNonExisting = new HashSet<>(List.of("nonExistingTag"));
        List<String> searchResultsAndNonExisting = Main.apiSearchByAudience(searchQueryAndNonExisting, true); 
        List<String> expectedResultsAndNonExisting = new ArrayList<>();
        Collections.sort(searchResultsAndNonExisting); Collections.sort(expectedResultsAndNonExisting); 
        assertEquals(expectedResultsAndNonExisting, searchResultsAndNonExisting, "Search by OR query with non-existing tag does not produce correct result");
    }
}