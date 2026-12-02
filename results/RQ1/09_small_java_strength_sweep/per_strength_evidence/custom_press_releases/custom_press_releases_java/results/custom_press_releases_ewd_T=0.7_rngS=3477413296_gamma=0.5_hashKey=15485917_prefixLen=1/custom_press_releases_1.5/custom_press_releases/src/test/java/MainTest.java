import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag1", "tag2"))
        );
        assertNotNull(releaseId);

        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testUpdateFieldAndSnapshotVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag1", "tag2"))
        );
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(versions.size(), 3); // Initial version + 2 updates
        assertEquals(versions.get(0), 1);
        assertEquals(versions.get(1), 2);
        assertEquals(versions.get(2), 3);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag1", "tag2"))
        );
        assertNotNull(releaseId);

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testRenderingAndTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag1", "tag2"))
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag1", "tag3"))
        );
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "Contact 3",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag4"))
        );
        assertNotNull(releaseId3);

        String renderedText = Main.apiRenderPlainText(releaseId1);
        assertEquals(renderedText, "Headline 1\nBody 1\nContact: Contact 1");

        List<String> searchResultsOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1")), false);
        assertTrue(searchResultsOr.contains(releaseId1));
        assertTrue(searchResultsOr.contains(releaseId2));
        assertFalse(searchResultsOr.contains(releaseId3));

        List<String> searchResultsAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), true);
        assertTrue(searchResultsAnd.contains(releaseId1));
        assertFalse(searchResultsAnd.contains(releaseId2));
        assertFalse(searchResultsAnd.contains(releaseId3));
    }
}