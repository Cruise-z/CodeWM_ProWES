import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${headline}! This is a ${body} from ${contact}. Custom: ${customKey}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customKey", "customValue");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, new HashSet<>(Set.of("tag1", "tag2")));
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Test Headline! This is a Test Body from Test Contact. Custom: customValue", renderedText);
    }

    @Test
    public void testLifecycleTransitionsAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${headline}! This is a ${body} from ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, new HashSet<>(Set.of("tag1")));
        assertNotNull(releaseId);

        // Initial version
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Second version
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Submit
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Cannot update after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello, ${headline}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", customFields, templateId, new HashSet<>(Set.of("tag1", "tag2")));
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", customFields, templateId, new HashSet<>(Set.of("tag2", "tag3")));
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", customFields, templateId, new HashSet<>(Set.of("tag3")));
        assertNotNull(releaseId3);

        // OR search
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1")), false);
        assertTrue(orResults.contains(releaseId1));
        assertFalse(orResults.contains(releaseId2));
        assertFalse(orResults.contains(releaseId3));

        orResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag2")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertFalse(orResults.contains(releaseId3));

        orResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag3")), false);
        assertFalse(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));

        orResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertTrue(orResults.contains(releaseId3));

        // AND search
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), true);
        assertTrue(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId2));
        assertFalse(andResults.contains(releaseId3));

        andResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag2", "tag3")), true);
        assertTrue(andResults.contains(releaseId2));
        assertFalse(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId3));

        andResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag3")), true);
        assertFalse(andResults.contains(releaseId1));
        assertTrue(andResults.contains(releaseId2));
        assertTrue(andResults.contains(releaseId3));

        andResults = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag3")), true);
        assertFalse(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId2));
        assertFalse(andResults.contains(releaseId3));
    }
}