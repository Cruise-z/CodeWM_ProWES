import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        Main.resetInMemoryStore();
    }

    @Test
    void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is the body: ${body}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "Some additional information");

        String releaseId = Main.apiCreateRelease("Test Headline", "Sample Body", "test@example.com",
                customFields, templateId, new HashSet<>());

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, this is the body: Sample Body.", renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello ${unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Test Headline", "Sample Body", "test@example.com",
                customFields, templateIdWithUnknownPlaceholder, new HashSet<>());

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello ${unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is the body: ${body}.");
        
        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "Some additional information");

        String releaseId = Main.apiCreateRelease("Test Headline", "Sample Body", "test@example.com",
                customFields, templateId, new HashSet<>());

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Test Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Sample Body");

        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and Publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify update rejection
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");
        assertEquals(Main.apiGetVersionNumbers(releaseId), versionNumbers); // No new version created

        // Verify invalid lifecycle transitions
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "test@example.com",
                customFields, templateId, new HashSet<>());

        // Cannot publish directly
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(anotherReleaseId));

        // Submit and Publish correctly
        Main.apiSubmit(anotherReleaseId);
        Main.apiPublish(anotherReleaseId);
        assertEquals(Main.apiGetState(anotherReleaseId), "PUBLISHED");
    }

    @Test
    void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");

        Map<String, String> customFields = new HashMap<>();

        // Release with tags "a", "b"
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Sample Body 1", "test@example.com",
                customFields, templateId1, Set.of("a", "b"));

        // Release with tags "b", "c"
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Sample Body 2", "test@example.com",
                customFields, templateId1, Set.of("b", "c"));

        // Release with tags "a", "c"
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Sample Body 3", "test@example.com",
                customFields, templateId2, Set.of("a", "c"));

        // Search with OR (matchAll=false), expected: releaseId1, releaseId2, releaseId3
        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("a"), false);
        assertEquals(Set.of(releaseId1, releaseId2, releaseId3), new HashSet<>(matchingReleasesOr));

        // Search with OR (matchAll=false), expected: releaseId1, releaseId2
        List<String> matchingReleasesOr2 = Main.apiSearchByAudience(Set.of("b"), false);
        assertEquals(Set.of(releaseId1, releaseId2), new HashSet<>(matchingReleasesOr2));

        // Search with OR (matchAll=false), expected: releaseId1, releaseId3
        List<String> matchingReleasesOr3 = Main.apiSearchByAudience(Set.of("a", "c"), false);
        assertEquals(Set.of(releaseId1, releaseId3), new HashSet<>(matchingReleasesOr3));

        // Search with OR (matchAll=false), expected: empty
        List<String> matchingReleasesOr4 = Main.apiSearchByAudience(Set.of("d"), false);
        assertEquals(Set.of(), new HashSet<>(matchingReleasesOr4));

        // Search with AND (matchAll=true), expected: releaseId1, releaseId2
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("b"), true);
        assertEquals(Set.of(releaseId1, releaseId2), new HashSet<>(matchingReleasesAnd));

        // Search with AND (matchAll=true), expected: empty
        List<String> matchingReleasesAnd2 = Main.apiSearchByAudience(Set.of("a", "b"), true);
        assertEquals(Set.of(releaseId1), new HashSet<>(matchingReleasesAnd2));

        // Search with AND (matchAll=true), expected: empty
        List<String> matchingReleasesAnd3 = Main.apiSearchByAudience(Set.of("a", "c"), true);
        assertEquals(Set.of(releaseId1, releaseId3), new HashSet<>(matchingReleasesAnd3));

        // Search with AND (matchAll=true), expected: empty
        List<String> matchingReleasesAnd4 = Main.apiSearchByAudience(Set.of("d"), true);
        assertEquals(Set.of(), new HashSet<>(matchingReleasesAnd4));
    }
}