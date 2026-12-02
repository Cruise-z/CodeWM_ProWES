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

        // Update in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Draft Headline");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(2));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        String state = Main.apiGetState(releaseId);
        assertEquals("REVIEW", state);

        // Update in REVIEW state
        Main.apiUpdateField(releaseId, "body", "Updated Review Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(3));

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        state = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", state);

        // Ensure no further updates in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "Invalid Change"));

        versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(3)); // No new snapshot due to failure in updating
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");
        String tagA = "tagA";
        String tagB = "tagB";
        String tagC = "tagC";

        String releaseIdA = Main.apiCreateRelease("Release with tagA and tagC", "", "", emptyMap(), templateId, Set.of(tagA, tagC));
        String releaseIdB = Main.apiCreateRelease("Release with tagB", "", "", emptyMap(), templateId, Set.of(tagB));

        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(asSet(tagA, tagC), false);
        assertTrue(matchingReleaseIdsOr.containsAll(singletonList(releaseIdA)));
        
        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(asSet(tagA, tagC), true);
        assertTrue(matchingReleaseIdsAnd.containsAll(singletonList(releaseIdA)));
        
        List<String> noMatchReleaseIds = Main.apiSearchByAudience(asSet(tagA, tagB, tagC), true);
        assertTrue(noMatchReleaseIds.isEmpty());

        List<String> matchAnyReleaseIds = Main.apiSearchByAudience(asSet(tagA, tagC), false);
        assertTrue(matchAnyReleaseIds.size() == 1); 

    }

    @Test
    public void testValidation() {
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}");

        assertThrows(IllegalArgumentException.class, 
                     () -> Main.apiCreateRelease(null, "", "Contact", emptyMap(), templateId, emptySet()));
        assertThrows(IllegalArgumentException.class, 
                     () -> Main.apiCreateRelease("Headline", null, "", emptyMap(), templateId, emptySet()));
        assertThrows(IllegalArgumentException.class, 
                     () -> Main.apiCreateRelease("Headline", "", null, emptyMap(), templateId, emptySet()));
    }
}