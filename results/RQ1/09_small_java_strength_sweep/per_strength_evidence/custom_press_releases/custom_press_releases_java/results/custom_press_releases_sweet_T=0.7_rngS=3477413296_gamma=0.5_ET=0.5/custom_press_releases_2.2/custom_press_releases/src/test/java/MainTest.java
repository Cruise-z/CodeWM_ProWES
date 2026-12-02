import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is the {body}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialField", "Special Value");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is the {body}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialField", "Special Value");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 3); // Initial creation and two updates

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is the {body}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialField", "Special Value");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2", customFields, templateId, tags2);
        assertNotNull(releaseId2);

        // AND search
        List<String> andResults = Main.apiSearchByAudience(tags1, true);
        assertEquals(andResults.size(), 1);
        assertTrue(andResults.contains(releaseId1));

        // OR search
        List<String> orResults = Main.apiSearchByAudience(tags2, false);
        assertEquals(orResults.size(), 2);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, this is the {body}. Contact us at {contact} or via {specialField}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialField", "Special Value");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Test Headline, this is the Test Body. Contact us at Test Contact or via Special Value.");
    }

    @Test
    public void testFieldValidation() {
        Map<String, String> customFields = new HashMap<>();
        customFields.put("specialField", "Special Value");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        // Empty headline
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Test Body", "Test Contact", customFields, "TEMPLATE-1", tags));

        // Empty body
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Test Headline", "", "Test Contact", customFields, "TEMPLATE-1", tags));

        // Empty contact
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Test Headline", "Test Body", "", customFields, "TEMPLATE-1", tags));
    }
}