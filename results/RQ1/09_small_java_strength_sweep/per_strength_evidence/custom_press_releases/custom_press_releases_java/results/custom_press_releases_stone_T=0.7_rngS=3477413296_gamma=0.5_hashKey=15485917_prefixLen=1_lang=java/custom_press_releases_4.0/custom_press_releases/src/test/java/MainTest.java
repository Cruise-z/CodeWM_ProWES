import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @AfterEach
    public void tearDown() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBasicFlowWithRenderingAndSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        tags.add("audienceB");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline", "Initial Body", "Initial Contact",
                customFields, templateId, tags
        );

        // Render the release
        String expectedText = "Initial Headline\nInitial Body\nContact: Initial Contact";
        assertEquals(expectedText, Main.apiRenderPlainText(releaseId));

        // Search by audience with AND semantics
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertTrue(searchResultsAnd.contains(releaseId));
        assertFalse(searchResultsAnd.contains(Main.apiCreateRelease(
                "Different Headline", "Different Body", "Different Contact",
                new HashMap<>(), templateId, new HashSet<>(Arrays.asList("audienceA"))
        )));

        // Search by audience with OR semantics
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);
        assertTrue(searchResultsOr.contains(releaseId));
        assertTrue(searchResultsOr.contains(Main.apiCreateRelease(
                "Different Headline", "Different Body", "Different Contact",
                new HashMap<>(), templateId, new HashSet<>(Arrays.asList("audienceA"))
        )));
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");

        Set<String> tags = new HashSet<>();
        tags.add("audienceA");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline", "Initial Body", "Initial Contact",
                customFields, templateId, tags
        );

        // Verify initial state and version
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 1);
        assertEquals(versions.get(0), 1);

        // Update fields and check version increment
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 3);  // initial snapshot, after headline update, after body update
        assertTrue(versions.contains(1));   // initial snapshot
        assertTrue(versions.contains(2));
        assertTrue(versions.contains(3));

        // Transition through states
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify that updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });

        // Verify invalid transitions throw exceptions
        assertThrows(IllegalStateException.class, () -> {
            Main.updateState(releaseId, State.DRAFT);
        });

        assertThrows(IllegalStateException.class, () -> {
            Main.updateState(releaseId, State.REVIEW);
        });
    }

    @Test
    public void testValidationRules() {
        // Validate fields during release creation
        Map<String, String> validCustomFields = new HashMap<>();
        Set<String> validTags = new HashSet<>();

        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease("", "Initial Body", "Initial Contact", validCustomFields, "tpl-0", validTags);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease("Valid Headline", "", "Initial Contact", validCustomFields, "tpl-0", validTags);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiCreateRelease("Valid Headline", "Initial Body", "", validCustomFields, "tpl-0", validTags);
        });

        // Validate fields during updates
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline", "Initial Body", "Initial Contact",
                validCustomFields, templateId, validTags
        );

        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "contact", "");
        });
    }
}