import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final Map<String, String> defaultCustomFields = new HashMap<>();

    @BeforeEach
    void setUp() {
        Main.resetInMemoryStore(); // Ensure clean setup
    }

    @Test
    void testInitializationAndRendering() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Hello World", "This is the body", "support@example.com",
                                               defaultCustomFields, templateId, Set.of("general", "tech"));

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello World\nThis is the body\nContact: support@example.com", renderedText);

        // Update field and verify rendering changes
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Updated Headline\nThis is the body\nContact: support@example.com", renderedText);
    }

    @Test
    void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "{headline}\n{body}\nContact: {contact}");
        String releaseId = Main.apiCreateRelease("Hello World", "This is the body", "support@example.com",
                                               defaultCustomFields, templateId, Set.of("general", "tech"));

        List<Integer> versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versions.size());

        Main.apiUpdateField(releaseId, "body", "Updated Body");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versions.size());

        Main.apiUpdateField(releaseId, "contact", "new.support@example.com");
        versions = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versions.size());

        // Transition through states
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates in PUBLISHED state
        assertThrows(IllegalStateException.class,
                     () -> Main.apiUpdateField(releaseId, "body", "Should Fail"));

        // Ensure invalid transitions are blocked
        String anotherReleaseId = Main.apiCreateRelease("Another Title", "Another Body", "another@example.com",
                                                      defaultCustomFields, templateId, Set.of("general"));
        assertThrows(IllegalStateException.class,
                     () -> Main.apiPublish(anotherReleaseId)); // From DRAFT to PUBLISHED
    }

    @Test
    void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate("DefaultTemplate", "{headline}\n{body}\nContact: {contact}");

        String releaseId1 = Main.apiCreateRelease("Title1", "Body1", "support1@example.com",
                                                  Collections.emptyMap(), templateId, Set.of("general", "tech"));
        String releaseId2 = Main.apiCreateRelease("Title2", "Body2", "support2@example.com",
                                                  Collections.emptyMap(), templateId, Set.of("general", "health"));
        String releaseId3 = Main.apiCreateRelease("Title3", "Body3", "support3@example.com",
                                                  Collections.emptyMap(), templateId, Set.of("business"));

        // AND search
        List<String> matchingReleaseIds = Main.apiSearchByAudience(Set.of("general", "tech"), true);
        assertEquals(1, matchingReleaseIds.size());
        assertTrue(matchingReleaseIds.contains(releaseId1));

        // OR search
        matchingReleaseIds = Main.apiSearchByAudience(Set.of("general", "health"), false);
        assertEquals(2, matchingReleaseIds.size());
        assertTrue(matchingReleaseIds.containsAll(Arrays.asList(releaseId1, releaseId2)));

        // No match found
        matchingReleaseIds = Main.apiSearchByAudience(Set.of("science"), true);
        assertTrue(matchingReleaseIds.isEmpty());

        // Empty tag set should match all releases
        matchingReleaseIds = Main.apiSearchByAudience(Collections.emptySet(), true);
        assertEquals(3, matchingReleaseIds.size());

        // Exact tag set matching
        matchingReleaseIds = Main.apiSearchByAudience(Set.of("business"), true);
        assertEquals(1, matchingReleaseIds.size());
        assertTrue(matchingReleaseIds.contains(releaseId3));
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed: Expected condition to be true.");
        }
    }
}