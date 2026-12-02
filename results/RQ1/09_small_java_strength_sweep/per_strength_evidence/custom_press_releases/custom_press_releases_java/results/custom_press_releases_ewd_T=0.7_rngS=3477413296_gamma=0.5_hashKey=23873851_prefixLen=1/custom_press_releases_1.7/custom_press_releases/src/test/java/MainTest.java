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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String expectedRenderedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nUnknown: ${unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String releaseWithUnknownId = Main.apiCreateRelease(headline, body, contact, customFields, unknownTemplateId, tags);
        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseWithUnknownId);
        String expectedRenderedTextWithUnknown = "Headline: Test Headline\nUnknown: ${unknown}";
        assertEquals(expectedRenderedTextWithUnknown, renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size()); // Initial creation + 2 updates
        assertTrue(versionNumbers.contains(0));
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit and publish release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing should fail
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update from state: PUBLISHED", exception.getMessage());

        // Attempt to publish from draft should fail
        String anotherReleaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        Exception publishException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        assertEquals("Cannot publish from state: DRAFT", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateName1 = "Test Template 1";
        String templateText1 = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}";
        String templateId1 = Main.apiCreateTemplate(templateName1, templateText1);

        String templateName2 = "Test Template 2";
        String templateText2 = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}";
        String templateId2 = Main.apiCreateTemplate(templateName2, templateText2);

        // Create releases with different tags
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("test", "example"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("test", "unique"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        // Search with OR semantics (matchAll = false)
        Set<String> searchTagsOr = new HashSet<>(List.of("test"));
        List<String> matchedReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchedReleasesOr.size()); // Both releases have "test" tag
        assertTrue(matchedReleasesOr.contains(releaseId1));
        assertTrue(matchedReleasesOr.contains(releaseId2));

        // Search with AND semantics (matchAll = true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("test", "example"));
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchedReleasesAnd.size()); // Only releaseId1 has both "test" and "example" tags
        assertTrue(matchedReleasesAnd.contains(releaseId1));
        assertFalse(matchedReleasesAnd.contains(releaseId2));
    }
}