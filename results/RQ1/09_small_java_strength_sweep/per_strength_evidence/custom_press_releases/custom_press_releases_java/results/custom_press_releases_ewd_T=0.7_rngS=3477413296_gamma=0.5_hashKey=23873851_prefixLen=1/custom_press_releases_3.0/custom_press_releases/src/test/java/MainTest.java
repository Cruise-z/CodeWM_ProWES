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
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("testKey", "testValue");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render plain text
        String expectedOutput = "Test Headline - Test Body - Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testUpdateField_LifecycleTransition_VersionHistory() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release using the template
        String headline = "Initial Headline";
        String body = "Initial Body";
        String contact = "Initial Contact";
        Map<String, String> initialCustomFields = new HashMap<>();
        initialCustomFields.put("initialKey", "initialValue");
        Set<String> initialTags = new HashSet<>();
        initialTags.add("initialTag");

        String releaseId = Main.apiCreateRelease(headline, body, contact, initialCustomFields, templateId, initialTags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "updatedKey", "updatedValue");

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size()); // Initial creation and two updates
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));

        // Submit release
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish release
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Attempt to update after publishing should throw an exception
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Can only submit from DRAFT state", exception.getMessage());

        // Attempt to publish from REVIEW state should throw an exception
        Main.apiSubmit(releaseId);
        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Can only submit from DRAFT state", publishException.getMessage());
    }

    @Test
    public void testSearchByAudience() {
        // Create template
        String templateName = "Test Template";
        String templateText = "{headline} - {body} - {contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create releases with different tags
        Set<String> tagsRelease1 = new HashSet<>(List.of("tagA", "tagB"));
        Main.apiCreateRelease("Release 1", "Body 1", "Contact 1", new HashMap<>(), templateId, tagsRelease1);

        Set<String> tagsRelease2 = new HashSet<>(List.of("tagB", "tagC"));
        Main.apiCreateRelease("Release 2", "Body 2", "Contact 2", new HashMap<>(), templateId, tagsRelease2);

        Set<String> tagsRelease3 = new HashSet<>(List.of("tagA", "tagB", "tagC"));
        Main.apiCreateRelease("Release 3", "Body 3", "Contact 3", new HashMap<>(), templateId, tagsRelease3);

        // Search with OR semantics
        Set<String> searchTagsOr = new HashSet<>(List.of("tagB"));
        List<String> resultOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, resultOr.size());

        // Search with AND semantics
        Set<String> searchTagsAnd = new HashSet<>(List.of("tagA", "tagB"));
        List<String> resultAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(2, resultAnd.size());

        // Search with non-existing tag
        Set<String> searchTagsNonExisting = new HashSet<>(List.of("nonExistingTag"));
        List<String> resultNonExisting = Main.apiSearchByAudience(searchTagsNonExisting, false);
        assertEquals(0, resultNonExisting.size());

        // Search with multiple non-existing tags
        Set<String> searchTagsMultipleNonExisting = new HashSet<>(List.of("nonExistingTag1", "nonExistingTag2"));
        List<String> resultMultipleNonExisting = Main.apiSearchByAudience(searchTagsMultipleNonExisting, false);
        assertEquals(0, resultMultipleNonExisting.size());

        // Search with mixed existing and non-existing tags (OR)
        Set<String> searchTagsMixedOr = new HashSet<>(List.of("tagA", "nonExistingTag"));
        List<String> resultMixedOr = Main.apiSearchByAudience(searchTagsMixedOr, false);
        assertEquals(3, resultMixedOr.size());

        // Search with mixed existing and non-existing tags (AND)
        Set<String> searchTagsMixedAnd = new HashSet<>(List.of("tagA", "nonExistingTag"));
        List<String> resultMixedAnd = Main.apiSearchByAudience(searchTagsMixedAnd, true);
        assertEquals(0, resultMixedAnd.size());
    }
}