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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nExtra: {extra}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("extra", "Additional Information");

        Set<String> tags = new HashSet<>(Arrays.asList("audienceA", "audienceB"));
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "test@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Render the plain text
        String expectedText = "Test Headline\nTest Body\nContact: test@example.com\nExtra: Additional Information";
        assertEquals(expectedText, Main.apiRenderPlainText(releaseId));

        // Search by tags
        List<String> searchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA")), false);
        assertTrue(searchResults.contains(releaseId));

        searchResults = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertTrue(searchResults.contains(releaseId));
    }

    @Test
    public void testVersioningAndLifecycle() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = Collections.emptyMap();
        Set<String> tags = Collections.emptySet();
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNull(releaseId);

        // Verify initial version
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());
        assertEquals(1, versions.get(0).intValue());

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify new versions
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());
        assertEquals(1, versions.get(0).intValue());
        assertEquals(2, versions.get(1).intValue());

        // Transition through lifecycle states
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), State.REVIEW.toString());

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), State.PUBLISHED.toString());

        // Verify updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Should not update");
        });
        assertEquals("Cannot update fields for a PUBLISHED release", exception.getMessage());

        // Verify invalid transitions
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.resetInMemoryStore();
            releaseId = Main.apiCreateRelease(
                    "Initial Headline",
                    "Initial Body",
                    "initial@example.com",
                    customFields,
                    templateId,
                    tags
            );
            assertNotNull(releaseId);
            Main.apiPublish(releaseId);
        });
        assertEquals("Invalid state transition: cannot move to PUBLISHED from DRAFT", exception.getMessage());

        exception = assertThrows(IllegalStateException.class, () -> {
            Main.resetInMemoryStore();
            releaseId = Main.apiCreateRelease(
                    "Initial Headline",
                    "Initial Body",
                    "initial@example.com",
                    customFields,
                    templateId,
                    tags
            );
            assertNotNull(releaseId);
            Main.apiPublish(releaseId);
        });
        assertEquals("Invalid state transition: cannot move to PUBLISHED from DRAFT", exception.getMessage());
    }

    @Test
    public void testTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = Collections.emptyMap();

        Set<String> tags1 = new HashSet<>(Arrays.asList("audienceA", "audienceB"));
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact1@example.com",
                customFields,
                templateId,
                tags1
        );
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>(Arrays.asList("audienceB", "audienceC"));
        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact2@example.com",
                customFields,
                templateId,
                tags2
        );
        assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>(Arrays.asList("audienceA", "audienceD"));
        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "contact3@example.com",
                customFields,
                templateId,
                tags3
        );
        assertNotNull(releaseId3);

        // Search with matchAll = false (OR semantics)
        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA")), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId3));
        assertFalse(searchResultsOr.contains(releaseId2));

        searchResultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceB")), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));
        assertFalse(searchResultsOr.contains(releaseId3));

        searchResultsOr = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertFalse(searchResultsOr.contains(releaseId2));
        assertFalse(searchResultsOr.contains(releaseId3));

        // Search with matchAll = true (AND semantics)
        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA")), true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertTrue(searchResultsAnd.contains(releaseId3));
        assertFalse(searchResultsAnd.contains(releaseId2));

        searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceB")), true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertTrue(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId3));

        searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceB")), true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId3));

        searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Arrays.asList("audienceA", "audienceD")), true);
        assertFalse(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));
        assertTrue(searchResultsAnd.contains(releaseId3));
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}