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
        tags2.add("production");

        Set<String> tags3 = new HashSet<>();
        tags3.add("development");
        tags3.add("test");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Example Press Release");
        customFields.put("description", "This is an example press release.");

        String releaseId1 = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "Example Contact",
                customFields,
                templateId,
                tags1
        );

        String releaseId2 = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "Another Contact",
                customFields,
                templateId,
                tags2
        );

        String releaseId3 = Main.apiCreateRelease(
                "Development Headline",
                "Development Body",
                "Development Contact",
                customFields,
                templateId,
                tags3
        );

        // Search with matchAll=true
        List<String> resultsMatchAllTrue = Main.apiSearchByAudience(tags1, true);
        assertTrue(resultsMatchAllTrue.contains(releaseId1));
        assertEquals(1, resultsMatchAllTrue.size()); // Only releaseId1 matches both tags

        // Search with matchAll=false
        List<String> resultsMatchAllFalse = Main.apiSearchByAudience(tags1, false);
        assertTrue(resultsMatchAllFalse.contains(releaseId1));
        assertTrue(resultsMatchAllFalse.contains(releaseId2)); // releaseId2 matches one of the tags
        assertEquals(2, resultsMatchAllFalse.size());
    }
}