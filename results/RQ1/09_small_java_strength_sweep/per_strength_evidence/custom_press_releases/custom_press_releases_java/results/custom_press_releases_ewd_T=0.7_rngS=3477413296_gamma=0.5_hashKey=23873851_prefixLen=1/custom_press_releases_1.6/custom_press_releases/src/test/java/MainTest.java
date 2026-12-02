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
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraInfo", "Extra Information");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain-text
        String expectedRenderedText = "Headline: Test Headline, Body: Test Body, Contact: Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Extra: {{unknown}}";
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Test Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseWithUnknownPlaceholderId = Main.apiCreateRelease(headline, body, contact, customFields, templateWithUnknownPlaceholderId, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseWithUnknownPlaceholderId);
        String expectedRenderedTextWithUnknownPlaceholder = "Headline: Test Headline, Body: Test Body, Contact: Test Contact, Extra: {{unknown}}";
        assertEquals(expectedRenderedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields and verify version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial + 3 updates
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
        assertTrue(versionNumbers.contains(4));

        // Verify lifecycle transitions
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.REVIEW.name());

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), Main.State.PUBLISHED.name());

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateName1 = "Template 1";
        String templateText1 = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId1 = Main.apiCreateTemplate(templateName1, templateText1);
        String templateName2 = "Template 2";
        String templateText2 = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
        String templateId2 = Main.apiCreateTemplate(templateName2, templateText2);

        // Create releases with different tags
        String headline1 = "Headline 1";
        String body1 = "Body 1";
        String contact1 = "Contact 1";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId1, tags1);

        String headline2 = "Headline 2";
        String body2 = "Body 2";
        String contact2 = "Contact 2";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId2, tags2);

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("audience1");
        searchTagsOr.add("audience2");
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, resultOr.size());
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId2));

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("audience1");
        searchTagsAnd.add("audience2");
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, resultAnd.size());
        assertTrue(resultAnd.contains(releaseId1));

        // Search with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>();
        searchTagsNonExisting.add("audience4");
        List<String> resultNonExisting = Main.apiSearchByAudience(searchTagsNonExisting, false);
        assertEquals(0, resultNonExisting.size());

        // Search with empty tags
        Set<String> searchTagsEmpty = new HashSet<>();
        List<String> resultEmpty = Main.apiSearchByAudience(searchTagsEmpty, false);
        assertEquals(2, resultEmpty.size());
        assertTrue(resultEmpty.contains(releaseId1));
        assertTrue(resultEmpty.contains(releaseId2));
    }
}