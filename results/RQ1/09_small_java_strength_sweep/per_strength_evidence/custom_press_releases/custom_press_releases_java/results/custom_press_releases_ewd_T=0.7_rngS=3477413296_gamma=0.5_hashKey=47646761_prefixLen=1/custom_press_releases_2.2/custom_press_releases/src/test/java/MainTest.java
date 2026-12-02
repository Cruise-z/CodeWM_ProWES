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
        assertFalse(templateId.isEmpty());
    }

    @Test
    public void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertFalse(releaseId.isEmpty());

        assertEquals("Test Headline", Main.store.releases.get(releaseId).headline);
        assertEquals("Test Body", Main.store.releases.get(releaseId).body);
        assertEquals("test@example.com", Main.store.releases.get(releaseId).contact);
        assertEquals(2, Main.store.releases.get(releaseId).custom.size());
        assertEquals("value1", Main.store.releases.get(releaseId).custom.get("field1"));
        assertEquals("value2", Main.store.releases.get(releaseId).custom.get("field2"));
        assertEquals(2, Main.store.releases.get(releaseId).tags.size());
        assertTrue(Main.store.releases.get(releaseId).tags.contains("tag1"));
        assertTrue(Main.store.releases.get(releaseId).tags.contains("tag2"));
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    public void testRenderingPlainText() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = Map.of("field1", "value1", "field2", "value2");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nContact: test@example.com", renderedText);
    }

    @Test
    public void testUpdateFieldAndSnapshotting() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", Map.of(), templateId, tags);
        assertEquals("Initial Headline", Main.store.releases.get(releaseId).headline);
        assertEquals("Initial Body", Main.store.releases.get(releaseId).body);
        assertEquals("initial@example.com", Main.store.releases.get(releaseId).contact);
        assertEquals(1, Main.store.releases.get(releaseId).versions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.store.releases.get(releaseId).headline);
        assertEquals(2, Main.store.releases.get(releaseId).versions.size());
        assertEquals("Initial Headline", Main.store.releases.get(releaseId).versions.get(0).headline);

        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        assertEquals("updated@example.com", Main.store.releases.get(releaseId).contact);
        assertEquals(3, Main.store.releases.get(releaseId).versions.size());
        assertEquals("updated@example.com", Main.store.releases.get(releaseId).versions.get(2).contact);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");
        Set<String> tags = Set.of("tag1", "tag2");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", Map.of(), templateId, tags);
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\nContact: {contact}");

        Set<String> tags1 = Set.of("audience1", "audience2");
        String releaseId1 = Main.apiCreateRelease("Release 1", "Body 1", "contact1@example.com", Map.of(), templateId, tags1);

        Set<String> tags2 = Set.of("audience2", "audience3");
        String releaseId2 = Main.apiCreateRelease("Release 2", "Body 2", "contact2@example.com", Map.of(), templateId, tags2);

        Set<String> tags3 = Set.of("audience3", "audience4");
        String releaseId3 = Main.apiCreateRelease("Release 3", "Body 3", "contact3@example.com", Map.of(), templateId, tags3);

        List<String> matchesAny = Main.apiSearchByAudience(Set.of("audience2"), false);
        assertEquals(2, matchesAny.size());
        assertTrue(matchesAny.contains(releaseId1));
        assertTrue(matchesAny.contains(releaseId2));

        List<String> matchesAll = Main.apiSearchByAudience(Set.of("audience2", "audience3"), true);
        assertEquals(1, matchesAll.size());
        assertEquals(releaseId2, matchesAll.get(0));

        List<String> noMatches = Main.apiSearchByAudience(Set.of("nonexistent"), false);
        assertEquals(0, noMatches.size());
    }
}