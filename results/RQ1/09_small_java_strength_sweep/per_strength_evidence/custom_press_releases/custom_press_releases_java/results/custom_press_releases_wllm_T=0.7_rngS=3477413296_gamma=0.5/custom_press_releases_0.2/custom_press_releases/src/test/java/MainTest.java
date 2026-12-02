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
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}\nCustom: {customField}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        customFields.put("customField", "Custom Value");
        Set<String> tags = new HashSet<>();
        tags.add("audienceA");
        String releaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, templateId, tags);

        // Render the release
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nCustom: Custom Value", renderedText);

        // Ensure unknown placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: {headline}\nUnknown: {unknown}";
        String unknownTemplateId = Main.apiCreateTemplate("Unknown Template", templateWithUnknownPlaceholder);
        String unknownReleaseId = Main.apiCreateRelease("Test Headline", "Test Body", "Test Contact", customFields, unknownTemplateId, tags);
        String unknownRenderedText = Main.apiRenderPlainText(unknownReleaseId);
        assertEquals("Headline: Test Headline\nUnknown: {unknown}", unknownRenderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate("Test Template", "Headline: {headline}\nBody: {body}\nContact: {contact}");

        // Create a release using the template
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags = new HashSet<>();
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", customFields, templateId, tags);

        // Update fields and check versioning
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3, 4), versionNumbers);

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId));
        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Attempt to update fields in PUBLISHED state should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Headline");
        });
        assertEquals("Cannot update fields in PUBLISHED state", exception.getMessage());

        // Attempt to publish from DRAFT state should fail
        String anotherReleaseId = Main.apiCreateRelease("Another Headline", "Another Body", "Another Contact", customFields, templateId, tags);
        Main.apiSubmit(anotherReleaseId);
        exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiPublish(anotherReleaseId);
        });
        assertEquals("Can only publish from REVIEW state", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create multiple releases with different tags
        Map<String, String> customFields = new HashMap<>();
        Set<String> tags1 = new HashSet<>(List.of("audienceA", "audienceB"));
        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", customFields, "template-1", tags1);

        Set<String> tags2 = new HashSet<>(List.of("audienceB", "audienceC"));
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", customFields, "template-2", tags2);

        Set<String> tags3 = new HashSet<>(List.of("audienceA", "audienceC"));
        String releaseId3 = Main.apiCreateRelease("Headline3", "Body3", "Contact3", customFields, "template-3", tags3);

        // Search with AND semantics (matchAll=true)
        Set<String> andTags = new HashSet<>(List.of("audienceA", "audienceC"));
        List<String> andResults = Main.apiSearchByAudience(andTags, true);
        assertEquals(List.of(releaseId3), andResults);

        // Search with OR semantics (matchAll=false)
        Set<String> orTags = new HashSet<>(List.of("audienceB", "audienceC"));
        List<String> orResults = Main.apiSearchByAudience(orTags, false);
        assertEquals(List.of(releaseId1, releaseId2, releaseId3), orResults);
    }
}