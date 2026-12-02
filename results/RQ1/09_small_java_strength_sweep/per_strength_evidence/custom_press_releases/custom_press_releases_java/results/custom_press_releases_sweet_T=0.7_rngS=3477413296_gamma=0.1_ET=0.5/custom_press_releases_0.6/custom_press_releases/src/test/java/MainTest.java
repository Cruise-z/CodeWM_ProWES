import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TEMPLATE_NAME = "Test Template";
    private static final String TEMPLATE_TEXT = "Headline: {{headline}}, Body: {{body}}, Contact: {{contact}}, Custom: {{customField}}";
    private static final String HEADLINE = "Test Headline";
    private static final String BODY = "Test Body";
    private static final String CONTACT = "Test Contact";
    private static final String CUSTOM_FIELD_KEY = "customField";
    private static final String CUSTOM_FIELD_VALUE = "Custom Value";

    private String templateId;
    private String releaseId;

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
        templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        releaseId = Main.apiCreateRelease(
                HEADLINE,
                BODY,
                CONTACT,
                Map.of(CUSTOM_FIELD_KEY, CUSTOM_FIELD_VALUE),
                templateId,
                Set.of("tag1", "tag2")
        );
    }

    @Test
    public void testBootstrapAndRendering() {
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = String.format("Headline: %s, Body: %s, Contact: %s, Custom: %s", HEADLINE, BODY, CONTACT, CUSTOM_FIELD_VALUE);
        assertEquals(expectedText, renderedText);

        // Check unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Unknown: {{unknown}}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease(
                HEADLINE,
                BODY,
                CONTACT,
                new HashMap<>(),
                unknownTemplateId,
                new HashSet<>()
        );
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Unknown: {{unknown}}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, CUSTOM_FIELD_KEY, "Updated Custom Value");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Check that updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "New Body"));
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Check that invalid transitions throw exceptions
        Main.resetInMemoryStore();
        releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, new HashMap<>(), templateId, new HashSet<>());

        Main.apiSubmit(releaseId);
        exception = assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertEquals("Can only submit from DRAFT state", exception.getMessage());

        Main.apiPublish(releaseId);
        exception = assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertEquals("Can only publish from REVIEW state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        String releaseId2 = Main.apiCreateRelease(
                "Another Headline",
                "Another Body",
                "Another Contact",
                new HashMap<>(),
                templateId,
                Set.of("tag1", "tag3")
        );

        // Search with matchAll = false (OR semantics)
        List<String> releaseIdsOr = Main.apiSearchByAudience(Set.of("tag1", "tag4"), false);
        assertEquals(List.of(releaseId, releaseId2), releaseIdsOr);

        // Search with matchAll = true (AND semantics)
        List<String> releaseIdsAnd = Main.apiSearchByAudience(Set.of("tag1", "tag3"), true);
        assertEquals(List.of(releaseId2), releaseIdsAnd);

        // Search with no matches
        List<String> releaseIdsNoMatch = Main.apiSearchByAudience(Set.of("tag4", "tag5"), true);
        assertTrue(releaseIdsNoMatch.isEmpty());
    }
}