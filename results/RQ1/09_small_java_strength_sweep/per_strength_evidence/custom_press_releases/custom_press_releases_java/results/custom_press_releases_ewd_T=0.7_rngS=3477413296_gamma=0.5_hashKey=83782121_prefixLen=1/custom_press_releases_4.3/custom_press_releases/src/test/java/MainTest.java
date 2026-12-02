import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testCreateTemplateAndRelease() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${HEADLINE}\n${BODY}\nContact: ${CONTACT}");
        assertNotNull(templateId);

        Map<String, String> customFields = new HashMap<>();
        customFields.put("CUSTOM_FIELD", "Value");

        Set<String> tags = Set.of("Tag1", "Tag2");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "This is an example release body with detailed content explaining what the release is about.",
                "contact@example.com",
                customFields,
                templateId,
                tags);
        assertNotNull(releaseId);
    }

    @Test
    public void testUpdateFieldsWithVersioning() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${HEADLINE}\n${BODY}\nContact: ${CONTACT}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = Set.of("Tag1");

        String releaseId = Main.apiCreateRelease(
                "Initial Headline",
                "Initial release body.",
                "contact@example.com",
                customFields,
                templateId,
                tags);
        
        Main.apiUpdateField(releaseId, "HEADLINE", "Updated Headline");
        Main.apiUpdateField(releaseId, "BODY", "Updated release body.");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size());

        assertTrue(versionNumbers.contains(1)); // Initial snapshot when created
        assertTrue(versionNumbers.contains(2)); // First field update snapshot
        assertTrue(versionNumbers.contains(3)); // Second field update snapshot
    }

    @Test
    public void testSubmitAndPublishLifecycle() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${HEADLINE}\n${BODY}\nContact: ${CONTACT}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = Set.of("Tag1");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example release body.",
                "contact@example.com",
                customFields,
                templateId,
                tags);
        
        assertEquals(State.DRAFT.name(), Main.apiGetState(releaseId));
        Main.apiSubmit(releaseId);
        assertEquals(State.REVIEW.name(), Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals(State.PUBLISHED.name(), Main.apiGetState(releaseId));
    }

    @Test
    public void testInvalidLifecycleTransitionsThrowException() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${HEADLINE}\n${BODY}\nContact: ${CONTACT}");
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = Set.of("Tag1");

        String releaseId = Main.apiCreateRelease(
                "Example Headline",
                "Example release body.",
                "contact@example.com",
                customFields,
                templateId,
                tags);
        
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        Main.apiSubmit(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        Main.apiPublish(releaseId);
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "HEADLINE", "New Headline"));
    }

    @Test
    public void testSearchByAudienceWithANDSemantics() {
        String templateId = Main.apiCreateTemplate("Template Name", "This is a ${HEADLINE}\n${BODY}\nContact: ${CONTACT}");
        Map<String, String> customFields1 = new HashMap<>();
        Set<String> tags1 = Set.of("Tag1", "Tag2");

        String releaseId1 = Main.apiCreateRelease(
                "Example Headline",
                "Example release body.",
                "contact@example.com",
                customFields1,
                templateId,
                tags1);
        
        Map<String, String> customFields2 = new HashMap<>();
        Set<String> tags2 = Set.of("Tag1");

        String releaseId2 = Main.apiCreateRelease(
                "Example Headline",
                "Example release body.",
                "contact@example.com",
                customFields2,
                templateId,
                tags2);

        Set<String> searchTags = Set.of("Tag1", "Tag2");

        List<String> results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(1, results.size());
        assertTrue(results.contains(releaseId1));
        assertFalse(results.contains(releaseId2));

        searchTags = Set.of("Tag1");
        results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(2, results.size());
        assertTrue(results.contains(releaseId1));
        assertTrue(results.contains(releaseId2));

        searchTags = Set.of("Tag3"); // Non-existent tags should return empty set
        results = Main.apiSearchByAudience(searchTags, true);
        assertEquals(0, results.size());

        searchTags = Set.of("Tag1");
        results = Main.apiSearchByAudience(searchTags, false); // OR semantic test
        assertEquals(2, results.size());
        assertTrue(results.contains(releaseId1));
        assertTrue(results.contains(releaseId2));

        searchTags = Set.of("Tag1", "Tag3"); // One non-existent should return Tag2 results
        results = Main.apiSearchByAudience(searchTags, false); // OR semantic test
        assertEquals(2, results.size());
        assertTrue(results.contains(releaseId1));
        assertTrue(results.contains(releaseId2));

        searchTags = Set.of("Tag3", "Tag4"); // All non-existent should return empty set
        results = Main.apiSearchByAudience(searchTags, false); // OR semantic test
        assertEquals(0, results.size());

        searchTags = Set.of("Tag1");
        results = Main.apiSearchByAudience(searchTags, true); // Sorted test
        assertEquals(Arrays.asList(releaseId1, releaseId2).stream().sorted().collect(Collectors.toList()), results);

    }

    enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}