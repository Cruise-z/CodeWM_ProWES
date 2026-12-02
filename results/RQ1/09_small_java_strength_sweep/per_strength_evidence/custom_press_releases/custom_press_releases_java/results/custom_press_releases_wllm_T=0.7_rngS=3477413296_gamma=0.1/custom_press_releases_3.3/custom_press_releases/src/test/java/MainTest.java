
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
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} Contact: {contact}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testUpdateFieldAndLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} Contact: {contact}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField", "Updated Custom Value");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 4);

        // Lifecycle transitions
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} Contact: {contact}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Example Headline, Example Body Contact: contact@example.com");
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} Contact: {contact}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("customField", "customValue1");
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");

        String releaseId1 = Main.apiCreateRelease("Example Headline1", "Example Body1", "contact@example.com", customFields1, templateId, tags1);
        assertNotNullNorEmpty(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("customField", "customValue2");
        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceB");
        tags2.add("audienceC");

        String releaseId2 = Main.apiCreateRelease("Example Headline2", "Example Body2", "contact@example.com", customFields2, templateId, tags2);
        assertNotNullNorEmpty(releaseId2);

        // Search with matchAll=false (OR)
        List<String> orResults = Main.apiSearchByAudience(tags1, false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));

        // Search with matchAll=true (AND)
        List<String> andResults = Main.apiSearchByAudience(tags1, true);
        assertTrue(andResults.contains(releaseId1));
        assertTrue(!andResults.contains(releaseId2));
    }

    private void assertNotNullNorEmpty(String value) {
        assertNotNull(value);
        assertTrue(!value.isEmpty());
    }

    private void assertNotNull(Object value) {
        if (value == null) {
            throw new AssertionError("Expected object to be not null");
        }
    }
}