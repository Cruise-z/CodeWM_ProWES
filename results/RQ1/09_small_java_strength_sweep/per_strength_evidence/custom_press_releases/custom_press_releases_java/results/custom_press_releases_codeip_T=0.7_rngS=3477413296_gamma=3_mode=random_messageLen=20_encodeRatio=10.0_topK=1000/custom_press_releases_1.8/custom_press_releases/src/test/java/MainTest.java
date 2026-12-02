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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateName = "Sample Template";
        String templateText = "Hello ${headline}, here is the ${body} and contact ${contact}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        assertNotNull(templateId);
        assertEquals("T1", templateId);

        // Create a release using the template
        String headline = "Important Announcement";
        String body = "Please read the details below.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraInfo", "More information available.");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("important");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        assertNotNull(releaseId);
        assertEquals("R1", releaseId);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Sample Template";
        String templateText = "Hello ${headline}, here is the ${body} and contact ${contact}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Important Announcement";
        String body = "Please read the details below.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraInfo", "More information available.");
        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("important");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Urgent Important Announcement");
        Main.apiUpdateField(releaseId, "contact", "urgent@example.com");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));

        // Submit and publish release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in published state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Updated body text.");
        });
    }

    @Test
    public void testTagSearchSemantics() {
        // Create templates and releases
        String templateName = "Sample Template";
        String templateText = "Hello ${headline}, here is the ${body} and contact ${contact}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create release 1
        String headline1 = "News Announcement";
        String body1 = "News content.";
        String contact1 = "news@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("extraInfo", "News info.");
        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("daily");

        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        // Create release 2
        String headline2 = "Event Reminder";
        String body2 = "Event details.";
        String contact2 = "events@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("extraInfo", "Event info.");
        Set<String> tags2 = new HashSet<>();
        tags2.add("events");
        tags2.add("important");

        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Create release 3
        String headline3 = "Joint News Event";
        String body3 = "Joint news and event content.";
        String contact3 = "joint@example.com";
        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("extraInfo", "Joint info.");
        Set<String> tags3 = new HashSet<>();
        tags3.add("news");
        tags3.add("events");

        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Search for releases with tags (OR semantics)
        Set<String> searchTags1 = new HashSet<>();
        searchTags1.add("news");
        searchTags1.add("events");

        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(3, matchingReleasesOr.size());
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2));
        assertTrue(matchingReleasesOr.contains(releaseId3));

        // Search for releases with tags (AND semantics)
        Set<String> searchTags2 = new HashSet<>();
        searchTags2.add("news");
        searchTags2.add("events");

        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertTrue(matchingReleasesAnd.contains(releaseId3));
    }
}