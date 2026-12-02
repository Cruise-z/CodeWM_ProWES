import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEMPLATE_NAME = "Test Template";
    private final String TEMPLATE_TEXT = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}";
    private final String RELEASE_HEADLINE = "Test Headline";
    private final String RELEASE_BODY = "Test Body";
    private final String RELEASE_CONTACT = "Test Contact";
    private final String TEMPLATE_ID = "1";
    private final String RELEASE_ID = "1";

    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private final Set<String> TAGS = Set.of("tag1", "tag2");

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        CUSTOM_FIELDS.clear();
        CUSTOM_FIELDS.put("custom1", "value1");
        CUSTOM_FIELDS.put("custom2", "value2");
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertEquals(TEMPLATE_ID, templateId);
    }

    @Test
    public void testCreateRelease() {
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, TAGS);
        assertEquals(RELEASE_ID, releaseId);
    }

    @Test
    public void testRenderPlainText() {
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, TAGS);
        String expectedOutput = "Headline: Test Headline, Body: Test Body, Contact: Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedOutput, renderedText);
    }

    @Test
    public void testUpdateField() {
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, TAGS);
        String newBody = "Updated Body";
        Main.apiUpdateField(releaseId, "body", newBody);
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedOutput = "Headline: Test Headline, Body: Updated Body, Contact: Test Contact";
        assertEquals(expectedOutput, renderedText);

        // Check version history
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size()); // Initial and updated version
    }

    @Test
    public void testLifecycleTransitions() {
        String releaseId = Main.apiCreateRelease(RELEASE_HEADLINE, RELEASE_BODY, RELEASE_CONTACT, CUSTOM_FIELDS, TEMPLATE_ID, TAGS);
        
        // Initial state
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure no further updates in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Another update"));

        // Ensure no further transitions from PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testSearchByAudience() {
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", Map.of("custom1", "value1"), TEMPLATE_ID, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", Map.of("custom1", "value1"), TEMPLATE_ID, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", Map.of("custom1", "value1"), TEMPLATE_ID, Set.of("tag3", "tag4"));

        // AND search (matchAll = true)
        List<String> matchedReleasesAnd = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(1, matchedReleasesAnd.size());
        assertEquals(releaseId2, matchedReleasesAnd.get(0));

        // OR search (matchAll = false)
        List<String> matchedReleasesOr = Main.apiSearchByAudience(Set.of("tag2", "tag3"), false);
        assertEquals(2, matchedReleasesOr.size());
        assertTrue(matchedReleasesOr.contains(releaseId2));
        assertTrue(matchedReleasesOr.contains(releaseId3));
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed");
        }
    }
}