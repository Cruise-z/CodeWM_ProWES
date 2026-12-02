
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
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
        String templateId = Main.apiCreateTemplate("Example Template", "Hello {name}, check out our new release: {headline}. Contact us at {contact}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("name", "Jane Doe");
        Set<String> tags = new HashSet<>();
        tags.add("announcements");
        tags.add("beta");
        String releaseId = Main.apiCreateRelease("New Feature Released", "Our new feature is now available!", "jane.doe@example.com", customFields, templateId, tags);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello Jane Doe, check out our new release: New Feature Released. Contact us at jane.doe@example.com.", renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Release {headline}: {body}.");

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Release", "Our initial release is here!", "support@example.com", customFields, templateId, tags);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Our updated release is here!");

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify that further updates are rejected
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId = Main.apiCreateTemplate("Example Template", "Release {headline}: {body}.");

        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = new HashSet<>();
        tags1.add("announcements");
        tags1.add("beta");
        Main.apiCreateRelease("Beta Version 1", "Our beta version 1 is here!", "support@example.com", customFields1, templateId, tags1);

        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = new HashSet<>();
        tags2.add("announcements");
        tags2.add("gamma");
        Main.apiCreateRelease("Gamma Version 1", "Our gamma version 1 is here!", "support@example.com", customFields2, templateId, tags2);

        // Search with matchAll=false (OR semantics)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("beta");
        searchTagsOr.add("gamma");
        List<String> matchingIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchingIdsOr.size());

        // Search with matchAll=true (AND semantics)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("announcements");
        searchTagsAnd.add("beta");
        List<String> matchingIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingIdsAnd.size());
    }
}