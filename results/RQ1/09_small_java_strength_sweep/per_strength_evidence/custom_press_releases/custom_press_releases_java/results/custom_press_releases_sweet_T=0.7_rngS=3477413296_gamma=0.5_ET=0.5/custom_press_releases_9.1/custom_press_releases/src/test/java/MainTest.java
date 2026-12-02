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
    public void testDeterministicInitAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: test@example.com", renderedText);

        // Verify placeholder substitution with unknown place holders remain unchanged
        String templateWithUnknownPlaceholders = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}";
        String newTemplateId = Main.apiCreateTemplate("TemplateWithUnknownPlaceholders", templateWithUnknownPlaceholders);
        String newReleaseId = Main.apiCreateRelease("Test Headline again", "Test Body again", "test@example.com", customFields, newTemplateId, tags);
        String newRenderedText = Main.apiRenderPlainText(newReleaseId);
        assertEquals("Headline: Test Headline again\nBody: Test Body again\nContact: test@example.com\nUnknown: ${unknown}", newRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create a release
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Validate initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "custom1", "customValue1");

        // Verify version snapshotting works
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Submit and verify state transition to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish and verify state transition to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify version snapshotting continues in PUBLISHED state is not allowed
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
        assertEquals("Release can only be updated when it's in DRAFT or REVIEW state.", exception.getMessage().substring(0, 49)); // Message might include stack trace details

        // Verify version snapshotting count
        List<Integer> finalVersionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, finalVersionNumbers.size());

        // Verify version snapshot contents
        assertEquals("[1, 2]", finalVersionNumbers.toString());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("field1", "value1");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");tags1.add("tag3");
        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "test1@example.com", customFields1, templateId1, tags1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field2", "value2");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag1");
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "test2@example.com", customFields2, templateId2, tags2);

        String templateId3 = Main.apiCreateTemplate("Template 3", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        Map<String, String> customFields3 = new HashMap<>();
        customFields3.put("field3", "value3");
        Set<String> tags3 = new HashSet<>();
        tags3.add("tag2");
        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "test3@example.com", customFields3, templateId3, tags3);

        // Search with OR semantic: tag1 or tag2
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");
        searchTagsOr.add("tag2");
        List<String> resultsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals("[RELEASE-1, RELEASE-2, RELEASE-3]", resultsOr.toString());

        // Search with AND semantic: tag1 and tag2
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag1");
        searchTagsAnd.add("tag2");
        List<String> resultsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals("[RELEASE-1]", resultsAnd.toString());

        // Search with OR semantic: tag3 only
        Set<String> searchTagsOrTag3 = new HashSet<>();
        searchTagsOrTag3.add("tag3");
        List<String> resultsOrTag3 = Main.apiSearchByAudience(searchTagsOrTag3, false);
        assertEquals("[RELEASE-1]", resultsOrTag3.toString());

        // Search with AND semantic: tag3 and any others not intersect
        Set<String> searchTagsAndTag3Other = new HashSet<>();
        searchTagsAndTag3Other.add("tag3");
        searchTagsAndTag3Other.add("tag5");
        List<String> resultsAndTag3Other = Main.apiSearchByAudience(searchTagsAndTag3Other, true);
        assertEquals("[]", resultsAndTag3Other.toString());

        // Search with OR semantic: non-exist tag
        Set<String> searchTagsOrNonExist = new HashSet<>();
        searchTagsOrNonExist.add("tag5");
        List<String> resultsOrNonExist = Main.apiSearchByAudience(searchTagsOrNonExist, false);
        assertEquals("[]", resultsOrNonExist.toString());

        // Search with AND semantic: non-exist tag
        Set<String> searchTagsAndNonExist = new HashSet<>();
        searchTagsAndNonExist.add("tag5");
        List<String> resultsAndNonExist = Main.apiSearchByAudience(searchTagsAndNonExist, true);
        assertEquals("[]", resultsAndNonExist.toString());

        // Search with empty criteria should return all releases (default to OR)
        Set<String> noCriteria = new HashSet<>();
        List<String> resultsNoCriteria = Main.apiSearchByAudience(noCriteria, false);
        assertEquals("[RELEASE-1, RELEASE-2, RELEASE-3]", resultsNoCriteria.toString());

        // Search with empty criteria should return all releases (default to AND should return none if no tags match perfectly)
        List<String> resultsNoCriteriaAnd = Main.apiSearchByAudience(noCriteria, true);
        assertEquals("[]", resultsNoCriteriaAnd.toString());
    }
}