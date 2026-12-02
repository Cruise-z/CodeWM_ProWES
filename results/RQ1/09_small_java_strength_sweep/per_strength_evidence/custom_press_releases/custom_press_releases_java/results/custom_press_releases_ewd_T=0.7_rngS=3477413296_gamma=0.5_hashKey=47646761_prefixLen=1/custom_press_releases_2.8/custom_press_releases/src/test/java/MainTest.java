
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Assertions.assertNotNull(templateId);
        Assertions.assertTrue(Main.store.templates.containsKey(templateId));
    }

    @Test
    public void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>(Collections.singleton("TagA"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        Assertions.assertNotNull(releaseId);
        Assertions.assertTrue(Main.store.releases.containsKey(releaseId));
        Assertions.assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testFieldUpdateAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Collections.singleton("TagA"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        List<Integer> initialVersions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(1, initialVersions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> updatedVersions = Main.apiGetVersionNumbers(releaseId);
        Assertions.assertEquals(2, updatedVersions.size());
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Collections.singleton("TagA"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        Assertions.assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        Assertions.assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        Assertions.assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleTransitionsInvalid() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Collections.singleton("TagA"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        Assertions.assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));

        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Assertions.assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        Assertions.assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));

        Assertions.assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        Assertions.assertEquals(State.REVIEW.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>(Collections.singleton("TagA"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);

        Assertions.assertEquals("Test Headline\nTest Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testUnknownPlaceholders() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\n{unknown}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Collections.singleton("TagA"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);

        Assertions.assertEquals("Test Headline\nTest Body\nContact: Test Contact\n{unknown}", renderedText);
    }

    @Test
    public void testSearchByAudienceAnd() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(Arrays.asList("TagA", "TagB"));
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(Arrays.asList("TagA", "TagC"));
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2", customFields2, templateId, tags2);

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("TagA", "TagB")), true);
        Assertions.assertEquals(1, matchingReleasesAnd.size());
        Assertions.assertTrue(matchingReleasesAnd.contains(releaseId1));

        List<String> matchingReleasesOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("TagA", "TagB")), false);
        Assertions.assertEquals(2, matchingReleasesOr.size());
        Assertions.assertTrue(matchingReleasesOr.contains(releaseId1));
        Assertions.assertTrue(matchingReleasesOr.contains(releaseId2));
    }
}