import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeAll
    static void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    void testInitialization() {
        assertDoesNotThrow((Executable) Main::resetInMemoryStore);
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body} -- {contact}");
        assertNotNull(templateId);

        Map<String, String> customFields = Map.of();
        Set<String> tags = Set.of();
        String releaseId = Main.apiCreateRelease("Initial", "Content", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);
        assertEquals("DRAFT", Main.apiGetState(releaseId));
    }

    @Test
    void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body} -- {contact}");

        // Create a release
        String releaseId = Main.apiCreateRelease("Initial", "Content", "test@example.com", Map.of(), templateId, Set.of());
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Invalid state transitions
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.apiUpdateField(null, "headline", "Invalid key"));

        // Submit and publish
        assertDoesNotThrow(() -> Main.apiSubmit(releaseId));
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        assertDoesNotThrow(() -> Main.apiPublish(releaseId));
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no updates after publishing
        assertThrowsExactly(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated headline"));

        // Verify version history
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());
    }

    @Test
    void testPlaceholderSubstitution() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body} -- {contact}\nCustom: {fieldA}");
        String releaseId = Main.apiCreateRelease("Initial", "Content", "test@example.com", Map.of(), templateId, Set.of());

        assertEquals("Initial\nContent -- test@example.com\nCustom: \n", Main.apiRenderPlainText(releaseId));
        assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "headline", "Updated headline"));
        assertEquals("Updated headline\nContent -- test@example.com\nCustom: \n", Main.apiRenderPlainText(releaseId));
        assertDoesNotThrow(() -> Main.apiUpdateField(releaseId, "fieldA", "Value A"));
        assertEquals("Updated headline\nContent -- test@example.com\nCustom: Value A\n", Main.apiRenderPlainText(releaseId));
    }

    @Test
    void testSearchByAudience() {
        String templateId = Main.apiCreateTemplate("Test Template", "{headline}\n{body} -- {contact}");

        // Create several releases with different tags
        String rel1Id = Main.apiCreateRelease("Rel1 Headline", "Content", "test@example.com", Map.of(), templateId, Set.of("A", "B", "C"));
        String rel2Id = Main.apiCreateRelease("Rel2 Headline", "Content", "test@example.com", Map.of(), templateId, Set.of("A"));
        String rel3Id = Main.apiCreateRelease("Rel3 Headline", "Content", "test@example.com", Map.of(), templateId, Set.of());

        // Test search with AND
        List<String> matchesAnd = Main.apiSearchByAudience(Set.of("A", "B"), true);
        assertEquals(List.of(rel1Id), matchesAnd);

        // Test search with OR
        List<String> matchesOr = Main.apiSearchByAudience(Set.of("A", "D"), false);
        assertEquals(List.of(rel1Id, rel2Id), matchesOr);

        // Test search with empty set (should return none)
        List<String> matchesNone = Main.apiSearchByAudience(Collections.emptySet(), true);
        assertEquals(List.of(), matchesNone);

        List<String> matchesAny = Main.apiSearchByAudience(Collections.emptySet(), false);
        assertEquals(List.of(), matchesAny);

        // Test search with tag that does not exist in any release
        List<String> matchesNonExistentTag = Main.apiSearchByAudience(Collections.singleton("XYZ"), false);
        assertEquals(List.of(), matchesNonExistentTag);
    }
}