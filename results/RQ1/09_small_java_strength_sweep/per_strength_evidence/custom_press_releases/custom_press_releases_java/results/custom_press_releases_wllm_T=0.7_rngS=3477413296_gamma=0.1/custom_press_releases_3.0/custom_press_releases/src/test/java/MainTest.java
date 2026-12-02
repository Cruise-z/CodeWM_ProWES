
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullOrEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Initial Headline\nInitial Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testUpdateFieldAndLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "customValue");
        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullOrEmpty(releaseId);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated_contact@example.com");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nUpdated Body\nContact: updated_contact@example.com", renderedText);

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.apiGetState(releaseId), "REVIEW");

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.apiGetState(releaseId), "PUBLISHED");

        // Verify version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Verify updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testSearchByAudienceTags() {
        String templateId = Main.apiCreateTemplate("Basic Template", "{headline}\n{body}\nContact: {contact}");
        assertNotNullOrEmpty(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("audience1");
        tags1.add("audience2");

        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact@example.com",
                customFields1,
                templateId,
                tags1
        );
        assertNotNullOrEmpty(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("audience2");
        tags2.add("audience3");

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact@example.com",
                customFields2,
                templateId,
                tags2
        );
        assertNotNullOrEmpty(releaseId2);

        // Search with matchAll=false (OR)
        List<String> orResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience1")), false);
        assertTrue(orResults.contains(releaseId1));

        orResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience2")), false);
        assertTrue(orResults.contains(releaseId1));
        assertTrue(orResults.contains(releaseId2));

        // Search with matchAll=true (AND)
        List<String> andResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience2")), true);
        assertTrue(andResults.contains(releaseId1));

        andResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience2", "audience3")), true);
        assertTrue(andResults.contains(releaseId2));

        andResults = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience3")), true);
        assertTrue(andResults.isEmpty());
    }

    private void assertNotNullOrEmpty(String str) {
        assertNotNull(str);
        assertFalse(str.isEmpty());
    }

    private void assertNotNull(Object obj) {
        if (obj == null) {
            throw new AssertionError("Expected object to be not null");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Expected condition to be false");
        }
    }
}