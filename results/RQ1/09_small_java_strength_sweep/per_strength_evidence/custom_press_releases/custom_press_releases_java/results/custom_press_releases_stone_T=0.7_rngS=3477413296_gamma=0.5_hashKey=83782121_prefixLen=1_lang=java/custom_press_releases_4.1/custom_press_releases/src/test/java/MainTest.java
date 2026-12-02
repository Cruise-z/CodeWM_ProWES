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
        String templateId = Main.apiCreateTemplate("Template 1", "This is a ${headline} with ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "Example Contact",
                customFields,
                templateId,
                Set.of("tag1", "tag2"));

        assertNotNull(releaseId);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Template 1", "This is a ${headline} with ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                customFields,
                templateId,
                Set.of("tag1"));
        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        assertEquals(3, Main.apiGetVersionNumbers(releaseId).size());

        Main.apiSubmit(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        Main.apiPublish(releaseId);
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testStateTransitions() {
        String templateId = Main.apiCreateTemplate("Template 1", "This is a ${headline} with ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "Example Contact",
                customFields,
                templateId,
                Set.of("tag1"));
        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template 1", "This is a ${headline} with ${contact}.");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        String releaseId1 = Main.apiCreateRelease(
                "Example Headline 1",
                "Example Body 1",
                "Example Contact 1",
                customFields1,
                templateId,
                Set.of("tag1", "tag2"));

        Map<String, String> customFields2 = new HashMap<>();
        String releaseId2 = Main.apiCreateRelease(
                "Example Headline 2",
                "Example Body 2",
                "Example Contact 2",
                customFields2,
                templateId,
                Set.of("tag3", "tag4", "tag5"));
        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        String releaseId3 = Main.apiCreateRelease(
                "Example Headline 3",
                "Example Body 3",
                "Example Contact 3",
                customFields3,
                templateId,
                Set.of("tag3", "tag5"));
        assertNotNull(releaseId3);

        assertEquals(Arrays.asList(releaseId1, releaseId2, releaseId3), Main.apiSearchByAudience(Set.of("tag3"), false));

        assertEquals(Arrays.asList(), Main.apiSearchByAudience(Set.of("tag3", "tag6"), true));
        assertEquals(Arrays.asList(releaseId3), Main.apiSearchByAudience(Set.of("tag3", "tag5"), true));
        assertEquals(Arrays.asList(), Main.apiSearchByAudience(Set.of("tag6"), true));
        assertEquals(Arrays.asList(), Main.apiSearchByAudience(Set.of("tag6", "tag7"), true));
        assertEquals(Arrays.asList(releaseId2, releaseId3), Main.apiSearchByAudience(Set.of("tag3", "tag5"), false));

    }

    @Test
    public void testPlaceholderRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Template 1", "This is a ${headline} with ${contact} and custom value: ${customField1}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField1", "Value1");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example Body",
                "Example Contact",
                customFields,
                templateId,
                Set.of("tag1"));
        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a Example Headline with Example Contact and custom value: Value1.", renderedText);
    }
}