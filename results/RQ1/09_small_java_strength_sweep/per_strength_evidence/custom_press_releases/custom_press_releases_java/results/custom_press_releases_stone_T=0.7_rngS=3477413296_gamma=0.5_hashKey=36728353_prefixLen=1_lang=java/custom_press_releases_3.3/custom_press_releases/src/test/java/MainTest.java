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
        // Create template
        String templateId = Main.apiCreateTemplate("Example Template", "{headline}\n{body}\nContact: {contact}");

        // Create release
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                singletonMap("customField", "customValue"),
                templateId,
                singleton("Audience1")
        );

        // Render release
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Initial Headline\nInitial Body\nContact: Initial Contact";

        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "Initial Contact",
                singletonMap("customField", "customValue"),
                templateId,
                singleton("Audience1")
        );

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertTrue(asList(1, 2, 3).containsAll(versionNumbers));

        // Check current state
        String currentState = Main.apiGetState(releaseId);
        assertEquals("DRAFT", currentState);

        // Submit (transition to REVIEW)
        Main.apiSubmit(releaseId);
        currentState = Main.apiGetState(releaseId);
        assertEquals("REVIEW", currentState);

        // Publish (transition to PUBLISHED)
        Main.apiPublish(releaseId);
        currentState = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", currentState);

        // Check for illegal transition
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Search Template", "{headline}\n{body}\nContact: {contact}");

        // Create two releases with different tags
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "Contact 1",
                emptyMap(),
                templateId,
                asSet("Audience1", "Audience2")
        );

        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "Contact 2",
                emptyMap(),
                templateId,
                asSet("Audience2")
        );

        // AND search (should find only releaseId2)
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(asSet("Audience1", "Audience2"), true);
        assertEquals(singletonList(releaseId1), matchingReleaseIdsAnd);

        // OR search (should find both releaseId1 and releaseId2)
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(asSet("Audience1", "Audience2"), false);
        assertTrue(matchingReleaseIdsOr.containsAll(asList(releaseId1, releaseId2)));

        // AND search with no matches
        List<String> matchingReleaseIdsEmpty = Main.apiSearchByAudience(asSet("Nonexistent"), true);
        assertTrue(matchingReleaseIdsEmpty.isEmpty());

        // OR search with no matches
        List<String> matchingReleaseIdsEmptyOr = Main.apiSearchByAudience(asSet("Nonexistent"), false);
        assertTrue(matchingReleaseIdsEmptyOr.isEmpty());
    }

    private Set<String> asSet(String... elements) {
        return new HashSet<>(asList(elements));
    }

    private List<String> singletonList(String element) {
        return Collections.singletonList(element);
    }
}