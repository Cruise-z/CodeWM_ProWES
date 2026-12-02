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
        String templateId = Main.apiCreateTemplate("Default Template", "Headline: {{headline}}\nBody: {{body}}\nContact: {{contact}}");
        String releaseId = Main.apiCreateRelease("Hello World", "This is the body", "support@example.com", singletonMap("customKey", "customValue"), templateId, singleton("tagA"));
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedOutput = "Headline: Hello World\nBody: This is the body\nContact: support@example.com";
        assertEquals(expectedOutput, renderedText);

        // Update field and test rendering again
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        expectedOutput = "Headline: Updated Headline\nBody: This is the body\nContact: support@example.com";
        assertEquals(expectedOutput, renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholderId = Main.apiCreateTemplate("Template with unknown placeholder", "Headline: {{unknownPlaceholder}}");
        String unknownReleaseId = Main.apiCreateRelease("Another Title", "Another Body", "another@contact.com", emptyMap(), templateWithUnknownPlaceholderId, emptySet());
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        String unknownExpectedOutput = "Headline: {{unknownPlaceholder}}";
        assertEquals(unknownExpectedOutput, unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("Lifecycle Template", "Headline: {{headline}}");
        String releaseId = Main.apiCreateRelease("Initial Headline", "", "", emptyMap(), templateId, emptySet());

        // Initial state
        String initialState = Main.apiGetState(releaseId);
        assertEquals("DRAFT", initialState);

        // Update field in DRAFT state
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(2));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        String postSubmitState = Main.apiGetState(releaseId);
        assertEquals("REVIEW", postSubmitState);
        
        // Update field in REVIEW state
        Main.apiUpdateField(releaseId, "headline", "Final Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertTrue(versions.contains(3));

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        String postPublishState = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", postPublishState);

        // Attempt to update field in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Should Fail"));

        // Attempt illegal transition
        assertThrows(IllegalStateException.class, () -> Main.transitionState(releaseId, Main.State.DRAFT));
        assertThrows(IllegalStateException.class, () -> Main.transitionState(releaseId, Main.State.REVIEW));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("Searchable Template", "");

        String releaseIdA = Main.apiCreateRelease("Title A", "", "", emptyMap(), templateId, Set.of("tagA"));
        String releaseIdB = Main.apiCreateRelease("Title B", "", "", emptyMap(), templateId, Set.of("tagB", "tagA"));
        String releaseIdC = Main.apiCreateRelease("Title C", "", "", emptyMap(), templateId, Set.of("tagB"));

        List<String> matchAny = Main.apiSearchByAudience(Set.of("tagA"), false);
        assertTrue(matchAny.containsAll(asList(releaseIdA, releaseIdB)));

        List<String> matchAll = Main.apiSearchByAudience(Set.of("tagA", "tagB"), true);
        assertTrue(matchAll.containsAll(singleton(releaseIdB)));
        
        List<String> noMatch = Main.apiSearchByAudience(Set.of("tagX"), false);
        assertTrue(noMatch.isEmpty());

        List<String> matchAllNone = Main.apiSearchByAudience(Set.of("tagX", "tagA"), true);
        assertTrue(matchAllNone.isEmpty());

        List<String> matchAllSingleTag = Main.apiSearchByAudience(Set.of("tagB"), true);
        assertTrue(matchAllSingleTag.containsAll(singleton(releaseIdC)));

        List<String> matchAnyEmptyTags = Main.apiSearchByAudience(emptySet(), false);
        assertTrue(matchAnyEmptyTags.containsAll(asList(releaseIdA, releaseIdB, releaseIdC)));

        List<String> matchAllEmptyTags = Main.apiSearchByAudience(emptySet(), true);
        assertTrue(matchAllEmptyTags.containsAll(asList(releaseIdA, releaseIdB, releaseIdC)));

        List<String> matchAnyOneTrueTag = Main.apiSearchByAudience(Set.of("tagA"), true);
        assertTrue(matchAnyOneTrueTag.containsAll(singleton(releaseIdA)));
    }
}