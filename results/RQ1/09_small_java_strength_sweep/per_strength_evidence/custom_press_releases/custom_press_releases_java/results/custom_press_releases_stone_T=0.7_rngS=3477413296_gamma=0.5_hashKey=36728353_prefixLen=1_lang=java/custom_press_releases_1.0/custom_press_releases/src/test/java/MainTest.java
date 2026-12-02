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
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate("Test Template", "This is a ${placeholder} template.");
        assertEquals("T1", templateId);
    }

    @Test
    public void testReleaseCreationAndRendering() {
        String templateId = Main.apiCreateTemplate("Test Template", "This is a ${placeholder} template with ${headline} and ${body}.");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("placeholder", "custom");

        Set<String> tags = new HashSet<>();
        tags.add("audience1");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        assertEquals("R1", releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("This is a custom template with Test Headline and Test Body.", renderedText);
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "Template Text");
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Headline", "Body", "Contact", new HashMap<>(), templateId, tags);

        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit should change state to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish should change state to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Updates should be rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "New Headline"));

        // Publishing again should throw an exception
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testVersioningOnFieldUpdate() {
        String templateId = Main.apiCreateTemplate("Test Template", "Template Text");
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, tags);

        // Initial version should be 1
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versions);

        // Update headline should create a new version
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versions);

        // Update body should create another version
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versions);
    }

    @Test
    public void testTagSearch() {
        String templateId = Main.apiCreateTemplate("Test Template", "Template Text");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");
        tags3.add("tag4");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", new HashMap<>(), templateId, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", new HashMap<>(), templateId, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", new HashMap<>(), templateId, tags3);

        // Search for releases with tag2 (OR semantics)
        List<String> results = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(results.containsAll(List.of(releaseId1, releaseId2)));

        // Search for releases with tag2 and tag3 (AND semantics)
        results = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(List.of(releaseId2), results);

        // Search for releases with tag4 (OR semantics)
        results = Main.apiSearchByAudience(Set.of("tag4"), false);
        assertEquals(List.of(releaseId3), results);

        // Search for releases with non-existent tag (OR semantics)
        results = Main.apiSearchByAudience(Set.of("nonexistent"), false);
        assertTrue(results.isEmpty());

        // Search for releases with non-existent tag (AND semantics)
        results = Main.apiSearchByAudience(Set.of("nonexistent"), true);
        assertTrue(results.isEmpty());
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("", "Body", "Contact", new HashMap<>(), "T1", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Headline", "", "Contact", new HashMap<>(), "T1", new HashSet<>()));
        assertThrows(IllegalArgumentException.class, () -> Main.apiCreateRelease("Headline", "Body", "", new HashMap<>(), "T1", new HashSet<>()));

        String templateId = Main.apiCreateTemplate("Test Template", "Template Text");
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Headline", "Body", "Contact", new HashMap<>(), templateId, tags);

        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "body", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "contact", ""));
    }
}