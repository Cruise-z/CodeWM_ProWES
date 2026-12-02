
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
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullOrEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Initial Headline\nInitial Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullOrEmpty(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullOrEmpty(releaseId);

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("customField", "customValue1");
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                customFields1,
                templateId,
                tags1
        );
        assertNotNullOrEmpty(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("customField", "customValue2");
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                customFields2,
                templateId,
                tags2
        );
        assertNotNullOrEmpty(releaseId2);

        List<String> orSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("audience1")), false);
        assertTrue(orSearchResult.contains(releaseId1));
        assertTrue(orSearchResult.contains(releaseId2)); // audience2 is common

        List<String> andSearchResult = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience2")), true);
        assertTrue(andSearchResult.contains(releaseId1));
        assertTrue(!andSearchResult.contains(releaseId2)); // releaseId2 does not have both tags
    }

    private void assertNotNullOrEmpty(String str) {
        assertNotNull(str);
        assertTrue(!str.isEmpty(), "String should not be empty");
    }

    private void assertNotNull(Object obj) {
        assert obj != null : "Object should not be null";
    }
}