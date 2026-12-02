import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId);

        // Create release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customKey", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Contact Info", customFields, templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: Contact Info", renderedText);

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        Assertions.assertEquals("Headline: Updated Headline\nBody: Initial Body\nContact: Contact Info", renderedText);

        // Unknown placeholders should remain unchanged
        String specialTemplateId = Main.apiCreateTemplate("Special Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUndefined: ${undefined}");
        String specialReleaseId = Main.apiCreateRelease("Special Headline", "Special Body", "Special Contact", new HashMap<>(), specialTemplateId, new HashSet<>());
        String specialRenderedText = Main.apiRenderPlainText(specialReleaseId);
        Assertions.assertEquals("Headline: Special Headline\nBody: Special Body\nContact: Special Contact\nUndefined: ${undefined}", specialRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateId = Main.apiCreateTemplate("Sample Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId);

        // Create release
        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Contact Info", new HashMap<>(), templateId, tags);
        Assertions.assertNotNull(releaseId);

        // Initial state is DRAFT
        Assertions.assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Assertions.assertEquals("DRAFT", Main.apiGetState(releaseId)); // State remains DRAFT after update

        // Versioning after update
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, versionNumbers.size());
        Assertions.assertTrue(versionNumbers.contains(1));
        Assertions.assertTrue(versionNumbers.contains(2));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        Assertions.assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Attempting to update in REVIEW should fail
        try {
            Main.apiUpdateField(releaseId, "body", "Updated Body");
            Assertions.fail("Expected exception when updating in REVIEW state");
        } catch (IllegalStateException e) {
            Assertions.assertEquals("Cannot update release in REVIEW", e.getMessage());
        }

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        Assertions.assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempting to update in PUBLISHED should fail
        try {
            Main.apiUpdateField(releaseId, "contact", "Updated Contact");
            Assertions.fail("Expected exception when updating in PUBLISHED state");
        } catch (IllegalStateException e) {
            Assertions.assertEquals("Cannot update release in PUBLISHED", e.getMessage());
        }

        // Attempting to re-submit from PUBLISHED should fail
        try {
            Main.apiSubmit(releaseId);
            Assertions.fail("Expected exception when submitting from PUBLISHED state");
        } catch (IllegalStateException e) {
            Assertions.assertEquals("Cannot move back to DRAFT from PUBLISHED", e.getMessage());
        }

        // Attempting to re-publish from PUBLISHED should fail
        try {
            Main.apiPublish(releaseId);
            Assertions.fail("Expected exception when publishing from PUBLISHED state");
        } catch (IllegalStateException e) {
            Assertions.assertEquals("Cannot move back to DRAFT from PUBLISHED", e.getMessage());
        }
    }

    @Test
    public void testAudienceTagSearch() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Assertions.assertNotNull(templateId1);
        Assertions.assertNotNull(templateId2);

        // Create releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Release 1 Headline", "Release 1 Body", "Contact 1", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Release 2 Headline", "Release 2 Body", "Contact 2", new HashMap<>(), templateId1, tags2);
        String releaseId3 = Main.apiCreateRelease("Release 3 Headline", "Release 3 Body", "Contact 3", new HashMap<>(), templateId2, tags3);
        Assertions.assertNotNull(releaseId1);
        Assertions.assertNotNull(releaseId2);
        Assertions.assertNotNull(releaseId3);

        // Search for tag2 with matchAll false (OR semantics)
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(Set.of("tag2"), false);
        Assertions.assertEquals(2, matchingReleaseIdsOr.size());
        Assertions.assertTrue(matchingReleaseIdsOr.contains(releaseId1));
        Assertions.assertTrue(matchingReleaseIdsOr.contains(releaseId2));

        // Search for tag2 and tag4 with matchAll true (AND semantics)
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(Set.of("tag2", "tag4"), true);
        Assertions.assertEquals(1, matchingReleaseIdsAnd.size());
        Assertions.assertTrue(matchingReleaseIdsAnd.contains(releaseId3));

        // Search for tag5 which does not exist
        List<String> matchingReleaseIdsNonexistent = Main.apiSearchByAudience(Set.of("tag5"), false);
        Assertions.assertEquals(0, matchingReleaseIdsNonexistent.size());
    }
}