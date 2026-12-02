import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateAndReleaseCreation() {
        String templateName = "Test Template";
        String templateText = "Hello ${headline}, this is a ${body} from ${contact}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");

        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";

        Set<String> tags = new HashSet<>();
        tags.add("testTag1");
        tags.add("testTag2");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", new HashMap<>(), templateId, new HashSet<>());

        // Update field should be allowed in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit should change state to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should change state to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Further updates should be rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, this is a ${body} from ${contact}.");
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, new HashSet<>());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, this is a Test Body from Test Contact.", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", new HashMap<>(), templateId, tags3);

        // Test OR search (matchAny)
        List<String> resultOr = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));
        assertFalse(resultOr.contains(releaseId3));

        // Test AND search (matchAll)
        List<String> resultAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertTrue(resultAnd.contains(releaseId1));
        assertFalse(resultAnd.contains(releaseId2));
        assertFalse(resultAnd.contains(releaseId3));
    }
}