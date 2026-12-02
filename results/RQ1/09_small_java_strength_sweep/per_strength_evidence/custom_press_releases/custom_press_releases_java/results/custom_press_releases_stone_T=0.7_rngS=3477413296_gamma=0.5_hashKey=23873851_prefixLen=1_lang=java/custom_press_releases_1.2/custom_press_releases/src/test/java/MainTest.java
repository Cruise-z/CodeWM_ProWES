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
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}, Body: ${body}, Contact: ${contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("location", "New York");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("event");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify the release details
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline, Body: Test Body, Contact: contact@example.com", renderedText);

        // Verify the release state
        String state = Main.apiGetState(releaseId);
        assertEquals("DRAFT", state);

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(Integer.valueOf(0), versionNumbers.get(0));

        // Update the release and verify a new version is created
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());
        assertEquals(Integer.valueOf(1), versionNumbers.get(1));

        // Verify the rendered text after update
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline, Body: Test Body, Contact: contact@example.com", renderedText);

        // Submit the release and verify the state change
        Main.apiSubmit(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        // Publish the release and verify the state change
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Attempt to update the release in PUBLISHED state and verify it throws an exception
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "Updated Body");
        });
        assertEquals("Cannot update a published release.", exception.getMessage());

        // Verify search by audience tags
        List<String> matchingReleases = Main.apiSearchByAudience(new HashSet<>(Set.of("news")), false);
        assertEquals(1, matchingReleases.size());
        assertEquals(releaseId, matchingReleases.get(0));

        matchingReleases = Main.apiSearchByAudience(new HashSet<>(Set.of("news", "event")), true);
        assertEquals(1, matchingReleases.size());
        assertEquals(releaseId, matchingReleases.get(0));

        matchingReleases = Main.apiSearchByAudience(new HashSet<>(Set.of("news", "nonexistent")), true);
        assertEquals(0, matchingReleases.size());
    }

    @Test
    public void testInvalidLifecycleTransitions() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}, Body: ${body}, Contact: ${contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Attempt to publish a draft release and verify it throws an exception
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Can only publish a reviewed release.", exception.getMessage());

        // Submit the release
        Main.apiSubmit(releaseId);

        // Attempt to submit a reviewed release and verify it throws an exception
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit a draft release.", exception.getMessage());
    }

    @Test
    public void testValidation() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}, Body: ${body}, Contact: ${contact}");
        assertNotNull(templateId);

        // Attempt to create a release with null headline and verify it throws an exception
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease(null, "Test Body", "contact@example.com", customFields, templateId, tags);
        });
        assertEquals("Headline cannot be null or empty.", exception.getMessage());

        // Attempt to create a release with empty body and verify it throws an exception
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease("Test Headline", "", "contact@example.com", customFields, templateId, tags);
        });
        assertEquals("Body cannot be null or empty.", exception.getMessage());

        // Attempt to create a release with null contact and verify it throws an exception
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease("Test Headline", "Test Body", null, customFields, templateId, tags);
        });
        assertEquals("Contact cannot be null or empty.", exception.getMessage());

        // Create a valid release
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "contact@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Attempt to update the headline with null value and verify it throws an exception
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", null);
        });
        assertEquals("Headline cannot be null or empty.", exception.getMessage());

        // Attempt to update the body with empty value and verify it throws an exception
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "");
        });
        assertEquals("Body cannot be null or empty.", exception.getMessage());

        // Attempt to update the contact with null value and verify it throws an exception
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "contact", null);
        });
        assertEquals("Contact cannot be null or empty.", exception.getMessage());
    }
}