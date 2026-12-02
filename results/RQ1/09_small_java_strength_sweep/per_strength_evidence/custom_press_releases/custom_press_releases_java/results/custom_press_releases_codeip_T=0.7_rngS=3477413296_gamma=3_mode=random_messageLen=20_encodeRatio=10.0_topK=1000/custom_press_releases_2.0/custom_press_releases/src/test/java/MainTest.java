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
        // Create a template
        String templateName = "Sample Template";
        String templateText = "Hello ${headline}, here is the ${body} and contact ${contact}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        assertNotNull(templateId);
        assertEquals("T0", templateId);

        // Create a release
        String headline = "Important Update";
        String body = "Please see the latest updates.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");
        customFields.put("customField2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        assertNotNull(releaseId);
        assertEquals("R0", releaseId);
    }

    @Test
    public void testRenderPlainText() {
        // Create a template
        String templateName = "Sample Template";
        String templateText = "Hello ${headline}, here is the ${body} and contact ${contact}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Important Update";
        String body = "Please see the latest updates.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Important Update, here is the Please see the latest updates. and contact info@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Sample Template";
        String templateText = "Hello ${headline}, here is the ${body} and contact ${contact}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "initial@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields and trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "customField1", "newValue1");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update fields in PUBLISHED state (should throw exception)
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Not Update");
        });
    }

    @Test
    public void testSearchByAudience() {
        // Create a template
        String templateName = "Sample Template";
        String templateText = "Hello ${headline}, here is the ${body} and contact ${contact}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("customField1", "value1");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("customField2", "value2");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2", customFields2, templateId, tags2);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag3");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId2), resultsAnd);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");
        searchTagsOr.add("tag4");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), resultsOr);
    }
}