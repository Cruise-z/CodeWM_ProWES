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

        // Verify version snapshot for updated headline
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);

        // Submit (DRAFT -> REVIEW)
        Main.apiSubmit(releaseId);
        assertEquals(Main.State.REVIEW.toString(), Main.apiGetState(releaseId));

        // Publish (REVIEW -> PUBLISHED)
        Main.apiPublish(releaseId);
        assertEquals(Main.State.PUBLISHED.toString(), Main.apiGetState(releaseId));

        // Verify invalid transitions throw
        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId));
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId));

        // Verify updates are rejected in PUBLISHED
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Headline"));
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        String releaseId1 = Main.apiCreateRelease("Headline 1", "Body 1", "Contact 1", customFields, Main.apiCreateTemplate("Template 1", "Template 1 Text"), tags1);
        assertNotNull(releaseId1);

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId2 = Main.apiCreateRelease("Headline 2", "Body 2", "Contact 2", customFields, Main.apiCreateTemplate("Template 2", "Template 2 Text"), tags2);
        assertNotNull(releaseId2);

        Set<String> tags3 = new HashSet<>();
        tags3.add("tag3");
        tags3.add("tag4");

        String releaseId3 = Main.apiCreateRelease("Headline 3", "Body 3", "Contact 3", customFields, Main.apiCreateTemplate("Template 3", "Template 3 Text"), tags3);
        assertNotNull(releaseId3);

        // Verify OR (matchAll=false) search
        List<String> orSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag3")), false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), orSearchResults);

        // Verify AND (matchAll=true) search
        List<String> andSearchResults = Main.apiSearchByAudience(new HashSet<>(List.of("tag1", "tag3")), true);
        assertTrue(andSearchResults.isEmpty());

        // Verify deterministic ordering
        List<String> andSearchResults2 = Main.apiSearchByAudience(new HashSet<>(List.of("tag2")), true);
        assertEquals(List.of(releaseId1, releaseId2), andSearchResults2);
    }
}