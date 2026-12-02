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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}, {body}. Contact us at {contact}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extraField", "Extra Value");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");
        tags.add("audience2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Test Headline, Test Body. Contact us at test@example.com.", renderedText);

        // Verify placeholder substitution
        assertFalse(renderedText.contains("{headline}"));
        assertFalse(renderedText.contains("{body}"));
        assertFalse(renderedText.contains("{contact}"));

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {unknownPlaceholder}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Placeholder Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", new HashMap<>(), unknownTemplateId, new HashSet<>());
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Hello {unknownPlaceholder}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {headline}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "extraField", "Extra Updated Value");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial + 3 updates

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update in PUBLISHED state should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Attempt to submit from PUBLISHED state should fail
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Cannot submit from state: PUBLISHED", exception.getMessage());

        // Attempt to publish from DRAFT state should fail
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", customFields, templateId, tags);
        Main.apiPublish(anotherReleaseId);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        assertEquals("Cannot publish from state: DRAFT", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Text 1");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Text 2");

        // Create releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("audience4");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields, templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "contact3@example.com", customFields, templateId1, tags3);

        // Search with OR semantics (matchAll = false)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audience1", "audience3")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));
        assertFalse(orResults.contains(releaseId3));

        // Search with AND semantics (matchAll = true)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audience1", "audience2")), true);
        assertTrue(andResults.contains(releaseId1));
        assertFalse(andResults.contains(releaseId2));
        assertFalse(andResults.contains(releaseId3));

        // Search with non-existent tag
        List<String> nonExistentResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audience5")), false);
        assertTrue(nonExistentResults.isEmpty());

        // Search with multiple matching tags
        List<String> multipleTagsResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audience2", "audience3")), true);
        assertTrue(multipleTagsResults.contains(releaseId2));
        assertFalse(multipleTagsResults.contains(releaseId1));
        assertFalse(multipleTagsResults.contains(releaseId3));
    }
}