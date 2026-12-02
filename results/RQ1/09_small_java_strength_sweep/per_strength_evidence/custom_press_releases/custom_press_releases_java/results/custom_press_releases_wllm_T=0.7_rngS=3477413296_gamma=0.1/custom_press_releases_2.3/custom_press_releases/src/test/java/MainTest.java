
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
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
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Example Headline\nExample Body\nContact: example@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        String releaseId1 = Main.apiCreateRelease("Example Headline1", "Example Body1", "example1@example.com", customFields, templateId, tags1);
        assertNotNullOrEmpty(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");

        String releaseId2 = Main.apiCreateRelease("Example Headline2", "Example Body2", "example2@example.com", customFields, templateId, tags2);
        assertNotNullOrEmpty(releaseId2);

        List<String> resultsOr = Main.apiSearchByAudience(Set.of("audience1"), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("audience1", "audience2"), true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertTrue(!resultsAnd.contains(releaseId2));

        List<String> resultsNone = Main.apiSearchByAudience(Set.of("audience4"), false);
        assertTrue(resultsNone.isEmpty());
    }

    private void assertNotNullOrEmpty(String value) {
        assertNotNull(value);
        assertFalse(value.isEmpty());
    }

    private void assertNotNull(String value) {
        if (value == null) {
            throw new AssertionError("Expected non-null value, but got null.");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Expected false, but was true.");
        }
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected true, but was false.");
        }
    }
}