
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    public void setUp() {
        // Bootstrap the application and reset the in-memory store before each test
        Main.main(new String[]{});
    }

    @Test
    public void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Template Name", "Content: {{headline}} {{body}} {{contact}} {{custom_field}}");
        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());
    }

    @Test
    public void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Content: {{headline}} {{body}} {{contact}} {{custom_field}}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "custom_value");

        String releaseId = Main.apiCreateRelease(
            "Headline Sample",
            "Body Text Example",
            "Contact Info",
            customFields,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag2"))
        );

        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Template Name", "Content: {{headline}} {{body}} {{contact}} {{custom_field}}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "custom_value");

        String releaseId = Main.apiCreateRelease(
            "Headline Sample",
            "Body Text Example",
            "Contact Info",
            customFields,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag2"))
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Content: Headline Sample Body Text Example Contact Info custom_value";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Template Name", "Content: {{headline}} {{body}} {{contact}} {{custom_field}}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "custom_value");

        String releaseId = Main.apiCreateRelease(
            "Headline Sample",
            "Body Text Example",
            "Contact Info",
            customFields,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag2"))
        );

        // Update the body and check the state transition
        Main.apiUpdateField(releaseId, "body", "Updated Body Content");
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Content: Headline Sample Updated Body Content Contact Info custom_value";
        assertEquals(expectedText, renderedText);

        // Check version increment
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Check that update is rejected when in PUBLISHED state
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Another Update"));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "Content: {{headline}} {{body}} {{contact}} {{custom_field}}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "custom_value");

        String releaseId = Main.apiCreateRelease(
            "Headline Sample",
            "Body Text Example",
            "Contact Info",
            customFields,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag2"))
        );

        // Check that can move from DRAFT to REVIEW
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals(Main.State.REVIEW.name(), stateAfterSubmit);

        // Check that can move from REVIEW to PUBLISHED
        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), stateAfterPublish);

        // Check that further transitions should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Cannot publish again once PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));   // Cannot re-submit after submitting
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId1 = Main.apiCreateTemplate("Template Name 1", "Content: {{headline}} {{body}} {{contact}} {{custom_field}}");
        String templateId2 = Main.apiCreateTemplate("Template Name 2", "Content: {{headline}} {{body}} {{contact}} {{custom_field}}");

        Map<String, String> customFieldsRelease1 = new HashMap<>();
        customFieldsRelease1.put("custom_field", "custom_value_1");

        String releaseId1 = Main.apiCreateRelease(
            "Headline Sample 1",
            "Body Text Example 1",
            "Contact Info 1",
            customFieldsRelease1,
            templateId1,
            new HashSet<>(Arrays.asList("tag_a", "tag_b"))
        );

        Map<String, String> customFieldsRelease2 = new HashMap<>();
        customFieldsRelease2.put("custom_field", "custom_value_2");

        String releaseId2 = Main.apiCreateRelease(
            "Headline Sample 2",
            "Body Text Example 2",
            "Contact Info 2",
            customFieldsRelease2,
            templateId2,
            new HashSet<>(Arrays.asList("tag_a", "tag_c"))
        );

        // AND (match all) search: releases with both tags "tag_a" and "tag_c"
        List<String> matchesAndSemantic = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag_a", "tag_c")), true);
        assertEquals(Collections.singletonList(releaseId2), matchesAndSemantic);

        // OR (match any) search: releases with tags "tag_a" and "tag_c", "tag_a" and "tag_b"
        List<String> matchesOrSemantic = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("tag_a", "tag_c")), false);
        assertEquals(Arrays.asList(releaseId1, releaseId2), matchesOrSemantic);
    }

    @Test
    public void testApiCreateInvalidRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Content: {{headline}} {{body}} {{contact}} {{custom_field}}");

        // Trying to create a release without any fields set (headline=null)
        assertThrows(
            IllegalArgumentException.class,
            () -> Main.apiCreateRelease(null, "Valid Body", "Valid Contact", Collections.emptyMap(), templateId, new HashSet<>())
        );

        // Trying to create a release without any fields set (headline.isBlank)
        assertThrows(
            IllegalArgumentException.class,
            () -> Main.apiCreateRelease("  ", "Valid Body", "Valid Contact", Collections.emptyMap(), templateId, new HashSet<>())
        );
    }

    @Test
    public void testApiUnknownPlaceholders() {
        String templateId = Main.apiCreateTemplate("Template Name", "Content: {{headline}} {{unknown_placeholder}} {{contact}} {{custom_field}}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom_field", "custom_value");

        String releaseId = Main.apiCreateRelease(
            "Headline Sample",
            "Body Text Example",
            "Contact Info",
            customFields,
            templateId,
            new HashSet<>(Arrays.asList("tag1", "tag2"))
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Content: Headline Sample {{unknown_placeholder}} Contact Info custom_value";
        assertEquals(expectedText, renderedText); // Verify that unknown placeholders remain unchanged
    }
}