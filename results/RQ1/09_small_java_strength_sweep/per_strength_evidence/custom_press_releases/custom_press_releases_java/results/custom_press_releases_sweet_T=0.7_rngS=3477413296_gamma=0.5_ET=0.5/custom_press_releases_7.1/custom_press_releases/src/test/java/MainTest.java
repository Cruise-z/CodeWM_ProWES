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

        // Verify placeholder substitution with unknown placeholders
        String templateWithUnknownPlaceholders = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}";
        String templateIdWithUnknowns = Main.apiCreateTemplate("Test Template with Unknowns", templateWithUnknownPlaceholders);
        assertNotNull(templateIdWithUnknowns);

        String releaseIdWithUnknowns = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateIdWithUnknowns, tags);
        assertNotNull(releaseIdWithUnknowns);

        String renderedTextWithUnknowns = Main.apiRenderPlainText(releaseIdWithUnknowns);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: test@example.com\nUnknown: ${unknown}", renderedTextWithUnknowns);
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

        // Update a field and take a snapshot for versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Ensure further updates are rejected
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"));
        assertTrue(exception.getMessage().contains("Release can only be modified in DRAFT or REVIEW state"));

        // Ensure invalid lifecycle transitions are rejected
        Main.resetInMemoryStore();

        // Recreate a release
        String newReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "test@example.com", customFields, templateId, tags);
        assertNotNull(newReleaseId);

        // Submit directly to PUBLISHED without REVIEW
        Throwable publishException = assertThrows(IllegalArgumentException.class, () -> Main.apiPublish(newReleaseId));
        assertTrue(publishException.getMessage().contains("Release can only be published from REVIEW state"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: ${headline}\nBody: ${body}\nContact: ${contact}");
        assertNotNull(templateId);

        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Test Headline 1", "Test Body 1", "test1@example.com", customFields, templateId, tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Test Headline 2", "Test Body 2", "test2@example.com", customFields, templateId, tags2);
        assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag1");
        tags3.add("tag3");
        tags3.add("tag4");

        String releaseId3 = Main.apiCreateRelease("Test Headline 3", "Test Body 3", "test3@example.com", customFields, templateId, tags3);
        assertNotNull(releaseId3);

        // Search with OR semantics
        List<String> resultsOr = Main.apiSearchByAudience(new HashSet<>(List.of("tag1")), false);
        assertTrue(resultsOr.containsAll(List.of(releaseId1, releaseId3)));

        // Search with AND semantics
        List<String> resultsAnd = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag3")), true);
        assertEquals(List.of(releaseId3), resultsAnd);
    }
}