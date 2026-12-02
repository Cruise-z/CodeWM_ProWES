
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
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact us at ${contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Additional information");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease(
                "Welcome to Our Service",
                "This is the body of the message.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Verify the state of the release
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testUpdateFieldAndLifecycle() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact us at ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "extra", "Updated Information");

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size());

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });

        // Attempt to submit again
        assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
    }

    @Test
    public void testTagSearch() {
        // Create templates and releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Content 1");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Content 2");
        assertNotNull(templateId2);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                customFields1,
                templateId1,
                tags1
        );
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                customFields2,
                templateId2,
                tags2
        );
        assertNotNull(releaseId2);

        // Search with matchAll=false (OR search)
        List<String> orResults = Main.apiSearchByAudience(tags1, false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertEquals(2, orResults.size());

        // Search with matchAll=true (AND search)
        List<String> andResults = Main.apiSearchByAudience(tags1, true);
        assertTrue(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId2));
        assertEquals(1, andResults.size());
    }

    @Test
    public void testRendering() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Test Template", "Hello ${headline}, ${body} - Contact us at ${contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Additional information");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Welcome to Our Service",
                "This is the body of the message.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Welcome to Our Service, This is the body of the message. - Contact us at contact@example.com", renderedText);
    }
}