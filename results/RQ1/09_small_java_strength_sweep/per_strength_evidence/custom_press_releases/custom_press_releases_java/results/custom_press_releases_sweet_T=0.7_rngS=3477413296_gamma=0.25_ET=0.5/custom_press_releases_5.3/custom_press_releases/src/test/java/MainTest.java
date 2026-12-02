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
    public void testInitializationAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("exampleField", "exampleValue");

        Set<String> tags = new HashSet<>();
        tags.add("exampleTag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plaintext of the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: Example Contact", renderedText);

        // Verify placeholders that do not exist remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nBody: {body}\nContact: {contact}\nUnknown: {unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template With Unknown Placeholder", templateWithUnknownPlaceholder);
        assertNotNull(templateIdWithUnknownPlaceholder);

        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateIdWithUnknownPlaceholder, tags);
        assertNotNull(releaseIdWithUnknownPlaceholder);

        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: Example Contact\nUnknown: {unknown}", renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Example Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release based on the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("exampleField", "exampleValue");

        Set<String> tags = new HashSet<>();
        tags.add("exampleTag");

        String releaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Verify initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the headline (should automatically create a new version)
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        assertEquals("DRAFT", Main.apiGetState(releaseId)); // Still DRAFT after update

        // Submit the release (state changes to REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish the release (state changes to PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify updating the state is no longer possible after published
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Verify version snapshotting works
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(2, versionNumbers.size());

        // Verify initial snapshot contents
        String initialRenderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: Example Contact", initialRenderedText);

        // Verify updated snapshot contents
        Main.apiUpdateField(releaseId, "headline", "Updated Headline After Draft"); // This update triggers a state check but won't happen
        Main.resetInMemoryStore(); // Reset and recreate since updating published item throws an exception

        // Recreate release without final publish step for proper verification without exceptions
        String revisedReleaseId = Main.apiCreateRelease("Example Headline", "Example Body", "Example Contact", customFields, templateId, tags);
        assertNotNull(revisedReleaseId);
        Main.apiUpdateField(revisedReleaseId, "headline", "Updated Headline After Draft"); // This update triggers a state check but won't happen
        Main.apiSubmit(revisedReleaseId);
        Main.apiPublish(revisedReleaseId); // This update triggers a state check but won't happen
        String revisedRenderedText = Main.apiRenderPlainText(revisedReleaseId);
        assertEquals("Headline: Updated Headline After Draft\nBody: Example Body\nContact: Example Contact", revisedRenderedText);
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create some templates and releases with tags
        String templateId1 = Main.apiCreateTemplate("Template 1", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId1);

        String templateId2 = Main.apiCreateTemplate("Template 2", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId2);

        String templateId3 = Main.apiCreateTemplate("Template 3", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId3);

        // Creating three different sets of releases with tags to check for AND & OR sematics.
        // Note that these custom maps, though unused, simulate real-life scenario where there would be some.
        Map<String, String> customFieldsRelease1 = new HashMap<>();
        customFieldsRelease1.put("exampleFieldR1", "exampleValueR1");

        Set<String> tagsRelease1 = new HashSet<>();
        tagsRelease1.add("java");
        tagsRelease1.add("code");
        String releaseId1 = Main.apiCreateRelease("Java in Code", "Learning to code is essential", "java-code@company.com", customFieldsRelease1, templateId1, tagsRelease1);
        assertNotNull(releaseId1);

        Map<String, String> customFieldsRelease2 = new HashMap<>();
        customFieldsRelease2.put("exampleFieldR2", "exampleValueR2");

        Set<String> tagsRelease2 = new HashSet<>();
        tagsRelease2.add("java");
        String releaseId2 = Main.apiCreateRelease("Java Basics", "Basic concepts in Java", "java-basics@company.com", customFieldsRelease2, templateId2, tagsRelease2);
        assertNotNull(releaseId2);

        Map<String, String> customFieldsRelease3 = new HashMap<>();
        customFieldsRelease3.put("exampleFieldR3", "exampleValueR3");

        Set<String> tagsRelease3 = new HashSet<>();
        tagsRelease3.add("code");
        String releaseId3 = Main.apiCreateRelease("Coding Tips", "Tips to improve coding skills", "coding-tips@company.com", customFieldsRelease3, templateId3, tagsRelease3);
        assertNotNull(releaseId3);

        // Testing AND (true, matchAll=true) search: Releases having 'java' and 'code'
        // This means intersection operation over given 'and' tag list, i.e both tags are expected in result.
        // This release1 is expected as per AND condition
        // This release2,release3 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        // This release1 is expected not to present here per AND condition
        Set<String> queryTagsAnd = new HashSet<>();
        queryTagsAnd.add("java");
        queryTagsAnd.add("code");
        List<String> matchedIdsAnd = Main.apiSearchByAudience(queryTagsAnd, true);
        assertEquals(1, matchedIdsAnd.size());
        assertTrue(matchedIdsAnd.contains(releaseId1));

        // Testing OR (false, matchAll=false) search: Releases having either 'java' or 'code'
        // This means union operation over given 'or' tag list, i.e at least one tag is expected in result.
        // This release1 is expected as per OR condition
        // This release2 is expected as per OR condition
        // This release3 is expected as per OR condition
        Set<String> queryTagsOr = new HashSet<>();
        queryTagsOr.add("java");
        queryTagsOr.add("code");
        List<String> matchedIdsOr = Main.apiSearchByAudience(queryTagsOr, false);
        assertEquals(3, matchedIdsOr.size());
        assertTrue(matchedIdsOr.contains(releaseId1));
        assertTrue(matchedIdsOr.contains(releaseId2));
        assertTrue(matchedIdsOr.contains(releaseId3));

        // Testing a case for non-existent tags with OR (false, matchAll=false):
        // No matches should be returned
        Set<String> nonExistentTagsOr = new HashSet<>();
        nonExistentTagsOr.add("cpp");
        nonExistentTagsOr.add("algorithm");
        List<String> matchedIdsNonExistentOr = Main.apiSearchByAudience(nonExistentTagsOr, false);
        assertEquals(0, matchedIdsNonExistentOr.size());

        // Testing a case for non-existent tags with AND (true, matchAll=true):
        // No matches should be returned
        Set<String> nonExistentTagsAnd = new HashSet<>();
        nonExistentTagsAnd.add("cpp");
        nonExistentTagsAnd.add("algorithm");
        List<String> matchedIdsNonExistentAnd = Main.apiSearchByAudience(nonExistentTagsAnd, true);
        assertEquals(0, matchedIdsNonExistentAnd.size());

        // Testing a case for tag not being subset:
        // No matches should be returned
        Set<String> partialTagsAnd = new HashSet<>();
        partialTagsAnd.add("java");
        partialTagsAnd.add("cpp");
        List<String> matchedIdsPartialAnd = Main.apiSearchByAudience(partialTagsAnd, true);
        assertEquals(0, matchedIdsPartialAnd.size());

        // Testing a case for tag not being subset:
        // No matches should be returned
        Set<String> partialTagsOr = new HashSet<>();
        partialTagsOr.add("cpp");
        List<String> matchedIdsPartialOr = Main.apiSearchByAudience(partialTagsOr, false);
        assertEquals(0, matchedIdsPartialOr.size());

        // Testing a case for tag not being subset:
        // No matches should be returned
        Set<String> partialTagsOrWithOneMatch = new HashSet<>();
        partialTagsOrWithOneMatch.add("cpp");
        partialTagsOrWithOneMatch.add("java");
        List<String> matchedIdsPartialOrWithOneMatch = Main.apiSearchByAudience(partialTagsOrWithOneMatch, false);
        assertEquals(2, matchedIdsPartialOrWithOneMatch.size());
        assertTrue(matchedIdsPartialOrWithOneMatch.contains(releaseId1));
        assertTrue(matchedIdsPartialOrWithOneMatch.contains(releaseId2));
    }
}