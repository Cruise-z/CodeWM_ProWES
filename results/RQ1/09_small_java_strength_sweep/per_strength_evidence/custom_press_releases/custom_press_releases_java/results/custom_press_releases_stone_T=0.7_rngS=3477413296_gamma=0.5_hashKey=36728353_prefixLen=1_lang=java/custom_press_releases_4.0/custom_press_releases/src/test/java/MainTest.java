import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static java.util.Collections.emptyMap;
import static java.util.Collections.emptySet;
import static java.util.Collections.singleton;
import static java.util.Collections.singletonMap;
import static java.util.Collections.singletonList;
import static java.util.Arrays.asSet;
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
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", emptyMap(), templateId, emptySet());

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Initial Headline, Body: Initial Body, Contact: Initial Contact", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Draft Headline", "Draft Body", "Draft Contact", emptyMap(), templateId, emptySet());

        // Update fields and verify version snapshots
        Main.apiUpdateField(releaseId, "headline", "Revised Headline");
        Main.apiUpdateField(releaseId, "body", "Revised Body");

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(2));

        // Transition through states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates possible
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Final Headline"));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId)); // Already in PUBLISHED
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        
        String releaseId1 = Main.apiCreateRelease("Release 1 Headline", "Release 1 Body", "Release 1 Contact", singletonMap("customKey", "customValue"), templateId, asSet("tagA"));
        String releaseId2 = Main.apiCreateRelease("Release 2 Headline", "Release 2 Body", "Release 2 Contact", singletonMap("customKey", "customValue"), templateId, asSet("tagB", "tagA"));
        String releaseId3 = Main.apiCreateRelease("Release 3 Headline", "Release 3 Body", "Release 3 Contact", singletonMap("customKey", "customValue"), templateId, asSet("tagB"));

        List<String> searchResultOr = Main.apiSearchByAudience(asSet("tagA"), false);
        assertTrue(searchResultOr.containsAll(asList(releaseId1, releaseId2)));

        List<String> searchResultAnd = Main.apiSearchByAudience(asSet("tagA", "tagB"), true);
        assertTrue(searchResultAnd.containsAll(singletonList(releaseId2)));

        List<String> searchResultNone = Main.apiSearchByAudience(asSet("tagX"), false);
        assertTrue(searchResultNone.isEmpty());

        List<String> searchResultExactMatch = Main.apiSearchByAudience(asSet("tagA"), true);
        assertTrue(searchResultExactMatch.containsAll(singletonList(releaseId1)));
    }
}