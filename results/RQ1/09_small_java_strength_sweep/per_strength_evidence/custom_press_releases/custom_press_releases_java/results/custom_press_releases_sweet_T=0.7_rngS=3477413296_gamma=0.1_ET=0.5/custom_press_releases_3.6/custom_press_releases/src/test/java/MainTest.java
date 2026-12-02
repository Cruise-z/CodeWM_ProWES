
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
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {name}, check out our new release: {headline}. Contact us at {contact}.");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "John Doe");

        Set<String> tags = new HashSet<>();
        tags.add("announcements");
        tags.add("releases");

        String releaseId = Main.apiCreateRelease("Amazing New Feature Released!", "Details go here.", "john.doe@example.com", customFields, templateId, tags);

        // Render the plain text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello John Doe, check out our new release: Amazing New Feature Released!. Contact us at john.doe@example.com.", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {unknown}, check out our new release: {headline}. Contact us at {contact}.";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Example Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Amazing New Feature Released!", "Details go here.", "john.doe@example.com", customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Hello {unknown}, check out our new release: Amazing New Feature Released!. Contact us at john.doe@example.com.", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {name}, check out our new release: {headline}. Contact us at {contact}.");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Smith");

        Set<String> tags = new HashSet<>();
        tags.add("announcements");
        tags.add("releases");

        String releaseId = Main.apiCreateRelease("Amazing New Feature Released!", "Details go here.", "jane.smith@example.com", customFields, templateId, tags);

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit to REVIEW state
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED state
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Verify invalid transitions throw exceptions
        Exception submitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit from DRAFT state", submitException.getMessage());

        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish from REVIEW state", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some releases with different tags
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "Alice Johnson");

        Set<String> tags1 = new HashSet<>();
        tags1.add("announcements");
        tags1.add("events");

        String releaseId1 = Main.apiCreateRelease("Event 1 Happening Soon!", "Details go here.", "alice.johnson@example.com", customFields1, "T1", tags1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Bob Brown");

        Set<String> tags2 = new HashSet<>();
        tags2.add("announcements");
        tags2.add("releases");

        String releaseId2 = Main.apiCreateRelease("Amazing New Feature Released!", "Details go here.", "bob.brown@example.com", customFields2, "T1", tags2);

        // Perform OR search (matchAll=false)
        List<String> orSearchResults = Main.apiSearchByAudience(Set.of("announcements", "events"), false);
        assertEquals(List.of(releaseId1, releaseId2), orSearchResults);

        // Perform AND search (matchAll=true)
        List<String> andSearchResults = Main.apiSearchByAudience(Set.of("announcements", "events"), true);
        assertEquals(List.of(releaseId1), andSearchResults);
    }
}