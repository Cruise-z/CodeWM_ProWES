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

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Default Template", "{headline}\n{body}\nContact: {contact}");
        releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "contact@example.com", singletonMap("customField", "customValue"), templateId, singleton("audienceTag"));
    }

    @Test
    public void testInitializationAndRendering() {
        // Initial state checks
        assertEquals("DRAFT", Main.apiGetState(releaseId));
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(1));

        // Render and verify placeholder substitution
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Initial Headline\nInitial Body\nContact: contact@example.com", renderedText);

        // Update field and verify versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertTrue(Main.apiGetVersionNumbers(releaseId).contains(2));

        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nInitial Body\nContact: contact@example.com", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Transition through lifecycle states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates possible in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Should fail"));

        // Ensure invalid transitions throw exceptions
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate("Another Template", "{headline}\n{body}");
        String newReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another_contact@example.com", emptyMap(), templateId, emptySet());

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(newReleaseId)); // From DRAFT to PUBLISHED
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String anotherTemplateId = Main.apiCreateTemplate("Third Template", "{headline}\n{body}");
        String anotherReleaseId = Main.apiCreateRelease("Different Headline", "Different Body", "different_contact@example.com", singletonMap("customField2", "customValue2"), anotherTemplateId, Set.of("tagA", "tagB"));

        // AND search (matchAll=true)
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(Set.of("tagA", "tagB"), true);
        assertEquals(1, matchingReleaseIdsAnd.size());
        assertTrue(matchingReleaseIdsAnd.contains(anotherReleaseId));

        // OR search (matchAll=false)
        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(Set.of("tagA", "audienceTag"), false);
        assertTrue(matchingReleaseIdsOr.contains(anotherReleaseId));
        assertTrue(matchingReleaseIdsOr.contains(releaseId));
        assertEquals(2, matchingReleaseIdsOr.size());

        // Empty tag set should return all releases
        List<String> matchingReleaseIdsEmpty = Main.apiSearchByAudience(emptySet(), false);
        assertTrue(matchingReleaseIdsEmpty.contains(anotherReleaseId));
        assertTrue(matchingReleaseIdsEmpty.contains(releaseId));
        assertEquals(2, matchingReleaseIdsEmpty.size());

        // Non-matching tags should return no results
        List<String> matchingReleaseIdsNone = Main.apiSearchByAudience(Set.of("tagX"), false);
        assertTrue(matchingReleaseIdsNone.isEmpty());

        // Deterministic ordering check
        List<String> orderedMatchingReleaseIds = Main.apiSearchByAudience(emptySet(), false);
        List<String> expectedOrder = asList(releaseId, anotherReleaseId);
        assertEquals(expectedOrder, orderedMatchingReleaseIds);
    }
}