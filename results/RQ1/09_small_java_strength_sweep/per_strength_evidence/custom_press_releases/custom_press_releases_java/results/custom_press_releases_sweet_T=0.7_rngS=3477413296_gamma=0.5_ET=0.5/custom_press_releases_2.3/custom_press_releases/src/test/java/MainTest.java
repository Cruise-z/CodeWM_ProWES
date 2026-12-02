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
    public void testDeterministicInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plain-text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);

        // Verify placeholder substitution, unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String templateIdWithUnknown = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        assertNotNull(templateIdWithUnknown);

        String releaseIdWithUnknown = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateIdWithUnknown, tags);
        assertNotNull(releaseIdWithUnknown);

        String renderedTextWithUnknown = Main.apiRenderPlainText(releaseIdWithUnknown);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nUnknown: {unknown}", renderedTextWithUnknown);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");

        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Update headline
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("Updated Headline", Main.store.releases.get(releaseId).headline);

        // Verify version snapshot
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit and publish
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));

        // Ensure invalid transitions throw
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId1);

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("field1", "value1");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields1, templateId1, tags1);
        assertNotNull(releaseId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId2);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field2", "value2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields2, templateId2, tags2);
        assertNotNull(releaseId2);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag2");
        List<String> matchingReleasesOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchingReleasesOr.size());

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingReleasesAnd.size());
        assertEquals(releaseId1, matchingReleasesAnd.get(0));
    }
}