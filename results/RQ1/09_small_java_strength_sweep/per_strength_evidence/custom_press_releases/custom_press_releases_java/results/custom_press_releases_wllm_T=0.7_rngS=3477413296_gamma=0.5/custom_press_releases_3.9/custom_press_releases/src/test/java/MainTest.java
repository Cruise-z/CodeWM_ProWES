import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        assertEquals("TEMPLATE-1", templateId);
    }

    @Test
    public void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");
        customFields.put("ADDRESS", "123 Main St");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>(Arrays.asList("tag1", "tag2")));

        assertEquals("RELEASE-1", releaseId);
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");
        customFields.put("ADDRESS", "123 Main St");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>(Arrays.asList("tag1")));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe!", renderedText);
    }

    @Test
    public void testApiRenderUnknownPlaceholder() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {UNKNOWN_PLACEHOLDER}!");
        Map<String, String> customFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello {UNKNOWN_PLACEHOLDER}!", renderedText); // Placeholder remains unchanged
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("RELEASE-1-v2", getLatestReleaseVersionId(releaseId)); // Version number check

        Main.apiUpdateField(releaseId, "custom", "NewCustomField");
        assertEquals("RELEASE-1-v3", getLatestReleaseVersionId(releaseId)); // Version number check after custom field update
    }

    @Test
    public void testApiUpdateFieldInReviewState() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>());

        Main.apiSubmit(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline In Review");
        assertEquals("RELEASE-1-v2", getLatestReleaseVersionId(releaseId)); // Version number check after update in REVIEW
    }

    @Test
    public void testApiUpdateFieldInPublishedStateFails() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>());

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline In Published"));
        assertEquals("RELEASE-1-v2", getLatestReleaseVersionId(releaseId)); // Version number remains same after failed attempt
    }

    @Test
    public void testApiSubmitTransitionStates() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>());

        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testApiPublishInvalidTransitionFails() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>());

        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId)); // Cannot publish from DRAFT directly
    }

    @Test
    public void testApiPublishInvalidFromReviewToOtherStateFails() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>());

        Main.apiPublish(releaseId); // This should throw an IllegalArgumentException as we should first call submit
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId)); // State remains DRAFT after failed attempt
    }

    @Test
    public void testApiGetVersionNumbers() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "john.doe@example.com",
                customFields, templateId, new HashSet<>());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline Once");
        Main.apiUpdateField(releaseId, "headline", "Updated Headline Twice");
        Main.apiUpdateField(releaseId, "headline", "Updated Headline Thrice");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(Arrays.asList(1, 2, 3, 4).containsAll(versionNumbers));
    }

    @Test
    public void testApiSearchByAudienceWithMatchAll() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId1 = Main.apiCreateRelease("Release Headline1", "Release Body1", "john.doe@example.com",
                customFields, templateId, new HashSet<>(Arrays.asList("tag1")));

        String releaseId2 = Main.apiCreateRelease("Release Headline2", "Release Body2", "john.doe@example.com",
                customFields, templateId, new HashSet<>(Arrays.asList("tag1", "tag2")));

        String releaseId3 = Main.apiCreateRelease("Release Headline3", "Release Body3", "john.doe@example.com",
                customFields, templateId, new HashSet<>(Arrays.asList("tag2")));

        List<String> results = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1")), true);
        assertTrue(results.containsAll(Arrays.asList(releaseId1)));
        assertFalse(results.containsAll(Arrays.asList(releaseId2, releaseId3))); // tag2 alone does not match
    }

    @Test
    public void testApiSearchByAudienceWithoutMatchAll() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello {NAME}!");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "John Doe");

        String releaseId1 = Main.apiCreateRelease("Release Headline1", "Release Body1", "john.doe@example.com",
                customFields, templateId, new HashSet<>(Arrays.asList("tag1")));

        String releaseId2 = Main.apiCreateRelease("Release Headline2", "Release Body2", "john.doe@example.com",
                customFields, templateId, new HashSet<>(Arrays.asList("tag1", "tag2")));

        String releaseId3 = Main.apiCreateRelease("Release Headline3", "Release Body3", "john.doe@example.com",
                customFields, templateId, new HashSet<>(Arrays.asList("tag2")));

        List<String> results = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag1")), false);

        assertTrue(results.containsAll(Arrays.asList(releaseId1, releaseId2)));
        assertFalse(results.containsAll(Arrays.asList(releaseId3))); // tag3 alone does not match
    }

    private String getLatestReleaseVersionId(String releaseId) {
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        return "RELEASE-" + releaseId.substring(7) + "-v" + versionNumbers.get(versionNumbers.size() - 1);
    }
}