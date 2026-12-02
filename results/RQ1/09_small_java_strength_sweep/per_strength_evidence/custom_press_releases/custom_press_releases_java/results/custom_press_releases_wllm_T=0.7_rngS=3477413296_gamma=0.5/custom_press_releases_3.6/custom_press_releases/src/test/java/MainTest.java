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
        // Initialize store before each test to ensure a clean state.
        Main.resetInMemoryStore();
    }

    @Test
    void testApiCreateTemplateAndRender() {
        // Create a template.
        String templateName = "Sample Press Release";
        String templateText = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nCustom Field: ${custom_field}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Validate template creation.
        assertEquals(templateId, Main.store.templates.keySet().iterator().next());

        // Create a release.
        String headline = "Important Update";
        String body = "Details about the update.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "Additional Information");
        String templateUsed = templateId;
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateUsed, tags);

        // Validate release creation.
        assertEquals(releaseId, Main.store.releases.keySet().iterator().next());
        Main.Release release = Main.store.releases.get(releaseId);
        assertEquals(templateId, release.templateId);

        // Render plaintext.
        String expectedRender = "Headline: Important Update\nBody: Details about the update.\nContact: info@example.com\nCustom Field: Additional Information";
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Validate rendering.
        assertEquals(expectedRender, renderedText);
    }

    @Test
    void testApiUpdateField() {
        // Setup: Create a template and release.
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: ${headline}");
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> customFields = new HashMap<>();
        String templateUsed = templateId;
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateUsed, tags);

        // Validate initial state.
        Main.Release release = Main.store.releases.get(releaseId);
        assertEquals(headline, release.headline);
        assertEquals(INITIAL_VERSION, release.getNextVersionNumber());

        // Update the headline.
        String newHeadline = "Updated Headline";
        Main.apiUpdateField(releaseId, "headline", newHeadline);

        // Validate updated state.
        assertEquals(newHeadline, release.headline);
        assertEquals(INITIAL_VERSION + 1, release.getNextVersionNumber()); // Version should be bumped.

        // Validate immutable snapshot.
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(INITIAL_VERSION, versionNumbers.get(0));
    }

    @Test
    void testApiSubmitAndPublish() {
        // Setup: Create a template and release.
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: ${headline}");
        String headline = "Headline";
        String body = "Body";
        String contact = "Contact";
        Map<String, String> customFields = new HashMap<>();
        String templateUsed = templateId;
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateUsed, tags);

        // Validate initial state.
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        // Submit the release.
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish the release.
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Ensure illegal operations in PUBLISHED state.
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId)); // Already PUBLISHED.

        // Ensure illegal operations in DRAFT state.
        Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields, templateUsed, tags);
        String newReleaseId = Main.store.releases.lastEntry().getKey();
        Main.apiPublish(newReleaseId); // Should throw because it's in DRAFT state.
        assertEquals(Main.State.DRAFT.name(), Main.apiGetState(newReleaseId)); // State shouldn't change.
    }

    @Test
    void testApiSearchByAudience() {
        // Setup: Create multiple releases with tags.
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: ${headline}");
        String headline1 = "Headline1";
        String body1 = "Body1";
        String contact1 = "Contact1";
        Map<String, String> customFields1 = new HashMap<>();
        String templateUsed1 = templateId;
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateUsed1, tags1);

        String headline2 = "Headline2";
        String body2 = "Body2";
        String contact2 = "Contact2";
        Map<String, String> customFields2 = new HashMap<>();
        String templateUsed2 = templateId;
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        tags2.add("tag2");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateUsed2, tags2);

        String headline3 = "Headline3";
        String body3 = "Body3";
        String contact3 = "Contact3";
        Map<String, String> customFields3 = new HashMap<>();
        String templateUsed3 = templateId;
        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateUsed3, tags3);

        // Validate search results.
        List<String> results = Main.apiSearchByAudience(tags1, true);
        assertEquals(Collections.singletonList(releaseId1), results); // Only releaseId1 matches all of tags1.

        List<String> orResults = Main.apiSearchByAudience(tags2, false);
        assertEquals(Set.of(releaseId2, releaseId1), new HashSet<>(orResults)); // releaseId2 and releaseId1 have 'tag1'.
    }
}