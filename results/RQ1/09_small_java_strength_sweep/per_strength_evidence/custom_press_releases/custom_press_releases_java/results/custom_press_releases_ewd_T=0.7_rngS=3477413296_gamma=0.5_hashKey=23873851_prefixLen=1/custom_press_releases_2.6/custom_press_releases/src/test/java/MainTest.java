import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String DEFAULT_HEADLINE = "Default Headline";
    private static final String DEFAULT_BODY = "Default Body";
    private static final String DEFAULT_CONTACT = "Default Contact";
    private static final String DEFAULT_TEMPLATE_NAME = "Default Template";
    private static final String DEFAULT_TEMPLATE_TEXT = "{headline} {body} {contact}";

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Render plain-text and verify placeholder substitution
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(DEFAULT_HEADLINE + " " + DEFAULT_BODY + " " + DEFAULT_CONTACT, renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "{headline} {unknown} {contact}";
        templateId = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(DEFAULT_HEADLINE + " {unknown} " + DEFAULT_CONTACT, renderedText);

        // Verify deterministic output
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(DEFAULT_HEADLINE + " {unknown} " + DEFAULT_CONTACT, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>(List.of("tag1", "tag2"));
        String releaseId = Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields, templateId, tags);

        // Update fields to trigger version snapshots
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(4, versionNumbers.size()); // Initial snapshot plus three updates
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit (DRAFT->REVIEW) then publish (REVIEW->PUBLISHED)
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify state transitions
        assertEquals(Main.apiGetState(releaseId), Main.State.PUBLISHED.toString());

        // Verify updates are rejected in PUBLISHED
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Attempted Update");
        });
        assertEquals("Cannot update a published release", exception.getMessage());

        // Verify invalid transitions throw
        Exception submitException = assertThrows(IllegalStateException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Release can only be submitted from DRAFT state", submitException.getMessage());

        Exception publishException = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Release can only be published from REVIEW state", publishException.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create releases with different tags
        String templateId = Main.apiCreateTemplate(DEFAULT_TEMPLATE_NAME, DEFAULT_TEMPLATE_TEXT);

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("tag1", "tag2"));
        Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>(List.of("tag2", "tag3"));
        Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields2, templateId, tags2);

        Map<String, String> customFields3 = new HashMap<>();
        Set<String> tags3 = new HashSet<>(List.of("tag4"));
        Main.apiCreateRelease(DEFAULT_HEADLINE, DEFAULT_BODY, DEFAULT_CONTACT, customFields3, templateId, tags3);

        // Verify OR (matchAll=false) returns any with overlapping tags
        Set<String> searchTagsOr = new HashSet<>(List.of("tag2", "tag4"));
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(3, matchingReleasesOr.size());

        // Verify AND (matchAll=true) returns only those containing all requested tags
        Set<String> searchTagsAnd = new HashSet<>(List.of("tag2", "tag3"));
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleasesAnd.size());

        // Ensure deterministic ordering
        List<String> expectedOrderOr = List.of("RELEASE_1", "RELEASE_2", "RELEASE_3");
        List<String> expectedOrderAnd = List.of("RELEASE_2");
        assertEquals(expectedOrderOr, matchingReleasesOr);
        assertEquals(expectedOrderAnd, matchingReleasesAnd);
    }
}