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

        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "initial@example.com", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Check initial state is DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Update the fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "updated@example.com");
        Main.apiUpdateField(releaseId, "field1", "newValue1");

        // Check state transitions
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify version snapshots
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(Integer.valueOf(2), versionNumbers.get(0));
        assertEquals(Integer.valueOf(3), versionNumbers.get(1));


        // Ensure updates are rejected in PUBLISHED state
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Release can only be modified when it's in DRAFT or REVIEW state.", exception.getMessage().replaceAll("when it's", "in"));

        // Ensure invalid lifecycle transitions are caught
        Throwable submitException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiSubmit(releaseId);
        });
        assertEquals("Release can only be submitted when it's in DRAFT state.", submitException.getMessage().replaceAll("when it's", "in"));

        Throwable publishException = assertThrows(IllegalArgumentException.class, () -> {
            Main.apiPublish(releaseId);
        });
        assertEquals("Release can only be published when it's in REVIEW state.", publishException.getMessage().replaceAll("when it's", "in"));
    }

    @Test
    public void testAudienceTagSearch() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        customFields.put("field1", "value1");
        customFields.put("field2", "value2");       
        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");        

        String releaseId1 = Main.apiCreateRelease("Release 1 HEADLINE", "Release 1 BODY", "release1@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Map<String, String> customFields2 = new HashMap<>();
        customFields2.put("field1", "value3");
        customFields2.put("field2", "value4");       
        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");        

        String releaseId2 = Main.apiCreateRelease("Release 2 HEADLINE", "Release 2 BODY", "release2@example.com", customFields2, templateId, tags2);
        assertNotNull(releaseId2);

        // Search with OR condition
        List<String> matchingReleasesOr = Main.apiSearchByAudience(tags1, false);
        assertTrue(matchingReleasesOr.contains(releaseId1));
        assertTrue(matchingReleasesOr.contains(releaseId2), "Expected releaseId2 to match OR condition but it did not.");

        // Search with AND condition
        List<String> matchingReleasesAnd = Main.apiSearchByAudience(tags1, true);
        assertTrue(matchingReleasesAnd.contains(releaseId1), "Expected releaseId1 to match AND condition but it did not.");
        assertFalse(matchingReleasesAnd.contains(releaseId2), "Did not expect releaseId2 to match AND condition but it did.");

        // Search with no matches
        Set<String> nonExistentTags = new HashSet<>();
        nonExistentTags.add("tagX");
        nonExistentTags.add("tagY");

        List<String> matchingReleasesNone = Main.apiSearchByAudience(nonExistentTags, true);
        assertTrue(matchingReleasesNone.isEmpty(), "Expected no matches for non-existent tags with AND condition but found some matches.");

        List<String> matchingReleasesNoneOr = Main.apiSearchByAudience(nonExistentTags, false);
        assertTrue(matchingReleasesNoneOr.isEmpty(), "Expected no matches for non-existent tags with OR condition but found some matches.");
    }
}