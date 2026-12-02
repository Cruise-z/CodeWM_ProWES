
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testInitializationAndRendering() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}\nContact us: {contact}\nExtra: {extra}");
        assertNotNull(templateId, "Template ID should be non-null");

        Map<String, String> customFields = Map.of("extra", "Custom Field");
        assertNotNull(customFields, "Custom fields map should be non-null");

        Set<String> tags = Set.of("tech", "news");
        assertNotNull(tags, "Tags set should be non-null");

        String releaseId = Main.apiCreateRelease("Sample Headline", "Sample Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId, "Release ID should be non-null");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Sample Headline\nSample Body\nContact us: contact@example.com\nExtra: Custom Field", renderedText, "Rendered text does not match expected output");
    }

    @Test
    void testLifecycleAndVersioning() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}");
        assertNotNull(templateId, "Template ID should be non-null");

        Set<String> tags = Set.of("tech");
        assertNotNull(tags, "Tags set should be non-null");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", Map.of(), templateId, tags);
        assertNotNull(releaseId, "Release ID should be non-null");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Initial Headline\nInitial Body", renderedText, "Rendered text does not match initial content");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers, "Version numbers list does not contain the expected version 1");

        String state = Main.apiGetState(releaseId);
        assertEquals("DRAFT", state, "State should be DRAFT initially");

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nInitial Body", renderedText, "Rendered text does not reflect updated headline");

        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers, "Version numbers list does not contain the expected versions 1 and 2");

        state = Main.apiGetState(releaseId);
        assertEquals("DRAFT", state, "State should still be DRAFT after updating fields");

        Main.apiSubmit(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state, "State should be REVIEW after submitting");

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
        state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state, "State should still be REVIEW after failed update attempt");

        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers, "Version numbers list does not contain the expected versions 1 and 2");

        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state, "State should be PUBLISHED after publishing");

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    void testSearchByAudience() {
        Main.resetInMemoryStore();
        String templateId = Main.apiCreateTemplate("Template Name", "{headline}\n{body}");
        assertNotNull(templateId, "Template ID should be non-null");

        Set<String> tags1 = Set.of("tech", "news");
        assertNotNull(tags1, "Tags set should be non-null");

        Set<String> tags2 = Set.of("sports");
        assertNotNull(tags2, "Tags set should be non-null");

        Set<String> tags3 = Set.of("tech", "sports");
        assertNotNull(tags3, "Tags set should be non-null");

        String release1Id = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", Map.of(), templateId, tags1);
        assertNotNull(release1Id, "Release ID should be non-null");

        String release2Id = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", Map.of(), templateId, tags2);
        assertNotNull(release2Id, "Release ID should be non-null");

        String release3Id = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", Map.of(), templateId, tags3);
        assertNotNull(release3Id, "Release ID should be non-null");

        List<String> matchingReleasesOR = Main.apiSearchByAudience(Set.of("tech"), false);
        assertEquals(List.of(release1Id, release2Id, release3Id), matchingReleasesOR, "Matching releases should include all releases with 'tech' tag when matchAll is false");

        List<String> matchingReleasesAND1 = Main.apiSearchByAudience(Set.of("tech"), true);
        assertEquals(List.of(release1Id), matchingReleasesAND1, "Matching releases should only include releases with 'tech' tag when matchAll is true");

        List<String> matchingReleasesAND2 = Main.apiSearchByAudience(Set.of("tech", "sports"), true);
        assertEquals(List.of(release3Id), matchingReleasesAND2, "Matching releases should only include releases with 'tech' and 'sports' tags when matchAll is true");

        List<String> matchingReleasesAND3 = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        assertEquals(List.of(release1Id), matchingReleasesAND3, "Matching releases should only include releases with 'tech' and 'news' tags when matchAll is true");

        List<String> matchingReleasesORAll = Main.apiSearchByAudience(Set.of(), false);
        assertEquals(List.of(release1Id, release2Id, release3Id), matchingReleasesORAll, "Matching releases should include all releases when no tags are specified and matchAll is false");

        List<String> matchingReleasesANDEmpty = Main.apiSearchByAudience(Set.of(), true);
        assertEquals(List.of(), matchingReleasesANDEmpty, "Matching releases should be empty when no tags are specified and matchAll is true");
    }
}