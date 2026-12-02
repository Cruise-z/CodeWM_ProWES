import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEMPLATE_NAME = "Template1";
    private final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private final String HEADLINE = "Sample Headline";
    private final String BODY = "Sample Body";
    private final String CONTACT = "Sample Contact";
    private final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private final Set<String> TAGS = new HashSet<>();

    @BeforeEach
    public void setUp() {
        CUSTOM_FIELDS.put("customField1", "Value1");
        CUSTOM_FIELDS.put("customField2", "Value2");
        TAGS.add("tag1");
        TAGS.add("tag2");

        // Reset in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testBootstrapAndRendering() {
        // Create a template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create a release
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        // Render the plain text
        String renderedText = Main.apiRenderPlainText(releaseId);
        String expectedText = String.format("Headline: %s\nBody: %s\nContact: %s", HEADLINE, BODY, CONTACT);

        assertEquals(expectedText, renderedText);
    }

    @Test
    public void testLifecycleAndVersioning() {
        // Create a template
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        // Create a release
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        // Update fields
        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "customField1", "Updated Value1");

        // Submit the release
        Main.apiSubmit(releaseId);

        // Try to update field in REVIEW state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "body", "Updated Body"));

        // Publish the release
        Main.apiPublish(releaseId);

        // Try to update field in PUBLISHED state
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "contact", "Updated Contact"));

        // Verify version numbers
        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(List.of(1, 2), versionNumbers);
    }

    @Test
    public void testAudienceTagSearchSemantics() {
        // Create templates
        String templateId1 = Main.apiCreateTemplate("Template1", TEMPLATE_TEXT);
        String templateId2 = Main.apiCreateTemplate("Template2", TEMPLATE_TEXT);

        // Create releases
        Set<String> tags1 = new HashSet<>(Set.of("tag1", "tag3"));
        Set<String> tags2 = new HashSet<>(Set.of("tag2", "tag4"));
        Set<String> tags3 = new HashSet<>(Set.of("tag1", "tag2"));

        String releaseId1 = Main.apiCreateRelease("Headline1", BODY, CONTACT, CUSTOM_FIELDS, templateId1, tags1);
        String releaseId2 = Main.apiCreateRelease("Headline2", BODY, CONTACT, CUSTOM_FIELDS, templateId2, tags2);
        String releaseId3 = Main.apiCreateRelease("Headline3", BODY, CONTACT, CUSTOM_FIELDS, templateId1, tags3);

        // Search with OR semantics
        List<String> searchOr = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1")), false);
        assertEquals(List.of(releaseId1, releaseId3), searchOr);

        // Search with AND semantics
        List<String> searchAnd = Main.apiSearchByAudience(new HashSet<>(Set.of("tag1", "tag2")), true);
        assertEquals(List.of(releaseId3), searchAnd);
    }
}