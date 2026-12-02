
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
        String templateId = Main.apiCreateTemplate("Basic Template", "$HEADLINE$\n$body\n$CONTACT$");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("FIELD1", "Value1");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testUpdateFieldAndLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Basic Template", "$HEADLINE$\n$body\n$CONTACT$");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("FIELD1", "Value1");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 1);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 2);

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testRenderingAndVersioning() {
        String templateId = Main.apiCreateTemplate("Basic Template", "$HEADLINE$\n$body\n$CONTACT$\n$FIELD1$");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("FIELD1", "Value1");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "example@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Example Headline\nExample Body\nexample@example.com\nValue1");

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Updated Headline\nExample Body\nexample@example.com\nValue1");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 2);

        assertTrue(versions.contains(1));
        assertTrue(versions.contains(2));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Basic Template", "$HEADLINE$\n$body\n$CONTACT$");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        String releaseId1 = Main.apiCreateRelease("Example Headline 1", "Example Body 1", "example1@example.com", customFields, templateId, tags1);
        assertNotNullNorEmpty(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");

        String releaseId2 = Main.apiCreateRelease("Example Headline 2", "Example Body 2", "example2@example.com", customFields, templateId, tags2);
        assertNotNullNorEmpty(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("audience4");

        String releaseId3 = Main.apiCreateRelease("Example Headline 3", "Example Body 3", "example3@example.com", customFields, templateId, tags3);
        assertNotNullNorEmpty(releaseId3);

        List<String> matchesOr = Main.apiSearchByAudience(tags1, false);
        assertEquals(matchesOr.size(), 2);
        assertTrue(matchesOr.contains(releaseId1));
        assertTrue(matchesOr.contains(releaseId2));

        List<String> matchesAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(matchesAnd.size(), 1);
        assertTrue(matchesAnd.contains(releaseId1));

        matchesAnd = Main.apiSearchByAudience(tags3, true);
        assertEquals(matchesAnd.size(), 1);
        assertTrue(matchesAnd.contains(releaseId3));
    }

    private void assertNotNullNorEmpty(String value) {
        assertNotNull(value);
        assertFalse(value.isEmpty());
    }

    private void assertNotNull(String value) {
        assert value != null : "Expected non-null value";
    }

    private void assertFalse(boolean condition) {
        assert !condition : "Expected false condition";
    }
}