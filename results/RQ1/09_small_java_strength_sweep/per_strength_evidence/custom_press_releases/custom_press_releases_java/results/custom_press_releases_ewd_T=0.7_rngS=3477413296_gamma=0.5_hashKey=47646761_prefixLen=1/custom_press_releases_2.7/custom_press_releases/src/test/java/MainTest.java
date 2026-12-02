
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
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>(Collections.singleton("audience1"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        Assertions.assertNotNull(releaseId);
        Assertions.assertTrue(Main.store.releases.containsKey(releaseId));

        Main.Release release = Main.store.releases.get(releaseId);
        Assertions.assertEquals(1, release.versions.size());
    }

    @Test
    public void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>(Collections.singleton("audience1"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);

        Assertions.assertEquals("Test Headline\nTest Body\nContact: test@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Collections.singleton("audience1"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        Assertions.assertEquals(Main.State.DRAFT.name(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        Assertions.assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        Assertions.assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Collections.singleton("audience1"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        Assertions.assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Assertions.assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Assertions.assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(Set.of("audience1", "audience2"));

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(Set.of("audience2"));

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test@example.com", customFields2, templateId, tags2);

        List<String> matchesAnd = Main.apiSearchByAudience(tags1, true);
        Assertions.assertTrue(matchesAnd.contains(releaseId1));
        Assertions.assertFalse(matchesAnd.contains(releaseId2));

        List<String> matchesOr = Main.apiSearchByAudience(tags2, false);
        Assertions.assertTrue(matchesOr.contains(releaseId1));
        Assertions.assertTrue(matchesOr.contains(releaseId2));
    }

    @Test
    public void testFieldUpdateValidation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(Collections.singleton("audience1"));

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));

        Assertions.assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "headline", "Valid Headline"));
    }
}