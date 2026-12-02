import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);
        assertEquals("1", templateId);  // First template created, ID should be "1"
    }

    @Test
    public void testReleaseCreationAndRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");

        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the release.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertEquals("1", releaseId);  // First release created, ID should be "1"

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nThis is the body of the release.\nContact: contact@example.com", renderedText);

        // Test with an unknown placeholder
        String modifiedTemplateId = Main.apiCreateTemplate("Test Template 2", "{unknownPlaceholder}\n{customField}");
        String modifiedReleaseId = Main.apiCreateRelease("Test Headline 2", "This is the body of the release 2.", "contact2@example.com", customFields, modifiedTemplateId, tags);
        String modifiedRenderedText = Main.apiRenderPlainText(modifiedReleaseId);
        assertEquals("{unknownPlaceholder}\nCustom Value", modifiedRenderedText);  // Unknown placeholder should remain unchanged
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();

        String releaseId = Main.apiCreateRelease("Test Headline", "This is the body of the release.", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertEquals("1", releaseId);  // First release created, ID should be "1"

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(1, versions.get(0).intValue());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(2, versions.get(1).intValue());

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Try Update"));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tech");
        tags1.add("news");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "This is the body of the release 1.", "contact1@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("sports");
        tags2.add("entertainment");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "This is the body of the release 2.", "contact2@example.com", customFields2, templateId, tags2);

        List<String> matchingIdsAnd = Main.apiSearchByAudience(tags1, true);
        assertEquals(1, matchingIdsAnd.size());
        assertEquals(releaseId1, matchingIdsAnd.get(0));

        List<String> matchingIdsOr = Main.apiSearchByAudience(tags2, false);
        assertEquals(2, matchingIdsOr.size());
        assertTrue(matchingIdsOr.contains(releaseId2));
        assertTrue(matchingIdsOr.contains(releaseId2) || matchingIdsOr.contains(releaseId2));

        List<String> matchingIdsEmptyCriteria = Main.apiSearchByAudience(Collections.emptySet(), true);
        assertEquals(2, matchingIdsEmptyCriteria.size());
        assertTrue(matchingIdsEmptyCriteria.contains(releaseId1));
        assertTrue(matchingIdsEmptyCriteria.contains(releaseId2));
    }
}