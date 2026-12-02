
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

        assertEquals(Main.Draft.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} Contact: {contact}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        List<Integer> initialVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, initialVersions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> updatedVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, updatedVersions.size());

        Main.apiUpdateField(releaseId, "customField", "Updated Custom Value");
        List<Integer> finalVersions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, finalVersions.size());
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} Contact: {contact}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags);
        assertNotNullNorEmpty(releaseId);

        assertEquals(Main.Draft.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(Main.Review.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.Published.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testRendering() {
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
        assertEquals("Hello Example Headline, Example Body Contact: contact@example.com", renderedText);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        String updatedRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Updated Headline, Example Body Contact: contact@example.com", updatedRenderedText);
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {headline}, {body} Contact: {contact}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags1 = new HashSet<>();
        tags1.add("audienceA");
        tags1.add("audienceB");

        Set<String> tags2 = new HashSet<>();
        tags2.add("audienceB");
        tags2.add("audienceC");

        String releaseId1 = Main.apiCreateRelease("Example Headline", "Example Body", "contact@example.com", customFields, templateId, tags1);
        assertNotNullNorEmpty(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Another Headline", "Another Body", "another_contact@example.com", customFields, templateId, tags2);
        assertNotNullNorEmpty(releaseId2);

        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(List.of("audienceA")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertEquals(2, orResults.size());

        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(List.of("audienceA", "audienceB")), true);
        assertTrue(andResults.contains(releaseId1));
        assertEquals(1, andResults.size());
    }

    private void assertNotNullNorEmpty(String value) {
        assertNotNullNorNull(value);
        assertNotNullNorBlank(value);
    }

    private void assertNotNullNorNull(String value) {
        if (value == null) {
            throw new AssertionError("Expected value to be not null");
        }
    }

    private void assertNotNullNorBlank(String value) {
        if (value.trim().isEmpty()) {
            throw new AssertionError("Expected value to be not blank");
        }
    }
}