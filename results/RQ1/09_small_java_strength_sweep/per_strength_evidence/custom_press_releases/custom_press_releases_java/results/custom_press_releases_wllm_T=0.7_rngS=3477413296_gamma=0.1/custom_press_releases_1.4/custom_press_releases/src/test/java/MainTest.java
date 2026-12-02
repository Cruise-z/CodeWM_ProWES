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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} release.");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("type", "major");

        Set<String> tags = new HashSet<>();
        tags.add("beta");
        tags.add("internal");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "alice@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndSnapshotVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} release.");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");
        customFields.put("type", "minor");

        Set<String> tags = new HashSet<>();
        tags.add("alpha");
        tags.add("external");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "bob@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        Main.apiUpdateField(releaseId, "contact", "updated.bob@example.com");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} release.");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Charlie");
        customFields.put("type", "patch");

        Set<String> tags = new HashSet<>();
        tags.add("stable");
        tags.add("external");

        String releaseId = Main.apiCreateRelease("Patch Release", "Patch details", "charlie@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} release.");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "David");
        customFields1.put("type", "major");

        Set<String> tags1 = new HashSet<>();
        tags1.add("beta");
        tags1.add("internal");

        String releaseId1 = Main.apiCreateRelease("Major Release", "Major details", "david@example.com", customFields1, templateId, tags1);
        assertNotNullOrEmpty(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Eve");
        customFields2.put("type", "minor");

        Set<String> tags2 = new HashSet<>();
        tags2.add("alpha");
        tags2.add("external");

        String releaseId2 = Main.apiCreateRelease("Minor Release", "Minor details", "eve@example.com", customFields2, templateId, tags2);
        assertNotNullOrEmpty(releaseId2);

        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("beta");
        searchTags1.add("internal");

        List<String> results1 = Main.apiSearchByAudience(searchTags1, true);
        assertTrue(results1.contains(releaseId1));
        assertEquals(1, results1.size());

        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("alpha");
        searchTags2.add("external");

        List<String> results2 = Main.apiSearchByAudience(searchTags2, true);
        assertTrue(results2.contains(releaseId2));
        assertEquals(1, results2.size());

        Set<String> searchTags3 = new HashSet<>();
        searchTags3.add("alpha");
        searchTags3.add("beta");

        List<String> results3 = Main.apiSearchByAudience(searchTags3, false);
        assertTrue(results3.contains(releaseId1));
        assertTrue(results3.contains(releaseId2));
        assertEquals(2, results3.size());
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {{name}}, this is a {{type}} release.");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Frank");
        customFields.put("type", "patch");

        Set<String> tags = new HashSet<>();
        tags.add("stable");
        tags.add("external");

        String releaseId = Main.apiCreateRelease("Patch Release", "Patch details", "frank@example.com", customFields, templateId, tags);
        assertNotNullOrEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Frank, this is a patch release.", renderedText);
    }

    private void assertNotNullOrEmpty(String value) {
        assert value != null && !value.isEmpty() : "Value cannot be null or empty";
    }
}