import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.resetInMemoryStore();
    }

    @Test
    public void testInitializationAndRendering() {
        // Create a template
        String templateName = "Test Template";
        String templateText = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}";
        String templateId = Main.apiCreateTemplate(templateName, templateText);

        // Create a release
        String headline = "Test Headline";
        String body = "Test Body";
        String contact = "Test Contact";
        Map<String, String> customFields = new HashMap<>();
        customFields.put("custom1", "value1");
        Set<String> tags = new HashSet<>();
        tags.add("tag1");
        tags.add("tag2");

        String releaseId = Main.apiCreateRelease(headline, body, contact, customFields, templateId, tags);

        // Render the plain text
        String expectedRenderedText = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact";
        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals(expectedRenderedText, renderedText);

        // Verify placeholders remain unchanged
        String templateWithUnknownPlaceholder = "Headline: ${headline}\nBody: ${body}\nContact: ${contact}\nUnknown: ${unknown}";
        String templateIdWithUnknownPlaceholder = Main.apiCreateTemplate("Template with Unknown Placeholder", templateWithUnknownPlaceholder);
        String releaseIdWithUnknownPlaceholder = Main.apiCreateRelease(headline, body, contact, customFields, templateIdWithUnknownPlaceholder, tags);
        String renderedTextWithUnknownPlaceholder = Main.apiRenderPlainText(releaseIdWithUnknownPlaceholder);
        String expectedRenderedTextWithUnknownPlaceholder = "Headline: Test Headline\nBody: Test Body\nContact: Test Contact\nUnknown: ${unknown}";
        assertEquals(expectedRenderedTextWithUnknownPlaceholder, renderedTextWithUnknownPlaceholder);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template and a release
        String templateId = Main.apiCreateTemplate("Template", "Template Text");
        String releaseId = Main.apiCreateRelease("Initial Headline", "Initial Body", "Initial Contact", new HashMap<>(), templateId, new HashSet<>());

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");
        Main.apiUpdateField(releaseId, "contact", "Updated Contact");
        Main.apiUpdateField(releaseId, "custom1", "Updated Value");

        // Submit and publish the release
        Main.apiSubmit(releaseId);
        Main.apiPublish(releaseId);

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2, 3), versionNumbers);

        // Verify state transitions
        assertEquals("PUBLISHED", Main.apiGetState(releaseId));

        // Verify update rejection in PUBLISHED state
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            Main.apiUpdateField(releaseId, "headline", "Another Update");
        });
        assertEquals("Cannot update a PUBLISHED release", exception.getMessage());
    }

    @Test
    public void testAudienceTagSearch() {
        // Create releases with different tags
        String templateId1 = Main.apiCreateTemplate("Template1", "Template Text1");
        String templateId2 = Main.apiCreateTemplate("Template2", "Template Text2");

        Set<String> tags1 = new HashSet<>();
        tags1.add("tag1");
        tags1.add("tag2");

        Set<String> tags2 = new HashSet<>();
        tags2.add("tag2");
        tags2.add("tag3");

        String releaseId1 = Main.apiCreateRelease("Headline1", "Body1", "Contact1", new HashMap<>(), templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline2", "Body2", "Contact2", new HashMap<>(), templateId2, tags2);

        // Search with matchAll=false (OR semantics)
        List<String> resultsOR = Main.apiSearchByAudience(Set.of("tag2"), false);
        assertEquals(List.of(releaseId1, releaseId2), resultsOR);

        // Search with matchAll=true (AND semantics)
        List<String> resultsAND = Main.apiSearchByAudience(Set.of("tag2", "tag3"), true);
        assertEquals(List.of(releaseId2), resultsAND);
    }
}