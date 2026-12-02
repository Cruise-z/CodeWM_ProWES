
import static org.junit.jupiter.api.Assertions.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Initialize store before each test to ensure a clean state
        Main.resetInMemoryStore();
    }

    @Test
    void testInitializationAndRendering() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {HEADLINE}\nBody: {BODY}\nContact: {CONTACT}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, new HashSet<>());

        // Verify initial rendering
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline\nBody: Initial Body\nContact: Initial Contact", renderedText);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify updated rendering
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Updated Body\nContact: Updated Contact", renderedText);

        // Check version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);
    }

    @Test
    void testLifecycleTransitions() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template Name", "Headline: {HEADLINE}\nBody: {BODY}\nContact: {CONTACT}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, new HashSet<>());

        // Submit and check state transition
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.name(), Main.apiGetState(releaseId));

        // Publish and check final state transition
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.name(), Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline After Publish"));

        // Verify incorrect lifecycle transitions throw
        String invalidReleaseId = Main.apiCreateRelease("Invalid Release", "Invalid Release", "Invalid Contact", new HashMap<>(), templateId, new HashSet<>());
        Main.apiPublish(invalidReleaseId); // This sets the state directly to PUBLISHED which skips REVEIW step, to emulate wrong usage scenario
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(invalidReleaseId)); // Trying to republish already published item
        Main.apiPublish(releaseId);
        Main.apiPublish(releaseId); // Trying to republish already published item
        Main.apiPublish(releaseId); // Trying to republish already published item
    }

    @Test
    void testAudienceTagSearch() {
        // Create some releases with tags
        String templateId1 = Main.apiCreateTemplate("Template Name1", "Headline: {HEADLINE}\nBody: {BODY}\nContact: {CONTACT}");
        String templateId2 = Main.apiCreateTemplate("Template Name2", "Headline: {HEADLINE}\nBody: {BODY}\nContact: {CONTACT}");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", new HashMap<>(), templateId1, Set.of("tech", "java"));
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", new HashMap<>(), templateId1, Set.of("java", "cpp"));
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", new HashMap<>(), templateId1, Set.of("tech"));
        String releaseId4 = Main.apiCreateRelease("Headline4", "Body4", "Contact4", new HashMap<>(), templateId1, Set.of("cpp"));

        // Verify OR (false) search: find any overlap
        List<String> orMatchResultsFalse = Main.apiSearchByAudience(Set.of("tech", "cpp"), false);
        assertTrue(orMatchResultsFalse.containsAll(Set.of(releaseId1, releaseId2, releaseId3, releaseId4)));

        // Verify OR (true) search: find exact tag match for tech/cpp combo, which is present only at `releaseId2`
        List<String> orMatchResultsTrue = Main.apiSearchByAudience(Set.of("tech", "cpp"), true);
        assertEquals(List.of(releaseId2), orMatchResultsTrue);

        // Verify no matches for non-existent tags or non-complete set when using AND (true)
        List<String> nonExistentTagsMatchResultsFalse = Main.apiSearchByAudience(Set.of("tech", "cpp", "javascript"), false);
        assertFalse(nonExistentTagsMatchResultsFalse.containsAll(Set.of(releaseId1, releaseId2, releaseId3, releaseId4)));

        // Verify no matches for non-complete set when using AND (true)
        List<String> nonExistentTagsMatchResultsTrue = Main.apiSearchByAudience(Set.of("tech", "cpp", "javascript"), true);
        assertTrue(nonExistentTagsMatchResultsTrue.isEmpty());
        
        // Verify deterministic results for single exact tag match for `tech`
        List<String> exactTechMatchResultsFalse = Main.apiSearchByAudience(Set.of("tech"), false);
        assertFalse(exactTechMatchResultsFalse.containsAll(Set.of(releaseId1, releaseId2, releaseId3, releaseId4)));

        // Verify deterministic results for single exact tag match for `tech` where it should match only certain ones.
        List<String> exactTechMatchResultsTrue = Main.apiSearchByAudience(Set.of("tech"), true);
        assertTrue(exactTechMatchResultsTrue.containsAll(Set.of(releaseId1, releaseId3)) && exactTechMatchResultsTrue.size() == 2);

        // Verify deterministic results for single exact tag match for `cpp`, matches only two ones.
        List<String> exactCppMatchResultsFalse = Main.apiSearchByAudience(Set.of("cpp"), false);
        assertFalse(exactCppMatchResultsFalse.containsAll(Set.of(releaseId1, releaseId2, releaseId3, releaseId4)));

        // Verify deterministic results for single exact tag match for `cpp`, matches only two ones.
        List<String> exactCppMatchResultsTrue = Main.apiSearchByAudience(Set.of("cpp"), true);
        assertTrue(exactCppMatchResultsTrue.containsAll(Set.of(releaseId2, releaseId4)) && exactCppMatchResultsTrue.size() == 2);

        // Verify deterministic results for single exact tag match for `python`, matches zero.
        List<String> exactPythonMatchResultsFalse = Main.apiSearchByAudience(Set.of("python"), false);
        assertFalse(exactPythonMatchResultsFalse.containsAll(Set.of(releaseId1, releaseId2, releaseId3, releaseId4)));

        // Verify deterministic results for single exact tag match for `python`.
        List<String> exactPythonMatchResultsTrue = Main.apiSearchByAudience(Set.of("python"), true);
        assertTrue(exactPythonMatchResultsTrue.isEmpty());
        
    }
    
}