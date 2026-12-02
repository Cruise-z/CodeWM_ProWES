import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {NAME}, {HEADLINE}. Body: {BODY}. Contact: {CONTACT}");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("NAME", "Alice");
        Set<String> tags = new HashSet<>();
        tags.add("test");
        tags.add("example");

        String releaseId = Main.apiCreateRelease(
                "Welcome to the Test",
                "This is a test body.",
                "contact@example.com",
                customFields,
                templateId,
                tags
        );

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, Welcome to the Test. Body: This is a test body. Contact: contact@example.com", renderedText);

        // Update a field and check the rendered text
        Main.apiUpdateField(releaseId, "BODY", "Updated test body.");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Alice, Welcome to the Test. Body: Updated test body. Contact: contact@example.com", renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Hello {UNKNOWN}, {HEADLINE}. Body: {BODY}. Contact: {CONTACT}";
        String unknownTemplateId = Main.apiCreateTemplate("Template with Unknown", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease(
                "Welcome to the Test",
                "This is a test body.",
                "contact@example.com",
                new HashMap<>(),
                unknownTemplateId,
                new HashSet<>()
        );

        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Hello {UNKNOWN}, Welcome to the Test. Body: This is a test body. Contact: contact@example.com", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Hello {HEADLINE}. Body: {BODY}. Contact: {CONTACT}");

        // Create a release
        Set<String> tags = new HashSet<>();
        tags.add("test");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial Body",
                "contact@example.com",
                new HashMap<>(),
                templateId,
                tags
        );

        // Check initial state and version
        assertEquals(Main.State.DRAFT.toString(), Main.apiGetState(releaseId));
        assertEquals(List.of(1), Main.apiGetVersionNumbers(releaseId));

        // Update fields and check version
        Main.apiUpdateField(releaseId, "HEADLINE", "Updated Headline");
        assertEquals(List.of(1, 2), Main.apiGetVersionNumbers(releaseId));

        // Submit and check state and reject further updates in REVIEW
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "BODY", "Should Fail"));

        // Publish and check state and reject further updates in PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template 1", "Hello {HEADLINE}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "Hello {BODY}");

        // Create releases
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");
        String releaseId1 = Main.apiCreateRelease(
                "Headline 1",
                "Body 1",
                "contact@example.com",
                new HashMap<>(),
                templateId1,
                tags1
        );

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");
        String releaseId2 = Main.apiCreateRelease(
                "Headline 2",
                "Body 2",
                "contact@example.com",
                new HashMap<>(),
                templateId2,
                tags2
        );

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(List.of(releaseId1), resultsAnd);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag2");
        searchTagsOr.add("tag3");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(List.of(releaseId1, releaseId2), resultsOr);
    }
}