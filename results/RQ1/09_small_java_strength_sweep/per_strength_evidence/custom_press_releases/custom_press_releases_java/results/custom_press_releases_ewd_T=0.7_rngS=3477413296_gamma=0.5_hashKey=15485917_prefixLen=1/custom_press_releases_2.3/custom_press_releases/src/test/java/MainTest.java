import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
        String templateName = "Test Template";
        String templateText = "Hello ${headline}, ${body}, Contact us at ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);
        assertNotNull(templateId);

        // Create a release
        String headline = "Welcome";
        String body = "This is a test body.";
        String contact = "test@example.com";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        customFields.put("custom2", "value2");
        Set<String> tags = Set.of("test", "sample");
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify state
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Hello Welcome, This is a test body., Contact us at test@example.com");

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "custom1", "updatedValue1");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versionNumbers.size(), 2);  // initial + 1 update
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit and Publish
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Search by tags
        List<String> searchResults = Main.apiSearchByAudience(Set.of("test"), false);
        assertTrue(searchResults.contains(releaseId));

        searchResults = Main.apiSearchByAudience(Set.of("test", "nonexistent"), true);
        assertFalse(searchResults.contains(releaseId));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}, Contact us at ${contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = Set.of("test", "sample");
        String releaseId = Main.apiCreateRelease("Welcome", "Initial body", "test@example.com", customFields, templateId, tags);

        // Attempt to update in DRAFT
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiRenderPlainText(releaseId), "Hello Updated Headline, Initial body, Contact us at test@example.com");

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Attempt to update in REVIEW
        Main.apiUpdateField(releaseId, "body", "Updated body");
        assertEquals(Main.apiRenderPlainText(releaseId), "Hello Updated Headline, Updated body, Contact us at test@example.com");

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update in PUBLISHED should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });
        assertTrue(exception.getMessage().contains("Cannot update fields"));

        // Attempt to submit from PUBLISHED should fail
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertTrue(exception.getMessage().contains("Cannot submit from current state"));

        // Attempt to publish from DRAFT should fail
        String secondReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", customFields, templateId, tags);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(secondReleaseId);
        });
        assertTrue(exception.getMessage().contains("Cannot publish from current state"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        // First release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body}, Contact us at ${contact}");
        Set<String> tags1 = Set.of("test", "sample");
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "contact1@example.com", customFields, templateId, tags1);

        // Second release
        Set<String> tags2 = Set.of("test", "unique");
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "contact2@example.com", customFields, templateId, tags2);

        // Third release
        Set<String> tags3 = Set.of("exclusive");
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "contact3@example.com", customFields, templateId, tags3);

        // OR search
        List<String> searchOrResults = Main.apiSearchByAudience(Set.of("test", "unique"), false);
        assertEquals(2, searchOrResults.size());
        assertTrue(searchOrResults.contains(releaseId1));
        assertTrue(searchOrResults.contains(releaseId2));

        // AND search
        List<String> searchAndResults = Main.apiSearchByAudience(Set.of("test", "unique"), true);
        assertEquals(1, searchAndResults.size());
        assertTrue(searchAndResults.contains(releaseId2));

        // No match
        List<String> searchNoMatchResults = Main.apiSearchByAudience(Set.of("nonexistent"), false);
        assertEquals(0, searchNoMatchResults.size());

        // Exclusive match
        List<String> searchExclusiveResults = Main.apiSearchByAudience(Set.of("exclusive"), true);
        assertEquals(1, searchExclusiveResults.size());
        assertTrue(searchExclusiveResults.contains(releaseId3));
    }
}