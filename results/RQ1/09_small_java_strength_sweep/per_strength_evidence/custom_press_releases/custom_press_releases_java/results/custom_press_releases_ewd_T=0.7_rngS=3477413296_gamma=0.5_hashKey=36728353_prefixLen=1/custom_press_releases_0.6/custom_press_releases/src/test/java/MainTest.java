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

    private static final String TEMPLATE_NAME = "Default Template";
    private static final String TEMPLATE_TEXT = "Headline: {headline}\nBody: {body}\nContact: {contact}";
    private static final String HEADLINE = "Example Headline";
    private static final String BODY = "Example Body";
    private static final String CONTACT = "example@example.com";
    private static final Map<String, String> CUSTOM_FIELDS = new HashMap<>();
    private static final Set<String> TAGS = new HashSet<>();

    @BeforeEach
    public void setUp() {
        // Initialize the in-memory store before each test
        Main.resetInMemoryStore();
    }

    @Test
    public void testTemplateCreation() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        assertEquals("T1", templateId, "Template ID should be T1");
    }

    @Test
    public void testReleaseCreationAndRendering() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);
        assertEquals("R1", releaseId, "Release ID should be R1");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Example Headline\nBody: Example Body\nContact: example@example.com", renderedText, "Rendered text should match expected output");
    }

    @Test
    public void testFieldUpdatesAndVersioning() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Main.apiUpdateField(releaseId, "headline", "Updated Headline");
        Main.apiUpdateField(releaseId, "body", "Updated Body");

        List<Integer> versionNumbers = Main.apiGetVersionNumbers(releaseId);
        assertEquals(3, versionNumbers.size(), "There should be 3 versions after two updates");
        assertEquals(List.of(1, 2, 3), versionNumbers, "Version numbers should be 1, 2, 3");

        String renderedText = Main.apiRenderPlainText(releaseId);
        assertEquals("Headline: Updated Headline\nBody: Updated Body\nContact: example@example.com", renderedText, "Rendered text should reflect the latest updates");
    }

    @Test
    public void testLifecycleTransitions() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);
        String releaseId = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, TAGS);

        Main.apiSubmit(releaseId);
        assertEquals("REVIEW", Main.apiGetState(releaseId), "State should be REVIEW after submission");

        Main.apiPublish(releaseId);
        assertEquals("PUBLISHED", Main.apiGetState(releaseId), "State should be PUBLISHED after publication");

        assertThrows(IllegalStateException.class, () -> Main.apiSubmit(releaseId), "Cannot submit from PUBLISHED state");
        assertThrows(IllegalStateException.class, () -> Main.apiPublish(releaseId), "Cannot publish from PUBLISHED state");
        assertThrows(IllegalStateException.class, () -> Main.apiUpdateField(releaseId, "headline", "Another Update"), "Cannot update fields in PUBLISHED state");
    }

    @Test
    public void testAudienceTagSearch() {
        String templateId = Main.apiCreateTemplate(TEMPLATE_NAME, TEMPLATE_TEXT);

        Set<String> tags1 = new HashSet<>(List.of("audience1", "audience2"));
        String releaseId1 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, tags1);

        Set<String> tags2 = new HashSet<>(List.of("audience2", "audience3"));
        String releaseId2 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, tags2);

        Set<String> tags3 = new HashSet<>(List.of("audience4"));
        String releaseId3 = Main.apiCreateRelease(HEADLINE, BODY, CONTACT, CUSTOM_FIELDS, templateId, tags3);

        List<String> searchResultAnd = Main.apiSearchByAudience(new HashSet<>(List.of("audience1", "audience2")), true);
        assertEquals(List.of(releaseId1), searchResultAnd, "AND search should return only releaseId1");

        List<String> searchResultOr = Main.apiSearchByAudience(new HashSet<>(List.of("audience2", "audience3")), false);
        assertEquals(List.of(releaseId1, releaseId2), searchResultOr, "OR search should return releaseId1 and releaseId2");
    }
}