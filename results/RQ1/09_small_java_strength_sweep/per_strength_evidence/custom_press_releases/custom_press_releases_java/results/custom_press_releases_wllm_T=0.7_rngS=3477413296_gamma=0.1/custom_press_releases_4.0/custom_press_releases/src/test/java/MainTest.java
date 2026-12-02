
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testFullLifecycleWithRenderingAndTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {{headline}}, this is a {{body}}. Contact us at {{contact}} or {{custom.phone}}.");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("phone", "+123456789");
        Set<String> tags = new HashSet<>();
        tags.add("tech");
        tags.add("news");
        String releaseId = Main.apiCreateRelease("Example Headline", "Sample Body", "contact@example.com", customFields, templateId, tags);

        // Verify creation
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));

        // Update the release
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "custom.extra", "Extra Info");
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(2));

        // Submit the release for review
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify rendering
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Updated Headline, this is a Updated Body. Contact us at contact@example.com or +123456789.", renderedText);

        // Verify tag search
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(Set.of("tech", "news"), true);
        assertTrue(matchingReleasesAnd.contains(releaseId));

        List<String> matchingReleasesOr = Main.apiSearchByAudience(Set.of("tech", "sports"), false);
        assertTrue(matchingReleasesOr.contains(releaseId));
    }

    @Test
    public void testInvalidLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Example Template", "Sample Template Text");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Example Headline", "Sample Body", "contact@example.com", customFields, templateId, tags);

        // Publish directly from DRAFT should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));

        // Publish from REVIEW should succeed after submitting
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Update after publishing should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testValidationRules() {
        // Create a template and valid release
        String templateId = Main.apiCreateTemplate("Example Template", "Sample Template Text");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        Main.apiCreateRelease("Example Headline", "Sample Body", "contact@example.com", customFields, templateId, tags);

        // Creating a release with empty headline should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Sample Body", "contact@example.com", customFields, templateId, tags));

        // Creating a release with empty body should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Example Headline", "", "contact@example.com", customFields, templateId, tags));

        // Creating a release with invalid contact (missing @ and . in email) should fail
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Example Headline", "Sample Body", "invalid-email", customFields, templateId, tags));

        // Updating field to invalid contact (missing + sign in phone) should fail
        String releaseId = Main.apiCreateRelease("Example Headline", "Sample Body", "+123456789", customFields, templateId, tags);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "123456789"));
    }
}