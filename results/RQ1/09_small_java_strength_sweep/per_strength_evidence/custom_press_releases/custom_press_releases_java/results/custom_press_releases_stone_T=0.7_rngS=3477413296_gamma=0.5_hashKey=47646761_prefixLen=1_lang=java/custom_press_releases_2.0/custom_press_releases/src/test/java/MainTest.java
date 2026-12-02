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
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        assertNotNull(templateId);
        assertEquals("T1", templateId);
    }

    @Test
    public void testReleaseCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience1", "audience2"));
        assertNotNull(releaseId);
        assertEquals("R1", releaseId);
        assertEquals(Main.apiGetState(releaseId), "DRAFT");
    }

    @Test
    public void testFieldUpdateAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", Map.of(), templateId, Set.of("audience1", "audience2"));

        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Update body
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        assertEquals("Updated Headline\nUpdated Body\nInitial Contact", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2, 3), Main.apiGetVersionNumbers(releaseId));

        // Update custom field
        Main.apiUpdateField(releaseId, "customField", "Custom Value");
        assertEquals("Updated Headline\nUpdated Body\nInitial Contact", Main.apiRenderPlainText(releaseId));
        assertEquals(List.of(1, 2, 3, 4), Main.apiGetVersionNumbers(releaseId));
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateId, Set.of("audience1", "audience2"));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "New Headline");
        });
        assertEquals("Cannot change state after publication", exception.getMessage());

        // Try to publish from DRAFT state directly
        Main.apiSubmit(releaseId); // Move back to REVIEW
        Main.apiSubmit(releaseId); // Move back to DRAFT
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot publish from DRAFT state", exception.getMessage());
    }

    @Test
    public void testRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}\n{customField}");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of("customField", "Custom Value"), templateId, Set.of("audience1", "audience2"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Test Headline\nTest Body\nTest Contact\nCustom Value", renderedText);

        // Unknown placeholders are left unchanged
        String templateWithUnknownPlaceholders = Main.apiCreateTemplate("Template With Unknown Placeholders", "{unknown1}\n{unknown2}");
        releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", Map.of(), templateWithUnknownPlaceholders, Set.of("audience1", "audience2"));
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("{unknown1}\n{unknown2}", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body}\n{contact}");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", Map.of(), templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", Map.of(), templateId, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", Map.of(), templateId, Set.of("tag4"));

        List<String> results = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(results.containsAll(List.of(releaseId1, releaseId2)));

        results = Main.apiSearchByAudience(Set.of("tag2"), true);
        assertEquals(List.of(releaseId2), results);

        results = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(List.of(releaseId1), results);

        results = Main.apiSearchByAudience(Set.of("nonexistent"), false);
        assertEquals(List.of(), results);
    }
}