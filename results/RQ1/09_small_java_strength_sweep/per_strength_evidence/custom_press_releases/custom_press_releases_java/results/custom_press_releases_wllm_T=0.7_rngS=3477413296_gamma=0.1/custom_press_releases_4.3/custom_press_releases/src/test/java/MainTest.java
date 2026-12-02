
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
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {name}, check out our {product}!");

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Alice");
        customFields.put("product", "Widget");
        Set<String> tags = new HashSet<>();
        tags.add("Tech");
        tags.add("Gadget");

        String releaseId = Main.apiCreateRelease(
                "New Product Launch",
                "Our new Widget is amazing!",
                "alice@example.com",
                customFields,
                templateId,
                tags
        );

        // Render plain text for the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, check out our Widget!", renderedText);

        // Update the release fields
        Main.apiUpdateField(releaseId, "body", "Our fantastic Widget is now available!");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versionNumbers.contains(2));

        // Verify updated rendered text
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, check out our fantastic Widget is now available!", renderedText);

        // Transition the release through lifecycle states
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify version history
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Verify deterministic search by tags with matchAll=false
        List<String> matchingIds = Main.apiSearchByAudience(tags, false);
        assertTrue(matchingIds.contains(releaseId));

        // Verify deterministic search by tags with matchAll=true
        matchingIds = Main.apiSearchByAudience(tags, true);
        assertTrue(matchingIds.contains(releaseId));
    }

    @Test
    public void testInvalidLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Example Template", "Hello!");
        Set<String> tags = new HashSet<>();
        tags.add("Example");

        String releaseId = Main.apiCreateRelease(
                "Launch Announced",
                "Our launch is happening soon.",
                "contact@example.com",
                new HashMap<>(),
                templateId,
                tags
        );

        // Attempt invalid transitions
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId)); // Cannot publish directly from DRAFT to PUBLISHED
        Main.apiSubmit(releaseId); // Move to REVIEW
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId)); // Cannot re-submit already submitted
        Main.apiPublish(releaseId); // Publish the release
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated")); // Cannot update once PUBLISHED
    }

    @Test
    public void testValidationRules() {
        // Verify creation with empty fields
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "", "", new HashMap<>(), "", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Non-empty", "", "", new HashMap<>(), "", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Non-empty", "Non-empty body", "", new HashMap<>(), "", new HashSet<>()));

        // Verify creation with correct fields
        String templateId = Main.apiCreateTemplate("Example", "Welcome!");
        Set<String> tags = new HashSet<>();
        tags.add("Example");

        String releaseId = Main.apiCreateRelease(
                "Correct Headline",
                "Correct Body",
                "Correct Contact",
                new HashMap<>(),
                templateId,
                tags
        );

        assertNotNull(releaseId);
    }

    @Test
    public void testPlaceholderSubstitution() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate("Example", "Hello {name}. Contact us at {email}.");
        Set<String> tags = new HashSet<>();
        tags.add("Example");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Bob");
        customFields.put("email", "bob@example.com");

        String releaseId = Main.apiCreateRelease(
                "Contact Info",
                "Please reach out for more info.",
                "bob@example.com",
                customFields,
                templateId,
                tags
        );

        // Verify rendered text with substituted placeholders
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Bob. Contact us at bob@example.com.", renderedText);
    }

    private void assertNotNull(String releaseId) {
        assertTrue(releaseId != null && !releaseId.isEmpty());
    }
}