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
        releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, emptyMap(), templateId, emptySet());
    }

    @Test
    void testInitialization() {
        assertEquals("1", templateId);
        assertEquals("1", releaseId);
    }

    @Test
    void testRendering() {
        String expectedOutput = String.format("Headline: %s\nBody: %s\nContact: %s", RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT);
        String rendered = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, rendered);

        String unknownPlaceholderText = TEMPLATE_TEXT + "\nExtra: {unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", unknownPlaceholderText);
        String unknownReleaseId = Main.apiCreateRelease("Unknown", "Release", RELEASE_CONTACT, emptyMap(), unknownTemplateId, emptySet());

        String expectedWithUnknown = String.format("Headline: %s\nBody: %s\nContact: %s\nExtra: {unknown}", "Unknown", "Release", RELEASE_CONTACT);
        String renderedWithUnknown = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals(expectedWithUnknown, renderedWithUnknown);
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
        assertEquals(3, versions.size());

        Main.apiPublish(releaseId);
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versions.size());

        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Should Fail"));

        String finalState = Main.apiGetState(releaseId);
        assertEquals("PUBLISHED", finalState);
    }

    @Test
    void testAudienceTagSearch() {
        String taggedReleaseId = Main.apiCreateRelease("Tagged", "Release", RELEASE_CONTACT, emptyMap(), templateId, Set.of("tagA", "tagB"));

        List<String> matchingAll = Main.apiSearchByAudience(Set.of("tagA"), true);
        assertEquals(1, matchingAll.size());
        assertTrue(matchingAll.contains(taggedReleaseId));

        List<String> matchingAny = Main.apiSearchByAudience(Set.of("tagA", "tagC"), false);
        assertEquals(2, matchingAny.size());
        assertTrue(matchingAny.contains(taggedReleaseId));
        assertTrue(matchingAny.contains(releaseId));

        List<String> matchingMultipleAll = Main.apiSearchByAudience(Set.of("tagA", "tagB"), true);
        assertEquals(1, matchingMultipleAll.size());
        assertTrue(matchingMultipleAll.contains(taggedReleaseId));

        List<String> noMatch = Main.apiSearchByAudience(Set.of("tagX"), true);
        assertTrue(noMatch.isEmpty());

        List<String> noMatchAny = Main.apiSearchByAudience(emptySet(), true);
        assertTrue(noMatchAny.isEmpty());

        List<String> matchAllWithEmptyTags = Main.apiSearchByAudience(emptySet(), false);
        assertEquals(2, matchAllWithEmptyTags.size());
        assertTrue(matchAllWithEmptyTags.contains(taggedReleaseId));
        assertTrue(matchAllWithEmptyTags.contains(releaseId));
    }
}