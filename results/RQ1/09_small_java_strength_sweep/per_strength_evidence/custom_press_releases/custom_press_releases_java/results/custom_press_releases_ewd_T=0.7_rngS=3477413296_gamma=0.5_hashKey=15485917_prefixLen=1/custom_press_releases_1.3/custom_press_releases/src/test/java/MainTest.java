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

        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 1);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 2);

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 3);

        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 4);

        Main.apiUpdateField(releaseId, "custom1", "updatedValue1");
        assertEquals(Main.apiGetVersionNumbers(releaseId).size(), 5);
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

        assertEquals(Main.apiGetState(releaseId), "DRAFT");

        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("custom1", "value1");

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("custom2", "value2");

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("custom3", "value3");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                customFields1,
                templateId,
                new HashSet<>(Set.of("tag1", "tag2"))
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                customFields2,
                templateId,
                new HashSet<>(Set.of("tag2", "tag3"))
        );
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease(
                "Headline 3",
                "Body 3",
                "Contact 3",
                customFields3,
                templateId,
                new HashSet<>(Set.of("tag1", "tag3", "tag4"))
        );
        assertNotNull(releaseId3);

        List<String> resultOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag4")), false);
        assertTrue(resultOr.contains(releaseId1));
        assertTrue(resultOr.contains(releaseId3));
        assertFalse(resultOr.contains(releaseId2));

        List<String> resultAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag4")), true);
        assertTrue(resultAnd.contains(releaseId3));
        assertFalse(resultAnd.contains(releaseId1));
        assertFalse(resultAnd.contains(releaseId2));
    }

    @Test
    public void testRenderingWithPlaceholders() {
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

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Test Headline\nTest Body\nContact: Test Contact");

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Updated Headline\nUpdated Body\nContact: Updated Contact");
    }
}