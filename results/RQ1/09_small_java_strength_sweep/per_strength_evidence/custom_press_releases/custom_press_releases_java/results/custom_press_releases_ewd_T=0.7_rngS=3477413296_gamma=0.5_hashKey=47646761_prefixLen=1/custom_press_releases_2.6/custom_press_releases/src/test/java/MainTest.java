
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
        String templateText = "Hello {headline}, {body}. Contact us at {contact} or {email}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        String headline = "Welcome!";
        String body = "This is a sample press release.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("email", "support@example.com");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());
    }

    @Test
    public void testRenderingPlainText() {
        String templateName = "Test Template";
        String templateText = "Hello {headline}, {body}. Contact us at {contact} or {email}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        String headline = "Welcome!";
        String body = "This is a sample press release.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("email", "support@example.com");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome!, This is a sample press release. Contact us at info@example.com or support@example.com.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateName = "Test Template";
        String templateText = "Hello {headline}, {body}. Contact us at {contact} or {email}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        String headline = "Welcome!";
        String body = "This is a sample press release.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("email", "support@example.com");
        Set<String> tags = new HashSet<>();
        tags.add("announcement");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateName = "Test Template";
        String templateText = "Hello {headline}, {body}. Contact us at {contact} or {email}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        assertNotNull(templateId);
        assertFalse(templateId.isEmpty());

        String headline1 = "Welcome!";
        String body1 = "This is a sample press release.";
        String contact1 = "info@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("email", "support@example.com");
        Set<String> tags1 = new HashSet<>();
        tags1.add("announcement");

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);
        assertNotNull(releaseId1);
        assertFalse(releaseId1.isEmpty());

        String headline2 = "Event Reminder!";
        String body2 = "Don't forget our event tomorrow.";
        String contact2 = "event@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("email", "event-support@example.com");
        Set<String> tags2 = new HashSet<>();
        tags2.add("event");
        tags2.add("reminder");

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);
        assertNotNull(releaseId2);
        assertFalse(releaseId2.isEmpty());

        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("announcement");

        List<String> results1 = Main.apiSearchByAudience(searchTags1, true);
        assertEquals(1, results1.size());
        assertEquals(releaseId1, results1.get(0));

        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("event");
        searchTags2.add("reminder");

        List<String> results2 = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(1, results2.size());
        assertEquals(releaseId2, results2.get(0));

        List<String> results3 = Main.apiSearchByAudience(searchTags2, false);
        assertEquals(2, results3.size());
        assertTrue(results3.contains(releaseId2));
        assertTrue(results3.contains(releaseId1));
    }
}