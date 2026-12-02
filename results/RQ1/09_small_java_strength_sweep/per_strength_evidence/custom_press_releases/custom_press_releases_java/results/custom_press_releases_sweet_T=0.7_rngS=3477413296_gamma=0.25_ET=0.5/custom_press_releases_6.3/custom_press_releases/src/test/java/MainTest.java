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
    public void testInitializationViaMain() {
        Main.main(new String[]{});
        // No assertions needed to check the setup was clean due to setup method.
    }

    @Test
    public void testApiCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("exampleField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("java");

        String releaseId = Main.apiCreateRelease("Initial Headline", "First body text.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testApiCreateAndGetVersionNumbers() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "First body text.", "contact@example.com", customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated body text.");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "First body text.", "contact@example.com", customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        // Check initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Trying to submit a PUBlISHED release should fail
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));

        // Trying to submit a PUBlISHED release should fail
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Trying to update a PUBlISHED release should fail
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "First body text.", "contact@example.com", customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline", renderedText);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline", renderedText);
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNull(templateId);

        Map<String, String> customFieldsRelease1 = new HashMap<>();
        Set<String> tagsRelease1 = new HashSet<>();
        tagsRelease1.add("tech");
        tagsRelease1.add("java");
        String releaseId1 = Main.apiCreateRelease("Initial Headline1", "First body text1.", "contact@example.com", customFieldsRelease1, templateId, tagsRelease1);
        assertNotNull(releaseId1);

        Map<String, String> customFieldsRelease2 = new HashMap<>();
        Set<String> tagsRelease2 = new HashSet<>();
        tagsRelease2.add("java");
        String releaseId2 = Main.apiCreateRelease("Initial Headline2", "First body text2.", "contact@example.com", customFieldsRelease2, templateId, tagsRelease2);
        assertNotNull(releaseId2);

        // Matching ALL tags "tech" and "java"
        List<String> matchesMatchAllTrue = Main.apiSearchByAudience(Set.of("tech", "java"), true);
        assertEquals(List.of(releaseId1), matchesMatchAllTrue);

        // Matching ANY/OPT tags "tech" or "java"
        List<String> matchesMatchAllFalse = Main.apiSearchByAudience(Set.of("tech", "java"), false);
        assertTrue(matchesMatchAllFalse.containsAll(List.of(releaseId1, releaseId2)));

        // Matching ALL tags "tech" and "not_exist" with nothing expected
        List<String> matchesNonExistingTag = Main.apiSearchByAudience(Set.of("tech", "not_exist"), true);
        assertFalse(matchesNonExistingTag.size() > 0);

        // Matching ANY/OPT tags "tech" and "not_exist" with "tech" releases only but present some
        List<String> matchesAnyExistentTags = Main.apiSearchByAudience(Set.of("tech", "not_exist"), false);
        assertFalse(matchesAnyExistentTags.size() == 0);
        assertTrue(matchesAnyExistentTags.containsAll(List.of(releaseId1)));
    }

    @Test
    public void testApiCreateAndGetTemplate() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNull(templateId);
    }

    @Test
    public void testApiCreateAndGetRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "First body text.", "contact@example.com", customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);
    }

    @Test
    public void testApiCreateAndGetVersionNumbersEdgeCase() {
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {headline}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "First body text.", "contact@example.com", customFields, templateId, new HashSet<>());
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline1");
        Main.apiUpdateField(releaseId, "headline", "Updated Headline2"); // No new state because no fields change here, hence snapshot only occurs when real change happens.

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }
}