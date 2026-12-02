
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom Field: {{customField}}");

        // Create a release using the template
        String releaseId = Main.apiCreateRelease(
            "Sample Headline",
            "Sample Body Content",
            "Contact Information",
            Map.of("customField", "Custom Value"),
            templateId,
            Set.of("audience1", "audience2")
        );

        // Render the release to plain text
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify placeholder substitution
        assertEquals("Headline: Sample Headline\nBody: Sample Body Content\nContact: Contact Information\nCustom Field: Custom Value", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}\nUnknown Placeholder: {{unknown}}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknown = Main.apiCreateRelease(
            "Another Headline",
            "Another Body Content",
            "Another Contact Information",
            Map.of(),
            templateIdWithUnknown,
            Set.of()
        );
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Headline: Another Headline\nUnknown Placeholder: {{unknown}}", renderedTextWithUnknown);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        // Create a release using the template
        String releaseId = Main.apiCreateRelease(
            "Initial Headline",
            "Initial Body Content",
            "Initial Contact Information",
            Map.of(),
            templateId,
            Set.of("audience1")
        );

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Verify initial snapshot version
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update the release in REVIEW state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body Content");
        Main.apiUpdateField(releaseId, "customField", "Updated Custom Value");

        // Verify new version snapshot
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify cannot update once published
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempted Headline Update");
        });
        assertEquals("Cannot update a release that is not in DRAFT or REVIEW state.", exception.getMessage());

        // Verify cannot transition invalid states
        String invalidStateTransitionId = Main.apiCreateRelease(
            "Invalid State Transition Headline",
            "Invalid State Transition Body Content",
            "Invalid State Transition Contact Information",
            Map.of(),
            templateId,
            Set.of()
        );

        // Cannot publish directly from DRAFT to PUBLISHED
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(invalidStateTransitionId);
        });
        assertEquals("Can only publish a release that is in REVIEW state.", exception.getMessage());

        // Cannot publish directly from REVIEW to PUBLISHED after submitting another release
        Main.apiSubmit(invalidStateTransitionId);
        Main.apiPublish(invalidStateTransitionId);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(invalidStateTransitionId);
        });
        assertEquals("Can only publish a release that is in REVIEW state.", exception.getMessage());
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");

        String releaseId1 = Main.apiCreateRelease(
            "Headline 1",
            "Body 1",
            "Contact 1",
            Map.of(),
            templateId1,
            Set.of("tag1", "tag2")
        );

        String releaseId2 = Main.apiCreateRelease(
            "Headline 2",
            "Body 2",
            "Contact 2",
            Map.of(),
            templateId1,
            Set.of("tag2", "tag3")
        );

        String releaseId3 = Main.apiCreateRelease(
            "Headline 3",
            "Body 3",
            "Contact 3",
            Map.of(),
            templateId2,
            Set.of("tag3", "tag4")
        );

        // Search with OR (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(Set.of("tag2", "tag3", "tag5"), false);
        assertTrue(orSearchResults.containsAll(List.of(releaseId1, releaseId2, releaseId3)));

        // Search with AND (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertTrue(andSearchResults.containsAll(List.of(releaseId2)));

        // Search with tags that do not match any release
        List<String> nonMatchingSearchResults = Main.apiSearchByAudience(Set.of("tag5", "tag6"), false);
        assertTrue(nonMatchingSearchResults.isEmpty());
    }
}