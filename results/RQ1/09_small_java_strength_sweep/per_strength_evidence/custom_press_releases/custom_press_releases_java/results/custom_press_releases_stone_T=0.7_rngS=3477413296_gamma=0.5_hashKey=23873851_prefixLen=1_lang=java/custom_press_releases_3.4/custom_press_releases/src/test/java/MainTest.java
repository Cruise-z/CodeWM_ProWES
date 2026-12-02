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
    public void testCreateTemplateAndRelease_RenderPlainText() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - Contact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Important Announcement";
        String body = "This is a sample body.";
        String contact = "example@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "announcement"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Act
        String renderedText = Main.apiRenderPlainText(releaseId);

        // Assert
        String expectedText = "Important Announcement - This is a sample body. - Contact: example@example.com";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testUpdateField_LifecycleAndVersioning() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - Contact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "example@example.com";
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("test", "announcement"));
        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Check states
        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        });
        assertEquals("Cannot update a PUBLISHED release", exception.getMessage());
    }

    @Test
    public void testSearchByAudience() {
        // Arrange
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - Contact: {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        String headline1 = "Announcement 1";
        String body1 = "This is announcement 1.";
        String contact1 = "example1@example.com";
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("test", "announcement", "important"));
        String releaseId1 = Main.apiCreateRelease(headline1, body1, contact1, customFields1, templateId, tags1);

        String headline2 = "Announcement 2";
        String body2 = "This is announcement 2.";
        String contact2 = "example2@example.com";
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("test", "important"));
        String releaseId2 = Main.apiCreateRelease(headline2, body2, contact2, customFields2, templateId, tags2);

        // Act & Assert
        List<String> matchedReleasesOr = Main.apiSearchByAudience(new HashSet<>(List.of("test")), false);
        assertEquals(2, matchedReleasesOr.size());

        List<String> matchedReleasesAnd = Main.apiSearchByAudience(new HashSet<>(List.of("test", "announcement")), true);
        assertEquals(1, matchedReleasesAnd.size());

        List<String> matchedReleasesNone = Main.apiSearchByAudience(new HashSet<>(List.of("nonexistent")), false);
        assertEquals(0, matchedReleasesNone.size());

        List<String> matchedReleasesAllTags = Main.apiSearchByAudience(new HashSet<>(List.of("test", "important")), true);
        assertEquals(2, matchedReleasesAllTags.size());

        List<String> matchedReleasesExclusiveTags = Main.apiSearchByAudience(new HashSet<>(List.of("test", "announcement", "nonexistent")), true);
        assertEquals(0, matchedReleasesExclusiveTags.size());
    }
}