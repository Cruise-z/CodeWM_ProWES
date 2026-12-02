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

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact", renderedText);

        // Update a field
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Test Body\nContact: Test Contact", renderedText);

        // Verify unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = Main.apiCreateTemplate("Template With Unknown Placeholder", "Unknown: {unknown}");
        String unknownPlaceholderReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", new HashMap<>(), templateWithUnknownPlaceholder, new HashSet<>());
        String unknownRenderedText = Main.apiRenderPlainText(unknownPlaceholderReleaseId);
        assertEquals("Unknown: {unknown}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");
        assertNotNull(templateId);

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        assertNotNull(releaseId);

        // Initial state should be DRAFT
        assertEquals("DRAFT", Main.apiGetState(releaseId));

        // Submit to REVIEW
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));

        // Publish to PUBLISHED
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Try to update in PUBLISHED state (should fail)
        assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        });

        // Versioning
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1), versionNumbers);

        // Update while in DRAFT state (should add new version)
        Main.apiResetInMemoryStore(); // Reset store to start fresh
        releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates and releases with different tags
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");

        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");

        Set<String> tagsA = new HashSet<>();
        tagsA.add("audienceA");
        String releaseIdA = Main.apiCreateRelease("Test Headline A", "Test Body A", "Test Contact A", customFields, templateId, tagsA);
        assertNotNull(releaseIdA);

        Set<String> tagsB = new HashSet<>();
        tagsB.add("audienceB");
        String releaseIdB = Main.apiCreateRelease("Test Headline B", "Test Body B", "Test Contact B", customFields, templateId, tagsB);
        assertNotNull(releaseIdB);

        Set<String> tagsAB = new HashSet<>();
        tagsAB.add("audienceA");
        tagsAB.add("audienceB");
        String releaseIdAB = Main.apiCreateRelease("Test Headline AB", "Test Body AB", "Test Contact AB", customFields, templateId, tagsAB);
        assertNotNull(releaseIdAB);

        // Search with matchAll=false (OR semantics)
        List<String> resultsOR = Main.apiSearchByAudience(new HashSet<>(List.of("audienceA")), false);
        assertTrue(resultsOR.contains(releaseIdA));
        assertTrue(resultsOR.contains(releaseIdAB));
        assertFalse(resultsOR.contains(releaseIdB));

        // Search with matchAll=true (AND semantics)
        List<String> resultsAND = Main.apiSearchByAudience(new HashSet<>(List.of("audienceA", "audienceB")), true);
        assertTrue(resultsAND.contains(releaseIdAB));
        assertFalse(resultsAND.contains(releaseIdA));
        assertFalse(resultsAND.contains(releaseIdB));
    }
}