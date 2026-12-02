import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testApiCreateTemplate() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello ${placeholder}");
        assertEquals("TEMPLATE-1", templateId);
        assertTrue(Main.store.templates.containsKey(templateId));
    }

    @Test
    public void testApiCreateRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello ${placeholder}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "World");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("tag1"));
        assertEquals("RELEASE-1", releaseId);
        assertTrue(Main.store.releases.containsKey(releaseId));
    }

    @Test
    public void testApiRenderPlainText() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello ${placeholder}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "World");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("tag1"));
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello World", renderedText);
    }

    @Test
    public void testApiUpdateField() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello ${placeholder}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "World");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("tag1"));
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");

        Release release = Main.store.releases.get(releaseId);
        assertEquals("Updated Headline", release.headline);
        assertEquals(2, release.versions.size());

        // Ensure the update triggers a new version snapshot
        assertTrue(release.versions.stream()
                                    .anyMatch(v -> v.headline.equals("Updated Headline")));
    }

    @Test
    public void testApiSubmitAndPublish() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello ${placeholder}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "World");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("tag1"));

        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Ensure invalid transitions are rejected
        assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(releaseId));  // Already PUBLISHED
        assertThrows(IllegalArgumentException.class, () -> Main.apiSubmit(releaseId));    // Cannot transition from PUBLISHED

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));
    }

    @Test
    public void testApiGetVersionNumbers() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello ${placeholder}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "World");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, Set.of("tag1"));
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);   // 2 snapshots created for 2 updates
    }

    @Test
    public void testApiSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Template Name", "Hello ${placeholder}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "World");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test@example.com", customFields, templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test@example.com", customFields, templateId, Set.of("tag2"));
        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "test@example.com", customFields, templateId, Set.of("tag3"));

        // Search with matchAll=false
        List<String> results = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertTrue(results.containsAll(Arrays.asList(releaseId1, releaseId2)));
        assertFalse(results.contains(releaseId3));

        // Search with matchAll=false, multiple tags
        results = Main.apiSearchByAudience(Set.of("tag1", "tag3"), false);
        assertTrue(results.containsAll(Arrays.asList(releaseId1, releaseId2, releaseId3)));

        // Search with matchAll=true
        results = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertTrue(results.containsAll(Arrays.asList(releaseId1)));
        assertFalse(results.containsAll(Arrays.asList(releaseId2, releaseId3)));

        // Search with matchAll=true, non-matching tags
        results = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertTrue(results.isEmpty());
    }
}