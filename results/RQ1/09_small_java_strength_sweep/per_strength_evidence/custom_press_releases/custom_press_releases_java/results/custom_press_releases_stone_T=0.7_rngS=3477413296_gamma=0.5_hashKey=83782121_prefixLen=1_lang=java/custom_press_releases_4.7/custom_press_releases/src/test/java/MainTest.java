import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} contact information.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                Set.of("Tag1", "Tag2"));

        assertNotNull(releaseId);
    }

    @Test
    public void testUpdateFields() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} contact information.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                Set.of("Tag1", "Tag2"));

        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        assertEquals(Arrays.asList(1, 2, 3), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testSubmitAndPublishWorkflow() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} contact information.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                Set.of("Tag1", "Tag2"));

        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testInvalidLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} contact information.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                Set.of("Tag1", "Tag2"));

        assertNotNull(releaseId);

        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", "New Body"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", "New Contact"));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "customField1", "New Value"));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${headline} with ${contact} contact information.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("customField1", "Value1");

        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "Test Body 1",
                "Test Contact 1",
                customFields1,
                templateId,
                Set.of("Tag1", "Tag3"));

        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("customField1", "Value1");

        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "Test Body 2",
                "Test Contact 2",
                customFields2,
                templateId,
                Set.of("Tag1", "Tag2"));

        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("customField1", "Value1");

        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "Test Body 3",
                "Test Contact 3",
                customFields3,
                templateId,
                Set.of("Tag4", "Tag5"));

        assertNotNull(releaseId3);

        Set<String> searchTags1 = Set.of("Tag1");
        Set<String> searchTags2 = Set.of("Tag1", "Tag3");

        List<String> resultOrSemantics = Main.apiSearchByAudience(searchTags1, false);
        assertTrue(resultOrSemantics.size() >= 2);
        assertTrue(resultOrSemantics.contains(releaseId1));
        assertTrue(resultOrSemantics.contains(releaseId2));

        List<String> resultAndSemantics = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(1, resultAndSemantics.size());
        assertEquals(releaseId1, resultAndSemantics.get(0));
    }

    @Test
    public void testPlaceholderRendering() {
        String templateId = Main.apiCreateTemplate(
                "Template Name",
                "${customField1} is a ${headline} with ${contact} contact information.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Example Corp");
        customFields.put("customField2", "Example Corp2"); // Unreferenced field in the placeholderEngine

        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "Test Body",
                "Test Contact",
                customFields,
                templateId,
                Set.of("Tag1", "Tag3"));
        assertNotNull(releaseId);

        String renderedOutput = Main.apiRenderPlainText(releaseId);
        assertEquals("Example Corp is a Test Headline with Test Contact contact information.", renderedOutput);
    }
}