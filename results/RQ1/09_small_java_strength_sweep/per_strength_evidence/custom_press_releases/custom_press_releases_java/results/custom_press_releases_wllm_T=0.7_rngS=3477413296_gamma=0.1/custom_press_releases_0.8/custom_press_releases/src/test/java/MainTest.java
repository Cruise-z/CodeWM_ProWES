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
    private static final String TEMPLATE_TEXT = "Hello, {name}! This is a {type} release.";
    private static final String HEADLINE = "New Feature Launch";
    private static final String BODY = "We are excited to announce the launch of our new feature!";
    private static final String CONTACT = "contact@example.com";
    private static final String CUSTOM_KEY = "type";
    private static final String CUSTOM_VALUE = "major";
    private static final Set<String> TAGS = new HashSet<>(List.of("new", "feature"));
    private static final Set<String> SEARCH_TAGS = new HashSet<>(List.of("new"));

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        // Create a template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_KEY, CUSTOM_VALUE);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);
        assertNotNull(releaseId);

        // Verify the release state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Verify the version number list
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(1, versionNumbers.size());
        assertEquals(1, versionNumbers.get(0).intValue());
    }

    @Test
    public void testLifecycleTransitions() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_KEY, CUSTOM_VALUE);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);

        // Submit the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update in PUBLISHED state should throw exception
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Updated Headline"));
    }

    @Test
    public void testRenderingAndPlaceholderSubstitution() {
        // Create a template and release
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_KEY, CUSTOM_VALUE);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);

        // Render plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Hello, {name}! This is a major release.", renderedText);
    }

    @Test
    public void testSearchByAudience() {
        // Create multiple releases with different tags
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        Map<String, String> customFields = new HashMap<>();
        customFields.put(CUSTOM_KEY, CUSTOM_VALUE);

        // Release with tags "new", "feature"
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, customFields, templateId, TAGS);

        // Release with tags "new", "update"
        Set<String> tags2 = new HashSet<>(List.of("new", "update"));
        String releaseId2 = Main.apiCreateRelease("Update Notice", "An important update is available now.", CONTACT, customFields, templateId, tags2);

        // Search for releases with tag "new" (OR semantics)
        List<String> matchingReleasesOr = Main.apiSearchByAudience(SEARCH_TAGS, false);
        assertEquals(2, matchingReleasesOr.size());

        // Search for releases with tags "new" and "feature" (AND semantics)
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(TAGS, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId1, matchingReleasesAnd.get(0));
    }
}