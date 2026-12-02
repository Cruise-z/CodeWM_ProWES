import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testApiCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("author", "John Doe");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "John Doe", customFields, templateId, Set.of("tech", "java"));
        assertNotNullNorEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: John Doe", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNullNorEmpty(templateId);

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "John Doe", Map.of(), templateId, Set.of());
        assertNotNullNorEmpty(releaseId);

        // Submit transition (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.REVIEW.name());

        // Publish transition (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.PUBLISHED.name());

        // Check version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"), "Cannot update a published release");
    }

    @Test
    public void testInvalidPublishDirectTransition() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNullNorEmpty(templateId);

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "John Doe", Map.of(), templateId, Set.of());
        assertNotNullNorEmpty(releaseId);

        // Trying to publish directly from DRAFT to PUBLISHED will fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId), "Can only publish a reviewed release");
    }

    @Test
    public void testInvalidPublishDirectTransitionWithoutDraft() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNullNorEmpty(templateId);

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "John Doe", Map.of(), templateId, Set.of());
        assertNotNullNorEmpty(releaseId);

        // Submit transition (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.REVIEW.name());

        // Trying to submit again (from REVIEW) should result in exception
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId), "Can only submit a draft release");
    }

    @Test
    public void testUpdateAndSnapshots() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNullNorEmpty(templateId);

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "John Doe", Map.of(), templateId, Set.of());
        assertNotNullNorEmpty(releaseId);

        // Check initial snapshot
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update the headline (second version snapshot)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Check the state is still DRAFT after update
        assertEquals(Main.apiGetState(releaseId), Main.State.DRAFT.name());

        // Submit transition (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.REVIEW.name());

        // Publish transition (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.PUBLISHED.name());

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"), "Cannot update a published release");
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNullNorEmpty(templateId);

        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "Example Body 1", "John Doe", Map.of(), templateId, Set.of("tech", "java"));
        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "Example Body 2", "Jane Smith", Map.of(), templateId, Set.of("java", "spring"));
        String releaseId3 = Main.apiCreateRelease("Example Headline 3", "Example Body 3", "Alice Johnson", Map.of(), templateId, Set.of("tech"));
        String releaseId4 = Main.apiCreateRelease("Example Headline 4", "Example Body 4", "Bob Brown", Map.of(), templateId, Set.of("data", "statistics"));

        // Matching ALL tags ("tech", "java")
        List<String> matchedIdsAND = Main.apiSearchByAudience(Set.of("tech", "java"), true);
        assertTrue(matchedIdsAND.contains(releaseId1));
        assertFalse(matchedIdsAND.contains(releaseId2));
        assertFalse(matchedIdsAND.contains(releaseId3));
        assertFalse(matchedIdsAND.contains(releaseId4));

        // Matching ANY tags ("java", "spring")
        List<String> matchedIdsOR = Main.apiSearchByAudience(Set.of("java", "spring"), false);
        assertTrue(matchedIdsOR.contains(releaseId1));
        assertTrue(matchedIdsOR.contains(releaseId2));
        assertFalse(matchedIdsOR.contains(releaseId3));
        assertFalse(matchedIdsOR.contains(releaseId4));

        // Matching ALL tags ("tech") across multiple releases
        List<String> matchedIdsANDTech = Main.apiSearchByAudience(Set.of("tech"), true);
        assertTrue(matchedIdsANDTech.contains(releaseId1));
        assertFalse(matchedIdsANDTech.contains(releaseId2));
        assertTrue(matchedIdsANDTech.contains(releaseId3));
        assertFalse(matchedIdsANDTech.contains(releaseId4));

        // Matching ANY tags ("statsitics") across multiple releases (no matches should result in an empty list)
        List<String> matchedIdsNoMatch = Main.apiSearchByAudience(Set.of("statistics2"), false);
        assertTrue(matchedIdsNoMatch.isEmpty());
    }

    private void assertNotNullNorEmpty(String id) {
        assertNotNull(id);
        assertFalse(id.trim().isEmpty());
    }

    private void assertNotNull(Object id) {
        assertNotNullNorEmpty(Optional.ofNullable(id).orElse("").toString());
    }
}