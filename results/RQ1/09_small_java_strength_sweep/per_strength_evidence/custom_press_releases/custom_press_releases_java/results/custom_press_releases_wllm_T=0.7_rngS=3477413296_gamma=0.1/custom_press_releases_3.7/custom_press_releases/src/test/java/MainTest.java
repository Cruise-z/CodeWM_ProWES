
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
        String templateId = Main.apiCreateTemplate("Basic Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Our First Release Headline",
                "Detailed body describing the first release.",
                "+1234567890",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNullNorEmpty(releaseId);
    }

    @Test
    public void testRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Our First Release Headline",
                "Detailed body describing the first release.",
                "+1234567890",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNullNorEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Our First Release Headline - Detailed body describing the first release. - Contact: +1234567890 - CustomField: Value1", renderedText);
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Our First Release Headline",
                "Detailed body describing the first release.",
                "+1234567890",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNullNorEmpty(releaseId);

        // Update Field
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "customField", "UpdatedValue");

        // Verify State Transitions
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify Rejection of Further Updates
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Our First Release Headline",
                "Detailed body describing the first release.",
                "+1234567890",
                customFields,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNullNorEmpty(releaseId);

        // Verify Initial Version
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update Field
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");

        // Verify New Version
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{{headline}} - {{body}} - Contact: {{contact}} - CustomField: {{customField}}");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("customField", "Value1");

        String releaseId1 = Main.apiCreateRelease(
                "Our First Release Headline",
                "Detailed body describing the first release.",
                "+1234567890",
                customFields1,
                templateId,
                Set.of("audience1", "audience2")
        );
        assertNotNullNorEmpty(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("customField", "Value2");

        String releaseId2 = Main.apiCreateRelease(
                "Our Second Release Headline",
                "Detailed body describing the second release.",
                "+0987654321",
                customFields2,
                templateId,
                Set.of("audience2", "audience3")
        );
        assertNotNullNorEmpty(releaseId2);

        // Search for single tag
        List<String> matches = Main.apiSearchByAudience(Set.of("audience1"), false);
        assertTrue(matches.contains(releaseId1));

        // Search for multiple tags with matchAll=false (OR)
        matches = Main.apiSearchByAudience(Set.of("audience1", "audience3"), false);
        assertTrue(matches.contains(releaseId1));
        assertTrue(matches.contains(releaseId2));

        // Search for multiple tags with matchAll=true (AND)
        matches = Main.apiSearchByAudience(Set.of("audience1", "audience3"), true);
        assertTrue(matches.isEmpty());

        matches = Main.apiSearchByAudience(Set.of("audience2"), false);
        assertTrue(matches.contains(releaseId1));
        assertTrue(matches.contains(releaseId2));
    }

    private void assertNotNullNorEmpty(String value) {
        assertNotNullNorNull(value);
        assertTrue(!value.isEmpty(), "Value should not be empty");
    }

    private void assertNotNullNorNull(Object value) {
        assertNotNull(value);
    }

    private void assertNotNull(Object value) {
        if (value == null) {
            throw new AssertionError("Expected value to be not null");
        }
    }
}