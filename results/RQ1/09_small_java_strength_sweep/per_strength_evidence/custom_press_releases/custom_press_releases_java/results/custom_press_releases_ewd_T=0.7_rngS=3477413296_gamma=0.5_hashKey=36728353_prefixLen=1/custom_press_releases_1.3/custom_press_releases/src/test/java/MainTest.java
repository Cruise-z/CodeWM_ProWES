import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Hello ${headline}! Here is the body: ${body}. Contact us at: ${contact}. Extra: ${extra}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String TEMPLATE_ID = "T1";
    private static final String RELEASE_ID = "R1";
    private static final Map<String, String> CUSTOM_FIELDS = Map.of("extra", "Extra Info");
    private static final Set<String> TAGS = Set.of("tag1", "tag2");

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testDeterministicInitializationAndRendering() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertEquals(TEMPLATE_ID, templateId);

        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertEquals(RELEASE_ID, releaseId);

        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = "Hello Test Headline! Here is the body: Test Body. Contact us at: Test Contact. Extra: Extra Info";
        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure updates are rejected after publishing
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "body", "New Body");
        });
        assertEquals("Cannot update fields for a published release.", exception.getMessage());

        // Ensure invalid transitions are rejected
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Cannot publish a non-review release.", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", Map.of(), templateId, Set.of("tag1", "tag2"));
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", Map.of(), templateId, Set.of("tag2", "tag3"));
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", Map.of(), templateId, Set.of("tag1", "tag3"));

        // OR search (matchAll=false)
        List<String> resultsOr = Main.apiSearchByAudience(Set.of("tag1"), false);
        assertTrue(resultsOr.containsAll(List.of(releaseId1, releaseId3)));

        resultsOr = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertTrue(resultsOr.containsAll(List.of(releaseId1, releaseId2)));

        // AND search (matchAll=true)
        List<String> resultsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag2"), true);
        assertEquals(List.of(releaseId1), resultsAnd);

        resultsAnd = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(List.of(releaseId2), resultsAnd);
    }
}