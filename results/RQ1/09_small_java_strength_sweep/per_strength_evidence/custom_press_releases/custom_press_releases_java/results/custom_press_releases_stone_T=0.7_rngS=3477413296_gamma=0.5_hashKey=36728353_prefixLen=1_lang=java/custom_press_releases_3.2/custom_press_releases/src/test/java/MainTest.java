import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static java.util.Collections.singleton;
import static java.util.Collections.singletonMap;
import static java.util.Arrays.asList;
import static java.util.Collections.emptyMap;
import static java.util.Collections.emptySet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        String templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customKey", "customValue");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                customFields,
                templateId,
                singleton("AudienceA")
        );

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Initial Headline\nInitial Body\nContact: contact@example.com";

        assertEquals(expectedText, renderedText);

        // Update field and verify rendering again
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        renderedText = Main.apiRenderPlainText(releaseId);
        expectedText = "Initial Headline\nUpdated Body\nContact: contact@example.com";

        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                emptyMap(),
                templateId,
                singleton("AudienceB")
        );

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(1));

        // Update field and verify versioning
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(2));

        // Submit and verify state change
        Main.apiSubmit(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        // Publish and verify state change
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Ensure no further updates allowed
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Another Body"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already in published state
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Search Template", "{headline}\n{body}\nContact: {contact}");

        String releaseIdA = Main.apiCreateRelease(
                "Headline A",
                "Body A",
                "contactA@example.com",
                emptyMap(),
                templateId,
                asSet("AudienceX", "AudienceY")
        );

        String releaseIdB = Main.apiCreateRelease(
                "Headline B",
                "Body B",
                "contactB@example.com",
                emptyMap(),
                templateId,
                asSet("AudienceY", "AudienceZ")
        );

        String releaseIdC = Main.apiCreateRelease(
                "Headline C",
                "Body C",
                "contactC@example.com",
                emptyMap(),
                templateId,
                asSet("AudienceX")
        );

        // OR Search (matchAll = false)
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(asSet("AudienceY"), false);
        assertTrue(matchingReleaseIdsOr.containsAll(asList(releaseIdA, releaseIdB)));

        // AND Search (matchAll = true)
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(asSet("AudienceX", "AudienceY"), true);
        assertTrue(matchingReleaseIdsAnd.contains(releaseIdA));

        List<String> noMatchReleaseIds = Main.apiSearchByAudience(asSet("Nonexistent"), true);
        assertTrue(noMatchReleaseIds.isEmpty());

        List<String> emptyTagSearch = Main.apiSearchByAudience(emptySet(), false);
        assertTrue(emptyTagSearch.isEmpty());

        List<String> emptyTagSearchMatchAll = Main.apiSearchByAudience(emptySet(), true);
        assertTrue(emptyTagSearchMatchAll.containsAll(asList(releaseIdA, releaseIdB, releaseIdC)));
    }

    private Set<String> asSet(String... elements) {
        return new HashSet<>(asList(elements));
    }
}