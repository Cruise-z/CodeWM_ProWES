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
        // Initialize and reset in-memory store before each test
        Main.main(new String[]{});
    }

    @Test
    void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Template Name", "Template {headline} {body} {contact}");
        assertEquals("T1", templateId);
    }

    @Test
    void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Template {headline} {body} {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "Release Contact", customFields, templateId, Set.of("tag1", "tag2"));
        assertEquals("R1", releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);
    }

    @Test
    void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Template Name", "Template {headline} {body} {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "Release Contact", customFields, templateId, Set.of("tag1", "tag2"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Template Release Headline Release Body Release Contact", renderedText);
    }

    @Test
    void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Template Name", "Template {headline} {body} {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "Release Contact", customFields, templateId, Set.of("tag1", "tag2"));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "custom1", "Updated Value1");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Template Updated Headline Updated Body Updated Contact", renderedText);
    }

    @Test
    void testApiSubmitAndPublish() {
        String templateId = Main.apiCreateTemplate("Template Name", "Template {headline} {body} {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");

        String releaseId = Main.apiCreateRelease("Release Headline", "Release Body", "Release Contact", customFields, templateId, Set.of("tag1", "tag2"));

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "Template {headline} {body} {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");

        String releaseId1 = Main.apiCreateRelease("Release Headline1", "Release Body1", "Release Contact1", customFields, templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Release Headline2", "Release Body2", "Release Contact2", customFields, templateId, Set.of("tag2", "tag3"));

        List<String> resultsOR = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertEquals(Set.of(releaseId1, releaseId2), new HashSet<>(resultsOR));

        List<String> resultsAND = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(Set.of(releaseId1), new HashSet<>(resultsAND));

        List<String> resultsNone = Main.apiSearchByAudience(Set.of("tag4"), false);
        assertEquals(Set.of(), new HashSet<>(resultsNone));
    }
}