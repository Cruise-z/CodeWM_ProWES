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
        // Initialize the store by resetting it
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "${name} - ${description}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Example Press Release");
        customFields.put("description", "This is an example press release.");

        Set<String> tags = new HashSet<>();
        tags.add("example");
        tags.add("test");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "Example Contact",
                customFields,
                templateId,
                tags
        );

        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId));
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());
    }

    @Test
    public void testUpdateFieldsAndLifecycle() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "${name} - ${description}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Example Press Release");
        customFields.put("description", "This is an example press release.");

        Set<String> tags = new HashSet<>();
        tags.add("example");
        tags.add("test");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "Example Contact",
                customFields,
                templateId,
                tags
        );

        // Update fields in DRAFT state
        Main.apiUpdateField(releaseId, "name", "Updated Example Press Release");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());

        // Attempt to update fields in PUBLISHED state
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "name", "Should Fail"));
        assertEquals(State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Attempt to publish directly from DRAFT state
        String releaseId2 = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "Another Contact",
                customFields,
                templateId,
                tags
        );

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId2));
        assertEquals(State.DRAFT.toString(), Main.apiGetState(releaseId2));
    }

    @Test
    public void testRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "${name} - ${description}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Example Press Release");
        customFields.put("description", "This is an example press release.");

        Set<String> tags = new HashSet<>();
        tags.add("example");
        tags.add("test");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "Example Contact",
                customFields,
                templateId,
                tags
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Example Press Release - This is an example press release.", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "${name} - ${description}");

        // Create multiple releases with different tags
        Set<String> tags1 = new HashSet<>();
        tags1.add("example");
        tags1.add("test");

        Set<String> tags2 = new HashSet<>();
        tags2.add("example");
        tags2.add("another");

        Set<String> tags3 = new HashSet<>();
        tags3.add("unique");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Example Press Release");
        customFields.put("description", "This is an example press release.");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                customFields,
                templateId,
                tags1
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                customFields,
                templateId,
                tags2
        );

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "Contact 3",
                customFields,
                templateId,
                tags3
        );

        // Search for releases with either "example" or "another" tag
        List<String> resultsOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));
        assertEquals(2, resultsOr.size());

        // Search for releases with both "example" and "test" tags
        List<String> resultsAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(resultsAnd.contains(releaseId1));
        assertEquals(1, resultsAnd.size());

        // Search for releases with "unique" tag
        List<String> resultsUnique = Main.apiSearchByAudience(tags3, true);
        assertTrue(resultsUnique.contains(releaseId3));
        assertEquals(1, resultsUnique.size());
    }
}