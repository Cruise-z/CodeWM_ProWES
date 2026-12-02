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
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact} - {extraField}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "example@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraField", "Extra Information");
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain-text
        String expectedRenderedText = "Test Headline - Test Body - example@example.com - Extra Information";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{headline} - {body} - {contact} - {unknownPlaceholder}";
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Test Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease(headline, body, contact, customFields, templateWithUnknownPlaceholderId, tags);
        String expectedRenderedTextWithUnknownPlaceholder = "Test Headline - Test Body - example@example.com - {unknownPlaceholder}";
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals(expectedRenderedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "example@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "example"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields and verify version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(0, 1, 2, 3), versionNumbers);

        // Submit release
        Main.apiSubmit(releaseId);
        String stateAfterSubmit = Main.apiGetState(releaseId);
        assertEquals(Main.State.REVIEW.name(), stateAfterSubmit);

        // Publish release
        Main.apiPublish(releaseId);
        String stateAfterPublish = Main.apiGetState(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), stateAfterPublish);

        // Verify updates are rejected after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should Fail");
        });
        String expectedMessage = "Cannot update a PUBLISHED release";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));

        // Verify illegal state transitions
        Exception submitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        String submitExpectedMessage = "Can only submit a DRAFT release";
        String submitActualMessage = submitException.getMessage();
        assertTrue(submitActualMessage.contains(submitExpectedMessage));

        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        String publishExpectedMessage = "Can only publish a REVIEW release";
        String publishActualMessage = publishException.getMessage();
        assertTrue(publishActualMessage.contains(publishExpectedMessage));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        String headline1 = "Test Headline 1";
        String body1 = "Test Body 1";
        String contact1 = "example1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("test", "example"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Test Headline 2";
        String body2 = "Test Body 2";
        String contact2 = "example2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("test", "important"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        String headline3 = "Test Headline 3";
        String body3 = "Test Body 3";
        String contact3 = "example3@example.com";
        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("sample"));
        String releaseId3 = Main.apiCreateRelease(headline3, body3, contact3, customFields3, templateId, tags3);

        // Verify OR search (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>(List.of("test", "important"));
        List<String> matchedReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), matchedReleasesOr);

        // Verify AND search (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>(List.of("test", "important"));
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId2), matchedReleasesAnd);

        // Verify deterministic ordering
        List<String> orderedReleases = Main.apiSearchByAudience(new HashSet<>(List.of("test")), false);
        assertEquals(List.of(releaseId1, releaseId2), orderedReleases);
    }
}