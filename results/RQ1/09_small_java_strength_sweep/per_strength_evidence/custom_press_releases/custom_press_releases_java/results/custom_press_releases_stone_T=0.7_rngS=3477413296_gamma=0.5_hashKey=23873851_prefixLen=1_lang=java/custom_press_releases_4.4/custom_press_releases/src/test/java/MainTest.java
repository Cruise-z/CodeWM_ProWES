import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
        // Arrange
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - ${contact} - ${custom[extraInfo]}";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraInfo", "Extra Information Here");

        // Act
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                new HashSet<>(List.of("test-tag"))
        );
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Assert
        assertNotNull(templateId, "Template ID should be non-null");
        assertNotNull(releaseId, "Release ID should be non-null");
        assertEquals("Test Headline - Test Body - Test Contact - Extra Information Here", renderedText, "Rendered text does not match expected output");
    }

    @Test
    public void testUpdateField_LifecycleTransition_GetVersionNumbers() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - ${contact}";
        Map<String, String> initialCustomFields = new HashMap<>();

        // Act
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                initialCustomFields,
                templateId,
                new HashSet<>(List.of("initial-tag"))
        );
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);

        // Assert
        assertNotNull(templateId, "Template ID should be non-null");
        assertNotNull(releaseId, "Release ID should be non-null");
        assertEquals(2, versionNumbers.size(), "There should be two versions: initial and updated");
    }

    @Test
    public void testSearchByAudience_WithTagMatchAllAndMatchAny() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - ${contact}";
        Map<String, String> initialCustomFields = new HashMap<>();

        // Act
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                initialCustomFields,
                templateId,
                new HashSet<>(List.of("tagA", "tagB"))
        );
        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                initialCustomFields,
                templateId,
                new HashSet<>(List.of("tagB"))
        );
        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "Contact 3",
                initialCustomFields,
                templateId,
                new HashSet<>(List.of("tagA", "tagC"))
        );

        List<String> matchAllResult = Main.apiSearchByAudience(new HashSet<>(List.of("tagA", "tagB")), true);
        List<String> matchAnyResult = Main.apiSearchByAudience(new HashSet<>(List.of("tagA")), false);

        // Assert
        assertNotNull(releaseId1, "Release ID 1 should be non-null");
        assertNotNull(releaseId2, "Release ID 2 should be non-null");
        assertNotNull(releaseId3, "Release ID 3 should be non-null");

        assertEquals(1, matchAllResult.size(), "There should be one release matching all tags: releaseId1");
        assertEquals(releaseId1, matchAllResult.get(0));

        assertEquals(2, matchAnyResult.size(), "There should be two releases matching any tag 'tagA': releaseId1 and releaseId3");
        assertTrue(matchAnyResult.contains(releaseId1));
        assertTrue(matchAnyResult.contains(releaseId3));
    }

    @Test
    public void testInvalidLifecycleTransitions() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "${headline} - ${body} - ${contact}";
        Map<String, String> initialCustomFields = new HashMap<>();

        // Act
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String releaseId = Main.apiCreateRelease(
                "Headline",
                "Body",
                "Contact",
                initialCustomFields,
                templateId,
                new HashSet<>(List.of("test-tag"))
        );
        Main.apiSubmit(releaseId);

        // Assert
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId), "Submitting a REVIEW state release should throw an exception.");
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated"), "Updating a REVIEW state release should throw an exception.");
    }
}