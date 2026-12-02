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
    public void testUpdateFieldsAndVersioning() {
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

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));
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
    }

    @Test
    public void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}\nCustom: {custom1}");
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
        assertEquals(renderedText, "Test Headline\nTest Body\nContact: Test Contact\nCustom: value1");

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Updated Headline\nTest Body\nContact: Test Contact\nCustom: value1");

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Updated Headline\nUpdated Body\nContact: Test Contact\nCustom: value1");

        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Updated Headline\nUpdated Body\nContact: Updated Contact\nCustom: value1");

        Main.apiUpdateField(releaseId, "custom1", "updatedValue1");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Updated Headline\nUpdated Body\nContact: Updated Contact\nCustom: updatedValue1");

        Main.apiUpdateField(releaseId, "unknown", "shouldRemainUnchanged");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(renderedText, "Updated Headline\nUpdated Body\nContact: Updated Contact\nCustom: updatedValue1{unknown}");
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");

        String releaseId1 = Main.apiCreateRelease(
                "Headline1",
                "Body1",
                "Contact1",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag1", "tag2"))
        );
        assertNotNull(releaseId1);

        String releaseId2 = Main.apiCreateRelease(
                "Headline2",
                "Body2",
                "Contact2",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag1"))
        );
        assertNotNull(releaseId2);

        String releaseId3 = Main.apiCreateRelease(
                "Headline3",
                "Body3",
                "Contact3",
                customFields,
                templateId,
                new HashSet<>(Set.of("tag3"))
        );
        assertNotNull(releaseId3);

        List<String> resultsOR = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1")), false);
        assertTrue(resultsOR.contains(releaseId1));
        assertTrue(resultsOR.contains(releaseId2));
        assertFalse(resultsOR.contains(releaseId3));

        List<String> resultsAND = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), true);
        assertTrue(resultsAND.contains(releaseId1));
        assertFalse(resultsAND.contains(releaseId2));
        assertFalse(resultsAND.contains(releaseId3));
    }
}