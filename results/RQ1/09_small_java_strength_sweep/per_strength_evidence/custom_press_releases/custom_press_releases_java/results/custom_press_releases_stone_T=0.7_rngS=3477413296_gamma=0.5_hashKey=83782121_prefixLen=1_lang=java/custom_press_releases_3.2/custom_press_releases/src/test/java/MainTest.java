import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello, {{name}}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2"));

        assertNotNull(releaseId);
    }

    @Test
    public void testUpdateFields() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello, {{name}}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2"));

        assertNotNull(releaseId);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.STORE.releases.get(releaseId).headline);

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals("Updated Body", Main.STORE.releases.get(releaseId).body);

        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        assertEquals("updated@example.com", Main.STORE.releases.get(releaseId).contact);

        Main.apiUpdateField(releaseId, "name", "Updated World");
        assertEquals("Updated World", Main.STORE.releases.get(releaseId).custom.get("name"));
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello, {{name}}!");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "World");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1", "audience2"));

        assertNotNull(releaseId);

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        Main.apiUpdateField(releaseId, "headline", "Initial Headline");
        assertEquals(1, Main.STORE.releases.get(releaseId).versions.size());

        Main.STORE.releases.get(releaseId).state = Main.State.DRAFT;
        Main.apiSubmit(releaseId);
        assertEquals(2, Main.STORE.releases.get(releaseId).versions.size());

        Main.STORE.releases.get(releaseId).state = Main.State.DRAFT;
        Main.apiPublish(releaseId);
        assertEquals(3, Main.STORE.releases.get(releaseId).versions.size());

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());
        assertTrue(versionNumbers.contains(1));
        assertTrue(versionNumbers.contains(2));
        assertTrue(versionNumbers.contains(3));
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello, {{name}}!");
        assertNotNull(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("name", "World");
        String releaseId1 = Main.apiCreateRelease(
                "Test Headline 1",
                "This is a test body 1.",
                "contact@example.com",
                customFields1,
                templateId,
                Set.of("audience1", "audience3"));

        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("name", "Universe");
        String releaseId2 = Main.apiCreateRelease(
                "Test Headline 2",
                "This is a test body 2.",
                "contact@example.com",
                customFields2,
                templateId,
                Set.of("audience1", "audience2"));

        assertNotNull(releaseId2);

        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("name", "Everyone");
        String releaseId3 = Main.apiCreateRelease(
                "Test Headline 3",
                "This is a test body 3.",
                "contact@example.com",
                customFields3,
                templateId,
                Set.of("audience3", "audience4"));

        assertNotNull(releaseId3);

        Set<String> searchTags1 = Set.of("audience1");
        List<String> results1 = Main.apiSearchByAudience(searchTags1, false);
        assertEquals(2, results1.size());
        assertTrue(results1.contains(releaseId1));
        assertTrue(results1.contains(releaseId2));

        Set<String> searchTags2 = Set.of("audience1", "audience3");
        List<String> results2 = Main.apiSearchByAudience(searchTags2, true);
        assertEquals(1, results2.size());
        assertTrue(results2.contains(releaseId1));

        Set<String> searchTags3 = Set.of("audience3", "audience4");
        List<String> results3 = Main.apiSearchByAudience(searchTags3, true);
        assertEquals(1, results3.size());
        assertTrue(results3.contains(releaseId3));

        Set<String> searchTags4 = Set.of("nonexistent");
        List<String> results4 = Main.apiSearchByAudience(searchTags4, false);
        assertEquals(0, results4.size());

        Set<String> searchTags5 = Set.of("nonexistent");
        List<String> results5 = Main.apiSearchByAudience(searchTags5, true);
        assertEquals(0, results5.size());

        Set<String> searchTags6 = Set.of("audience1", "audience2", "audience3", "audience4");
        List<String> results6 = Main.apiSearchByAudience(searchTags6, true);
        assertEquals(3, results6.size());
        assertTrue(results6.contains(releaseId1));
        assertTrue(results6.contains(releaseId2));
        assertTrue(results6.contains(releaseId3));

        Set<String> searchTags7 = Set.of("audience1", "audience3", "audience4");
        List<String> results7 = Main.apiSearchByAudience(searchTags7, true);
        assertEquals(1, results7.size());
        assertTrue(results7.contains(releaseId1));
    }

    @Test
    public void testPlaceholderSubstitution() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello, {{name}}! This is a {{action}} for {{audience}}.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Engineer");
        customFields.put("action", "test");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1"));

        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Engineer! This is a test for audience1.", renderedText);
    }

    @Test
    public void testUnknownPlaceholderHandling() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello, {{name}}! This is a {{unknown}} placeholder test.");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Engineer");
        String releaseId = Main.apiCreateRelease(
                "Test Headline",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                Set.of("audience1"));

        assertNotNull(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, Engineer! This is a {{unknown}} placeholder test.", renderedText);
    }
}