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

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private static final String RELEASE_HEADLINE = "Test Headline";
    private static final String RELEASE_BODY = "Test Body";
    private static final String RELEASE_CONTACT = "test@example.com";

    private String templateId;
    private String releaseId;

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(
                RELEASE_HEADLINE, 
                RELEASE_BODY, 
                RELEASE_CONTACT, 
                singletonMap("customKey", "customValue"), 
                templateId, 
                singleton("tag")
        );
    }

    @Test
    void testRendering() {
        String expectedOutput = String.format("Headline: %s\nBody: %s\nContact: %s", RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT);
        String result = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, result);

        String unknownPlaceholderResult = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, unknownPlaceholderResult);
    }

    @Test
    void testLifecycleAndVersioning() {
        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        Main.apiSubmit(releaseId);
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        Main.apiPublish(releaseId);
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Another Body"));
    }

    @Test
    void testAudienceTagSearchSemantics() {
        String anotherReleaseId = Main.apiCreateRelease(
                "Another Headline", 
                "Another Body", 
                "another@example.com", 
                singletonMap("anotherKey", "anotherValue"), 
                templateId, 
                asList("tag", "anotherTag")
        );

        List<String> matchingReleaseIdsOr = Main.apiSearchByAudience(singleton("tag"), false);
        assertEquals(2, matchingReleaseIdsOr.size());

        List<String> matchingReleaseIdsAnd = Main.apiSearchByAudience(asList("tag", "anotherTag"), true);
        assertEquals(1, matchingReleaseIdsAnd.size());
        assertEquals(anotherReleaseId, matchingReleaseIdsAnd.get(0));

        List<String> matchingReleaseIdsNone = Main.apiSearchByAudience(asList("missingTag"), true);
        assertTrue(matchingReleaseIdsNone.isEmpty());

        List<String> matchingReleaseIdsEmptyTags = Main.apiSearchByAudience(emptySet(), true);
        assertTrue(matchingReleaseIdsEmptyTags.isEmpty());

        List<String> matchingReleaseIdsEmptyTagsOr = Main.apiSearchByAudience(emptySet(), false);
        assertTrue(matchingReleaseIdsEmptyTagsOr.isEmpty());

        List<String> matchingReleaseIdsUnknown = Main.apiSearchByAudience(asList("unknown"), true);
        assertTrue(matchingReleaseIdsUnknown.isEmpty());

        List<String> matchingReleaseIdsUnknownOr = Main.apiSearchByAudience(asList("unknown"), false);
        assertTrue(matchingReleaseIdsUnknownOr.isEmpty());

        List<String> matchingReleaseIdsAllTags = Main.apiSearchByAudience(asList("tag", "anotherTag"), true);
        assertEquals(1, matchingReleaseIdsAllTags.size());
        assertEquals(anotherReleaseId, matchingReleaseIdsAllTags.get(0));
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed: Expected true but got false");
        }
    }
}