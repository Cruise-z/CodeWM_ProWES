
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
        String templateId = Main.apiCreateTemplate("Test Template", "Hello $headline, this is a $body from $contact.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Important News");
        customFields.put("body", "Our company is growing!");
        customFields.put("contact", "info@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("news");
        tags.add("growth");

        String releaseId = Main.apiCreateRelease(
                "Important News",
                "Our company is growing!",
                "info@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullNorEmpty(releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Important News, this is a Our company is growing! from info@example.com.", renderedText);
    }

    @Test
    public void testUpdateFieldAndVersioning() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello $headline, this is a $body from $contact.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Initial Headline");
        customFields.put("body", "Initial Body");
        customFields.put("contact", "initial@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("initial");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "initial@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullNorEmpty(releaseId);

        // Verify initial version
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update field
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Verify updated version
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello $headline, this is a $body from $contact.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("headline", "Headline");
        customFields.put("body", "Body");
        customFields.put("contact", "contact@example.com");

        Set<String> tags = new HashSet<>();
        tags.add("lifecycle");

        String releaseId = Main.apiCreateRelease(
                "Headline",
                "Body",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );
        assertNotNullNorEmpty(releaseId);

        // Verify initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update after publishing (should fail)
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Hello $headline, this is a $body from $contact.");
        assertNotNullNorEmpty(templateId);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("headline", "News 1");
        customFields1.put("body", "Body 1");
        customFields1.put("contact", "contact1@example.com");

        Set<String> tags1 = new HashSet<>();
        tags1.add("news");
        tags1.add("tag1");

        String releaseId1 = Main.apiCreateRelease(
                "News 1",
                "Body 1",
                "contact1@example.com",
                customFields1,
                templateId,
                tags1
        );
        assertNotNullNorEmpty(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("headline", "News 2");
        customFields2.put("body", "Body 2");
        customFields2.put("contact", "contact2@example.com");

        Set<String> tags2 = new HashSet<>();
        tags2.add("news");
        tags2.add("tag2");

        String releaseId2 = Main.apiCreateRelease(
                "News 2",
                "Body 2",
                "contact2@example.com",
                customFields2,
                templateId,
                tags2
        );
        assertNotNullNorEmpty(releaseId2);

        // Search with matchAll=false (OR semantics)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("news", "tag2"), false);
        assertTrue(resultsOr.contains(releaseId1));
        assertTrue(resultsOr.contains(releaseId2));

        // Search with matchAll=true (AND semantics)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("news", "tag2"), true);
        assertEquals(List.of(releaseId2), resultsAnd);
    }

    private void assertNotNullNorEmpty(String value) {
        assertNotNullNorEmpty(value, "Expected non-null and non-empty string");
    }

    private void assertNotNullNorEmpty(String value, String message) {
        if (value == null || value.isEmpty()) {
            throw new AssertionError(message);
        }
    }
}