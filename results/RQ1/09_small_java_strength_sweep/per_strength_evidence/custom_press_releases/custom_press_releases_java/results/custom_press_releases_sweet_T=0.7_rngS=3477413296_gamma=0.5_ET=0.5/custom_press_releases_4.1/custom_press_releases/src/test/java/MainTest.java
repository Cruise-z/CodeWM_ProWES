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

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render plaintext
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: test@example.com", renderedText);

        // Verify placeholder substitution with unknown placeholders
        String templateWithUnknownPlaceholders = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String templateIdWithUnknownPlaceholders = Main.apiCreateTemplate("Template With Unknown Placeholders", templateWithUnknownPlaceholders);
        String releaseIdWithUnknownPlaceholders = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateIdWithUnknownPlaceholders, tags);
        String renderedTextWithUnknownPlaceholders = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholders);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: test@example.com\nUnknown: {unknown}", renderedTextWithUnknownPlaceholders);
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

        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "customField3", "value3");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        // Submit and verify state transition
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish and verify state transition
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure updates are rejected in PUBLISHED state
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertTrue(exception.getMessage().contains("Release can only be modified when it's in DRAFT or REVIEW state."));

        // Ensure invalid publish from DRAFT fails
        Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", new HashMap<>(), templateId, tags);
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "another@example.com", new HashMap<>(), templateId, tags);
        Main.apiPublish(anotherReleaseId);
        assertEquals("DRAFT", Main.apiGetState(anotherReleaseId)); // State should remain DRAFT

        // Ensure invalid submit from REVIEW fails
        Main.apiCreateRelease("Third Headline", "Third Body", "third@example.com", new HashMap<>(), templateId, tags);
        String thirdReleaseId = Main.apiCreateRelease("Third Headline", "Third Body", "third@example.com", new HashMap<>(), templateId, tags);
        Main.apiSubmit(thirdReleaseId);
        Main.apiPublish(thirdReleaseId);
        Main.apiSubmit(thirdReleaseId);
        assertEquals("PUBLISHED", Main.apiGetState(thirdReleaseId)); // State should remain PUBLISHED
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "{headline}\n{body}\n{contact}");
        String templateId2 = Main.apiCreateTemplate("Template 2", "{headline}\n{body}\n{contact}");

        Map<String, String> customFields1 = new HashMap<>();
        customFields1.put("field1", "value1");
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field2", "value2");
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "contact1@example.com", customFields1, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "contact2@example.com", customFields2, templateId2, tags2);

        // Search with OR semantics (matchAll=false)
        Set<String> searchTagsOr = new HashSet<>();
        searchTagsOr.add("tag1");
        searchTagsOr.add("tag3");
        List<String> matchingIdsOr = Main.apiSearchByAudience(searchTagsOr, false);
        assertEquals(2, matchingIdsOr.size());

        // Search with AND semantics (matchAll=true)
        Set<String> searchTagsAnd = new HashSet<>();
        searchTagsAnd.add("tag2");
        searchTagsAnd.add("tag3");
        List<String> matchingIdsAnd = Main.apiSearchByAudience(searchTagsAnd, true);
        assertEquals(1, matchingIdsAnd.size());
        assertTrue(matchingIdsAnd.contains(releaseId2));

        // Search with no matches
        Set<String> searchTagsNoMatch = new HashSet<>();
        searchTagsNoMatch.add("tag4");
        List<String> matchingIdsNoMatch = Main.apiSearchByAudience(searchTagsNoMatch, true);
        assertEquals(0, matchingIdsNoMatch.size());

        // Search with empty tags
        Set<String> emptyTags = new HashSet<>();
        List<String> matchingIdsEmpty = Main.apiSearchByAudience(emptyTags, true);
        assertEquals(0, matchingIdsEmpty.size());

        // Search with all releases having the tag
        Set<String> commonTag = new HashSet<>();
        commonTag.add("tag2");
        List<String> matchingIdsCommon = Main.apiSearchByAudience(commonTag, true);
        assertEquals(2, matchingIdsCommon.size());
        assertTrue(matchingIdsCommon.contains(releaseId1));
        assertTrue(matchingIdsCommon.contains(releaseId2));
    }
}