
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNull(templateId);
        assertEquals(1, Main.store.templates.size());
    }

    @Test
    public void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customField", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertEquals(1, Main.store.releases.size());
    }

    @Test
    public void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customField", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);

        assertEquals("Test Headline\nTest Body\nContact: Test Contact", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customField", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testLifecycleTransitionsInvalid() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customField", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId));
    }

    @Test
    public void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customField", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testVersionHistoryPublished() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("customField", "customValue");
        Set<String> tags = Set.of("tag1", "tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testSearchByAudienceAnd() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFields1 = Map.of("customField", "customValue1");
        Set<String> tags1 = Set.of("tag1", "tag2");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1", customFields1, templateId, tags1);

        Map<String, String> customFields2 = Map.of("customField", "customValue2");
        Set<String> tags2 = Set.of("tag2", "tag3");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2", customFields2, templateId, tags2);

        List<String> result = Main.apiSearchByAudience(Set.of("tag2"), true);
        assertEquals(List.of(releaseId1), result);

        List<String> result2 = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(List.of(releaseId2), result2);
    }

    @Test
    public void testSearchByAudienceOr() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Map<String, String> customFields1 = Map.of("customField", "customValue1");
        Set<String> tags1 = Set.of("tag1", "tag2");
        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "Test Contact 1", customFields1, templateId, tags1);

        Map<String, String> customFields2 = Map.of("customField", "customValue2");
        Set<String> tags2 = Set.of("tag2", "tag3");
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "Test Contact 2", customFields2, templateId, tags2);

        List<String> result = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertEquals(List.of(releaseId1, releaseId2), result);

        List<String> result2 = Main.apiSearchByAudience(Set.of("tag1", "tag4"), false);
        assertEquals(List.of(releaseId1), result2);
    }
}