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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello {{headline}}, this is {{body}}. Contact us at {{contact}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Important Update";
        String body = "Please read this important update carefully.";
        String contact = "info@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "More information available soon.");
        Set<String> tags = new HashSet<>();
        tags.add("important");
        tags.add("update");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain-text
        String expectedOutput = "Hello Important Update, this is Please read this important update carefully. Contact us at info@example.com.";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Hello {{headline}}, this is {{body}}. Contact us at {{contact}}.";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "initial@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("additionalInfo", "Initial info.");
        Set<String> tags = new HashSet<>();
        tags.add("initial");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields and verify version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "additionalInfo", "Updated info.");

        // Submit for review
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4, 5), versionNumbers);

        // Attempt to update fields after publishing
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateName1 = "Template 1";
        String templateText1 = "Content for Template 1";
        String templateId1 = Main.apiCreateTemplate(templateName1, templateText1);
        String templateName2 = "Template 2";
        String templateText2 = "Content for Template 2";
        String templateId2 = Main.apiCreateTemplate(templateName2, templateText2);

        // Release 1
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "contact1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tagA");
        tags1.add("tagB");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);

        // Release 2
        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "contact2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tagB");
        tags2.add("tagC");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        // Release 3
        String headline3 = "Headline 3";
        String body3 = "Body 3";
        String contact3 = "contact3@example.com";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>();
        tags3.add("tagA");
        tags3.add("tagC");
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId1, tags3);

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tagA");
        searchTagsAnd.add("tagC");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId3), matchingReleasesAnd);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tagB");
        searchTagsOr.add("tagC");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), matchingReleasesOr);
    }
}