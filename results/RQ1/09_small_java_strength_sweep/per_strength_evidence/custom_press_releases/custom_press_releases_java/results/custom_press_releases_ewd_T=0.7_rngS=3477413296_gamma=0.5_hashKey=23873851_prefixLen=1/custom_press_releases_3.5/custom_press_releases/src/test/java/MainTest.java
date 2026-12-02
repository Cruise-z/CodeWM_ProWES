import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private static final String DEFAULT_HEADLINE = "Default Headline";
    private static final String DEFAULT_BODY = "Default Body";
    private static final String DEFAULT_CONTACT = "default@example.com";
    private static final String DEFAULT_TEMPLATE_NAME = "Default Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "{headline} - {body} - Contact {contact}";

    @BeforeEach
    public void setUp() {
        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("technology", "innovation"));

        String releaseId = Main.apiCreateRelease(
                DEFAULT_HEADLINE,
                DEFAULT_BODY,
                DEFAULT_CONTACT,
                customFields,
                templateId,
                tags
        );

        // Render plain-text
        String expectedRenderedText = DEFAULT_HEADLINE + " - " + DEFAULT_BODY + " - Contact " + DEFAULT_CONTACT;
        String actualRenderedText = Main.apiRenderPlainText(releaseId);

        // Verify placeholder substitution
        assertEquals(expectedRenderedText, actualRenderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{unknown} {headline} - {body} - Contact {contact}";
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Test Template", templateWithUnknownPlaceholder);

        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@domain.com",
                new HashMap<>(),
                templateWithUnknownPlaceholderId,
                new HashSet<>()
        );

        String expectedRenderedTextWithUnknownPlaceholder = "{unknown} Test Headline - Test Body - Contact test@domain.com";
        String actualRenderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);

        assertEquals(expectedRenderedTextWithUnknownPlaceholder, actualRenderedTextWithUnknownPlaceholder);

        // Verify deterministic output
        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "another@domain.com",
                new HashMap<>(),
                templateId,
                new HashSet<>()
        );

        String expectedRenderedTextForAnotherRelease = "Another Headline - Another Body - Contact another@domain.com";
        String actualRenderedTextForAnotherRelease = Main.apiRenderPlainText(anotherReleaseId);

        assertEquals(expectedRenderedTextForAnotherRelease, actualRenderedTextForAnotherRelease);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create initial release
        Map<String, String> initialCustomFields = new HashMap<>();
        Set<String> initialTags = new HashSet<>(List.of("technology", "innovation"));

        String releaseId = Main.apiCreateRelease(
                DEFAULT_HEADLINE,
                DEFAULT_BODY,
                DEFAULT_CONTACT,
                initialCustomFields,
                templateId,
                initialTags
        );

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial creation, then 2 updates
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Attempt to publish from DRAFT state
        Exception illegalStateEx = assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("Release must be in REVIEW state before publishing.", illegalStateEx.getMessage());

        // Submit (DRAFT->REVIEW) then publish (REVIEW->PUBLISHED)
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Attempt to update a published release
        Exception illegalStateExUpdatePublished = assertThrows(IllegalStateException.class, 
                () -> Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com"));
        assertEquals("Cannot update a published release.", illegalStateExUpdatePublished.getMessage());

        // Verify state transitions
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals(Main.Release.State.PUBLISHED.toString(), stateAfterPublish);
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create releases with different tags
        Set<String> techInnovationTags = new HashSet<>(List.of("technology", "innovation"));
        Set<String> financeTags = new HashSet<>(List.of("finance", "investment"));

        String releaseTechInnovationId = Main.apiCreateRelease(
                "Tech Release",
                "Tech Content",
                "tech@domain.com",
                new HashMap<>(),
                templateId,
                techInnovationTags
        );

        String releaseFinanceId = Main.apiCreateRelease(
                "Finance Release",
                "Finance Content",
                "finance@domain.com",
                new HashMap<>(),
                templateId,
                financeTags
        );

        // Perform OR (matchAll=false) search
        List<String> matchedReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("technology", "finance")), false);
        assertEquals(2, matchedReleasesOr.size()); // Both releases should match
        assertTrue(matchedReleasesOr.contains(releaseTechInnovationId));
        assertTrue(matchedReleasesOr.contains(releaseFinanceId));

        // Perform AND (matchAll=true) search
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("technology", "innovation")), true);
        assertEquals(1, matchedReleasesAnd.size()); // Only the tech-innovation release should match
        assertTrue(matchedReleasesAnd.contains(releaseTechInnovationId));
        assertFalse(matchedReleasesAnd.contains(releaseFinanceId));

        // Perform search with non-existing tag
        List<String> matchedReleasesNonExistingTag = Main.apiSearchByAudience(new HashSet<>(List.of("non-existing")), false);
        assertEquals(0, matchedReleasesNonExistingTag.size()); // No releases should match

        // Verify deterministic ordering
        List<String> orderedMatchedReleases = Main.apiSearchByAudience(new HashSet<>(List.of("technology", "finance")), false);
        assertEquals(2, orderedMatchedReleases.size()); // Both releases should match
        // Assuming deterministic ordering based on release ID (lexicographical comparison of "release-" + seq)
        String expectedFirstReleaseId = releaseTechInnovationId.compareTo(releaseFinanceId) <= 0 ? releaseTechInnovationId : releaseFinanceId;
        String expectedSecondReleaseId = releaseTechInnovationId.compareTo(releaseFinanceId) > 0 ? releaseTechInnovationId : releaseFinanceId;

        assertEquals(expectedFirstReleaseId, orderedMatchedReleases.get(0));
        assertEquals(expectedSecondReleaseId, orderedMatchedReleases.get(1));
    }
}