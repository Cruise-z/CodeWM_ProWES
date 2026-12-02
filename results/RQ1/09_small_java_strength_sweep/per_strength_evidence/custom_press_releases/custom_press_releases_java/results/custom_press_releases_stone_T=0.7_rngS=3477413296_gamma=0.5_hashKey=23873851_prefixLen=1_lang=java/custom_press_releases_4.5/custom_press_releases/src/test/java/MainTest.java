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
        assertEquals(
                "Test Headline - Test Body - Test Contact - Extra Information Here",
                renderedText,
                "Rendered text does not match expected"
        );
    }

    @Test
    public void testUpdateField_LifecycleTransitionAndValidation() {
        // Arrange
        String templateName = "Test Update Template";
        String templateText = "${headline} - ${body} - ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        Map<String, String> initialCustomFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                initialCustomFields,
                templateId,
                new HashSet<>(List.of("update-tag"))
        );

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Attempt illegal update after submission
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Illegal Headline Update");
        });
        
        // Attempt illegal direct publish from draft
        String anotherReleaseId = Main.apiCreateRelease(
                "Initial Draft Headline",
                "Initial Draft Body",
                "Initial Draft Contact",
                new HashMap<>(),
                templateId,
                new HashSet<>(List.of("publish-test-tag"))
        );
        assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        
        // Proper lifecycle transition
        Main.apiSubmit(anotherReleaseId);
        Main.apiPublish(anotherReleaseId);
        assertEquals(Main.apiGetState(anotherReleaseId), "PUBLISHED");
    }

    @Test
    public void testSearchByAudienceTags() {
        // Arrange
        String templateName = "Search Template";
        String templateText = "${headline} - ${body} - ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        Set<String> tagsForFirstRelease = new HashSet<>(List.of("common-tag", "unique-one"));
        Set<String> tagsForSecondRelease = new HashSet<>(List.of("common-tag", "unique-two"));
        Set<String> tagsForThirdRelease = new HashSet<>(List.of("different-tag", "unique-three"));

        String releaseOneId = Main.apiCreateRelease(
                "Headline one",
                "Body One",
                "Contact One",
                new HashMap<>(),
                templateId,
                tagsForFirstRelease
        );
        String releaseTwoId = Main.apiCreateRelease(
                "Headline Two",
                "Body Two",
                "Contact Two",
                new HashMap<>(),
                templateId,
                tagsForSecondRelease
        );
        String releaseThreeId = Main.apiCreateRelease(
                "Headline Three",
                "Body Three",
                "Contact Three",
                new HashMap<>(),
                templateId,
                tagsForThirdRelease
        );

        // Act
        List<String> resultAndSearch = Main.apiSearchByAudience(new HashSet<>(List.of("common-tag")), true);
        List<String> resultOrSearch = Main.apiSearchByAudience(new HashSet<>(List.of("common-tag", "unique-three")), false);

        // Assert
        assertNotNull(releaseOneId, "First Release ID should be non-null");
        assertNotNull(releaseTwoId, "Second Release ID should be non-null");
        assertNotNull(releaseThreeId, "Third Release ID should be non-null");

        // Check AND logic
        assertEquals(2, resultAndSearch.size(), "AND search should match 2 releases");
        assertTrue(resultAndSearch.contains(releaseOneId), "First release should be in AND-search results");
        assertTrue(resultAndSearch.contains(releaseTwoId), "Second release should be in AND-search results");

        // Check OR logic
        assertEquals(3, resultOrSearch.size(), "OR search should match 3 releases");
        assertTrue(resultOrSearch.contains(releaseOneId), "First release should be in OR-search results");
        assertTrue(resultOrSearch.contains(releaseTwoId), "Second release should be in OR-search results");
        assertTrue(resultOrSearch.contains(releaseThreeId), "Third release should be in OR-search results");

        // Check ordering
        List<String> orderedResult = Main.apiSearchByAudience(new HashSet<>(List.of("common-tag")), true);
        List<String> expectedOrder = List.of(releaseOneId, releaseTwoId);
        assertEquals(expectedOrder, orderedResult, "Search result should be deterministically ordered");
    }
}