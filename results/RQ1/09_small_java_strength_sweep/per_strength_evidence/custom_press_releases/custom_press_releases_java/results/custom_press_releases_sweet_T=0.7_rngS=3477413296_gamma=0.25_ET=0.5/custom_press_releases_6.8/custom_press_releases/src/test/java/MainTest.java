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
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}\nCustom: {{custom_field}}");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Custom Value");

        String releaseId = Main.apiCreateRelease(
                "First Release Headline",
                "First Release Body",
                "First Release Contact",
                customFields,
                templateId,
                Set.of("tech", "breaking")
        );

        // Render the plaintext of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Headline: First Release Headline\nBody: First Release Body\nContact: First Release Contact\nCustom: Custom Value";
        assertEquals(expectedText, renderedText);

        // Verify placeholders that do not match return unchanged
        String templateIdMismatch = Main.apiCreateTemplate("Mismatch Template", "UnknownPlaceholder: {{unknown_field}}");
        String mismatchReleaseId = Main.apiCreateRelease(
                "Mismatched Release Headline",
                "Mismatched Release Body",
                "Mismatched Release Contact",
                new HashMap<>(),
                templateIdMismatch,
                Set.of("tech", "breaking")
        );
        String mismatchRenderedText = Main.apiRenderPlainText(mismatchReleaseId);
        String expectedMismatchText = "UnknownPlaceholder: {{unknown_field}}";
        assertEquals(expectedMismatchText, mismatchRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        // Create a release based on the template
        String releaseId = Main.apiCreateRelease(
                "First Release Headline",
                "First Release Body",
                "First Release Contact",
                new HashMap<>(),
                templateId,
                Set.of("tech", "breaking")
        );

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the body and headline (to trigger snapshooting)
        Main.apiUpdateField(releaseId, "body", "Updated Release Body");
        Main.apiUpdateField(releaseId, "headline", "Updated Release Headline");

        // Verify versions
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and transition through states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updating in PUBLISHED state throws an exception
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Another Update to trigger exception");
        });

        // Verify cannot transition PUBLISHED state directly to REVIEW/DRAFT
        String invalidStateTransitionTemplateId = Main.apiCreateTemplate("Invalid State Transition Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String invalidStateTransitionReleaseId = Main.apiCreateRelease(
                "Invalid State Transition Headline",
                "Invalid State Transition Body",
                "Invalid State Transition Contact",
                new HashMap<>(),
                invalidStateTransitionTemplateId,
                Set.of("tech", "breaking")
        );

        Main.apiPublish(invalidStateTransitionReleaseId);
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(invalidStateTransitionReleaseId);
        });
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with tags
        String templateId1 = Main.apiCreateTemplate("Template One", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String templateId2 = Main.apiCreateTemplate("Template Two", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");

        String releaseId1 = Main.apiCreateRelease(
                "Headline Tag Test",
                "Tag test body with sports news",
                "Sports Tag Test Contact",
                new HashMap<>(),
                templateId1,
                Set.of("sports", "breaking")
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline Tag Test Two",
                "Tag test body with sports news and editorials",
                "Editorial Tags Contact",
                new HashMap<>(),
                templateId1,
                Set.of("tech", "sports")
        );

        String releaseId3 = Main.apiCreateRelease(
                "Headline Tag Test Three",
                "Tag test body with editorials news",
                "Editorial Tags Contact Second Release",
                new HashMap<>(),
                templateId2,
                Set.of("tech", "breaking")
        );

        // Verify matching logic for OR (default, matchAll=false)
        List<String> orMatchResults = Main.apiSearchByAudience(Set.of("tech"), false);
        assertFalse(orMatchResults.isEmpty());
        assertTrue(orMatchResults.contains(releaseId2));
        assertTrue(orMatchResults.contains(releaseId3));

        // Verify matching logic for AND (matchAll=true)
        List<String> andMatchResults = Main.apiSearchByAudience(Set.of("tech", "breaking"), true);
        assertFalse(andMatchResults.isEmpty());
        assertFalse(andMatchResults.contains(releaseId2));
        assertTrue(andMatchResults.contains(releaseId3));

        // Verify no matches for non-existent tags
        List<String> nonExistentTagsMatchResults = Main.apiSearchByAudience(Set.of("fiction", "breaking"), false);
        assertTrue(nonExistentTagsMatchResults.isEmpty());
    }
}