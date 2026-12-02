
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Initialize store before each test to ensure a clean state
        Main.resetInMemoryStore();
    }

    @Test
    void testLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, Set.of("tech", "market"));

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    void testVersioningAndSnapshots() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, Set.of("tech", "market"));

        // Verify initial snapshot
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update the headline and take another snapshot
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and take another snapshot
        Main.apiSubmit(releaseId);
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    void testTagSearchSemantics() {
        // Create some templates and corresponding releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template Name1", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String templateId2 = Main.apiCreateTemplate("Template Name2", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", customFields1, templateId1, Set.of("tech"));
        Main.apiPublish(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", customFields2, templateId1, Set.of("tech", "market"));
        Main.apiPublish(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", customFields3, templateId2, Set.of("social", "market"));
        Main.apiPublish(releaseId3);

        // Verify OR (matchAll=false) search results
        Set<String> orTags = new HashSet<>(List.of("tech"));
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertTrue(orResults.containsAll(Set.of(releaseId1, releaseId2)));

        // Verify AND (matchAll=true) search results
        Set<String> andTags = new HashSet<>(List.of("tech", "market"));
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(List.of(releaseId2), andResults);
    }

    @Test
    void testRenderingAndPlaceholders() {
        // Create a template and a release with some custom placeholders
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nLocation: {{location}}\nTime: {{time}}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "San Francisco");
        customFields.put("time", "10 AM");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, Set.of("tech"));
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Verify rendered text includes substituted placeholders and untouched unknown placeholders remain unchanged
        String expectedRenderedText = "Headline: Initial Headline\nBody: Initial Body\nContact: Initial Contact\nLocation: San Francisco\nTime: 10 AM";
        assertEquals(expectedRenderedText, renderedText);
    }
}