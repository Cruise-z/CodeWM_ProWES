import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    void testInitialization() {
        assertNotNull(Main.store);
        assertEquals(0, Main.store.releaseSeq);
        assertEquals(0, Main.store.templateSeq);
        assertEquals(0, Main.store.releases.size());
        assertEquals(0, Main.store.templates.size());
    }

    @Test
    void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        assertNotNull(templateId);
        assertEquals(1, Main.store.templateSeq);
        assertEquals(1, Main.store.templates.size());
    }

    @Test
    void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of("dev", "prod"));
        assertNotNull(releaseId);
        assertEquals(1, Main.store.releaseSeq);
        assertEquals(1, Main.store.releases.size());
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of());

        assertEquals("DRAFT", Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Initial Headline\nInitial Body", renderedText);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nInitial Body", renderedText);

        renderedText = Main.apiRenderPlainText(releaseId); // Ensure rendering consistency
        assertEquals("Updated Headline\nInitial Body", renderedText);

        assertThrows(IllegalArgumentException.class, () -> Main.apiRenderPlainText("invalidReleaseId"));
    }

    @Test
    void testVersionHistory() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of());

        assertEquals(1, Main.apiGetVersionNumbers(releaseId).size());
        assertEquals(1, Main.apiGetVersionNumbers(releaseId).get(0).intValue());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).size());
        assertEquals(2, Main.apiGetVersionNumbers(releaseId).get(1).intValue());
    }

    @Test
    void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        
        String release1Id = Main.apiCreateRelease("Headline 1", "Body 1", "contact", Map.of(), templateId, Set.of("dev", "prod"));
        String release2Id = Main.apiCreateRelease("Headline 2", "Body 2", "contact", Map.of(), templateId, Set.of("qa", "prod"));
        String release3Id = Main.apiCreateRelease("Headline 3", "Body 3", "contact", Map.of(), templateId, Set.of("dev"));

        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("dev", "prod"), true);
        assertEquals(List.of(release1Id), matchesAnd);

        List<String> matchesOr = Main.apiSearchByAudience(Set.of("dev", "prod"), false);
        assertEquals(List.of(release1Id, release2Id, release3Id), matchesOr);
    }

    @Test
    void testFieldUpdates() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of());

        assertEquals("Initial Headline", Main.apiRenderPlainText(releaseId).split("\n")[0]);
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId).split("\n")[0]);

        assertEquals("Initial Body", Main.apiRenderPlainText(releaseId).split("\n")[1]);
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals("Updated Body", Main.apiRenderPlainText(releaseId).split("\n")[1]);

        assertEquals("contact", Main.apiRenderPlainText(releaseId));
        Main.apiUpdateField(releaseId, "contact", "updatedContact");
        assertEquals("updatedContact", Main.apiRenderPlainText(releaseId));

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField("invalidReleaseId", "headline", "Invalid Update"));
    }

    @Test
    void testFieldUpdatesInPublishedState() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of());

        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "updatedContact"));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "customField", "customValue"));
    }

    @Test
    void testUnknownPlaceholders() {
        String templateId = Main.apiCreateTemplate("Test Template", "{unknownPlaceholder}\n{headline}\n{body}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact", Map.of(), templateId, Set.of());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("{unknownPlaceholder}\nInitial Headline\nInitial Body", renderedText);
    }
}