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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");
        assertNotNull(templateId);
        assertEquals("1", templateId);
    }

    @Test
    public void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("key1", "value1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1", "tag2"));
        assertNotNull(releaseId);
        assertEquals("1", releaseId);

        assertEquals("Test Headline", Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    public void testVersioningAndUpdate() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("key1", "value1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, Set.of("tag1", "tag2"));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Invalid Update"));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("key1", "value1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, Set.of("tag1", "tag2"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline - Test Body - Test Contact", renderedText);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline - Test Body - Test Contact", renderedText);

        Main.apiUpdateField(releaseId, "contact", "{unknown} Placeholder");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline - Test Body - {unknown} Placeholder", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline} - {body} - {contact}");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("key1", "value1");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1", customFields1, templateId, Set.of("tag1", "tag2"));

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("key2", "value2");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2", customFields2, templateId, Set.of("tag2", "tag3"));

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId1, matchingReleasesAnd.get(0));

        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("tag1", "tag2"), false);
        assertEquals(2, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
    }
}